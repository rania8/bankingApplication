package com.rania.banking.services.impl;

import com.rania.banking.dto.TransactionDto;
import com.rania.banking.models.Transaction;
import com.rania.banking.models.TransactionType;
import com.rania.banking.repositories.TransactionRepository;
import com.rania.banking.services.TransactionService;
import com.rania.banking.validators.ObjectsValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import javax.persistence.EntityNotFoundException;
import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TransactionServiceImpl implements TransactionService {

    private final TransactionRepository transactionRepository;
    private final ObjectsValidator<TransactionDto> validator;

    @Override
    public Integer save(TransactionDto dto) {
        validator.validate(dto);
        Transaction transaction = TransactionDto.toEntity(dto);
        BigDecimal amountWithTypeSpecification = dto.getAmount().multiply(BigDecimal.valueOf(getTransactionMultiplier(dto.getType())));
        transaction.setAmount(amountWithTypeSpecification);
        return transactionRepository.save(transaction).getId();
    }

    @Override
    public List<TransactionDto> findAll() {
        return transactionRepository.findAll()
                .stream()
                .map(TransactionDto::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    public TransactionDto findById(Integer id) {
        return transactionRepository.findById(id)
                .map(TransactionDto::fromEntity)
                .orElseThrow(() -> new EntityNotFoundException(" No transaction was found with the provided id : " + id));
    }

    @Override
    public void delete(Integer id) {
        // todo check before delete
        transactionRepository.deleteById(id);
    }

    @Override
    public List<TransactionDto> findAllTransactionsByUserId(Integer userId) {
        return transactionRepository.findAllByUserId(userId)
                .stream()
                .map(TransactionDto :: fromEntity)
                .collect(Collectors.toList());
    }

    /**
     * Determines whether the transaction is a deposit or a transfer.
     * @param transactionType
     * @return -1 if it's a TRANSFERT or 1 if it's a DEPOSIT
     */
    private int getTransactionMultiplier(TransactionType transactionType) {
        return TransactionType.TRANSFERT == transactionType ? -1 : 1;
    }
}
