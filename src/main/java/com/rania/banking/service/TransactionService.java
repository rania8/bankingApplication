package com.rania.banking.service;

import com.rania.banking.dto.TransactionDto;

import java.util.List;

public interface TransactionService extends AbstractService<TransactionDto> {
    List<TransactionDto> findAllTransactionsByUserId(Integer userId);
}