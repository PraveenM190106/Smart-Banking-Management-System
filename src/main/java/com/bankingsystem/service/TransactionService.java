package com.bankingsystem.service;

import com.bankingsystem.model.Transaction;
import com.bankingsystem.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepository transactionRepository;

    public Transaction saveTransaction(Transaction transaction) {
        return transactionRepository.save(transaction);
    }

    public List<Transaction> getMiniStatement(Long accountId) {
        return transactionRepository.findByAccountId(accountId);
    }
}