package com.rania.banking.services.impl;

import com.rania.banking.dto.AccountDto;
import com.rania.banking.exceptions.OperationNonPermittedException;
import com.rania.banking.models.Account;
import com.rania.banking.repositories.AccountRepository;
import com.rania.banking.services.AccountService;
import com.rania.banking.validators.ObjectsValidator;
import lombok.RequiredArgsConstructor;
import org.iban4j.CountryCode;
import org.iban4j.Iban;
import org.springframework.stereotype.Service;
import javax.persistence.EntityNotFoundException;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;
    private final ObjectsValidator<AccountDto> validator;

    @Override
    public Integer save(AccountDto accountDto) {
        // block account update -> iban cannot be changed
     /*   if (accountDto.getId() != null) {
            throw new OperationNonPermittedException(
                    "Account cannot be updated",
                    "save account",
                    "Account",
                    "Update not permitted"
            );
        }*/
        validator.validate(accountDto);
        //A user must have at most one bank account
        boolean userHasAlredyAnAccount = accountRepository.findByUserId(accountDto.getUser().getId()).isPresent();
        if (userHasAlredyAnAccount && accountDto.getUser().isActive()) {
            throw new OperationNonPermittedException(
                    "The selected user has already an active account",
                    "Create account",
                    "Account service",
                    "Account creation");
        }
        Account account = AccountDto.toEntity(accountDto);
        // generate random IBAN when creating new account else do not update the IBAN
        if (accountDto.getId() == null) {
            account.setIban(generateRandomIban());
        }
        return accountRepository.save(account).getId();
    }

    @Override
    public List<AccountDto> findAll() {
        return accountRepository.findAll()
                .stream()
                .map(AccountDto::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    public AccountDto findById(Integer id) {
        return accountRepository.findById(id)
                .map(AccountDto::fromEntity)
                .orElseThrow(() -> new EntityNotFoundException("No account found with the provided ID : " + id));
    }

    @Override
    public void delete(Integer id) {
        // todo check delete account
        accountRepository.deleteById(id);
    }


//    private  String generateRandomIban (){
//        // generate an iban (on a utilisé la dépendance iban4j dans github la partie For a specific country dans README file)
//        String iban = Iban.random(CountryCode.FR).toFormattedString();
//        // check if the iban already exists
//        boolean ibanExists = accountRepository.findByIban(iban).isPresent();
//        // if exists -> generate new random iban
//        if (ibanExists) return generateRandomIban();
//        // if not exist -> return generated iban
//        return iban;
//    }

    private String generateRandomIban() {
        // generate an iban (on a utilisé la dépendance iban4j dans github la partie For a specific country dans README file)
        // check if the iban already existsString iban = Iban.random(CountryCode.FR).toFormattedString();
        // if exists -> generate new random iban
        // if not exist -> return generated iban
        String iban = Iban.random(CountryCode.FR).toFormattedString();
        return accountRepository.findByIban(iban).isPresent() ? generateRandomIban() : iban;
    }
}