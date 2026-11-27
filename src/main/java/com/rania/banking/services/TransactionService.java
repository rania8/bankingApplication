package com.rania.banking.services;

import com.rania.banking.dto.TransactionDto;

import java.util.List;

public interface TransactionService extends AbstractService<TransactionDto> {
    List<TransactionDto> findAllTransactionsByUserId(Integer userId);
}