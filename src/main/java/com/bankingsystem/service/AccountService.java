package com.bankingsystem.service;

import com.bankingsystem.model.Account;
import com.bankingsystem.model.Transaction;
import com.bankingsystem.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AccountService {

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private TransactionService transactionService;

    public Account createAccount(Account account) {
        return accountRepository.save(account);
    }

    public Account getAccount(Long id) {
        return accountRepository.findById(id).orElse(null);
    }

    public Account deposit(Long id, Double amount) {

        Account account = accountRepository.findById(id).orElse(null);

        if (account == null) {
            return null;
        }

        account.setBalance(account.getBalance() + amount);

        Transaction transaction = new Transaction();
        transaction.setAccountId(id);
        transaction.setType("DEPOSIT");
        transaction.setAmount(amount);

        transactionService.saveTransaction(transaction);

        return accountRepository.save(account);
    }

    public Account withdraw(Long id, Double amount) {

        Account account = accountRepository.findById(id).orElse(null);

        if (account == null) {
            return null;
        }

        if (account.getBalance() < amount) {
            return null;
        }

        if ((account.getBalance() - amount) < 1000) {
            return null;
        }

        account.setBalance(account.getBalance() - amount);

        Transaction transaction = new Transaction();
        transaction.setAccountId(id);
        transaction.setType("WITHDRAW");
        transaction.setAmount(amount);

        transactionService.saveTransaction(transaction);

        return accountRepository.save(account);
    }
    public String transfer(Long fromId, Long toId, Double amount) {

        Account sender = accountRepository.findById(fromId).orElse(null);
        Account receiver = accountRepository.findById(toId).orElse(null);

        if (sender == null || receiver == null) {
            return "Account Not Found";
        }

        if (sender.getBalance() < amount) {
            return "Insufficient Balance";
        }

        sender.setBalance(sender.getBalance() - amount);
        receiver.setBalance(receiver.getBalance() + amount);

        accountRepository.save(sender);
        accountRepository.save(receiver);

        Transaction debit = new Transaction();
        debit.setAccountId(fromId);
        debit.setType("TRANSFER_OUT");
        debit.setAmount(amount);
        transactionService.saveTransaction(debit);

        Transaction credit = new Transaction();
        credit.setAccountId(toId);
        credit.setType("TRANSFER_IN");
        credit.setAmount(amount);
        transactionService.saveTransaction(credit);

        return "Transfer Successful";
    }
}