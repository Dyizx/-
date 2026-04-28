package com.example.stationery.service;

import com.example.stationery.dto.TransactionDTO;
import com.example.stationery.model.Account;
import com.example.stationery.model.Transaction;
import com.example.stationery.repository.AccountRepository;
import com.example.stationery.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final AccountRepository accountRepository;

    public List<Transaction> getAll() {
        return transactionRepository.findAll();
    }

    public Transaction create(TransactionDTO dto) {
        Account fromAccount = accountRepository.findById(dto.getFromAccountId())
                .orElseThrow(() -> new RuntimeException("Sender account not found"));

        Account toAccount = accountRepository.findById(dto.getToAccountId())
                .orElseThrow(() -> new RuntimeException("Receiver account not found"));

        Transaction transaction = new Transaction();
        transaction.setFromAccount(fromAccount);
        transaction.setToAccount(toAccount);
        transaction.setAmount(dto.getAmount());

        return transactionRepository.save(transaction);
    }

    public Transaction update(Long id, TransactionDTO dto) {
        Transaction transaction = transactionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transaction not found"));

        Account fromAccount = accountRepository.findById(dto.getFromAccountId())
                .orElseThrow(() -> new RuntimeException("Sender account not found"));

        Account toAccount = accountRepository.findById(dto.getToAccountId())
                .orElseThrow(() -> new RuntimeException("Receiver account not found"));

        transaction.setFromAccount(fromAccount);
        transaction.setToAccount(toAccount);
        transaction.setAmount(dto.getAmount());

        return transactionRepository.save(transaction);
    }

    public void delete(Long id) {
        Transaction transaction = transactionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transaction not found"));

        transactionRepository.delete(transaction);
    }

    public TransactionDTO findDtoById(Long id) {
        Transaction transaction = transactionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transaction not found"));

        TransactionDTO dto = new TransactionDTO();
        dto.setFromAccountId(
                transaction.getFromAccount() != null ? transaction.getFromAccount().getId() : null
        );
        dto.setToAccountId(
                transaction.getToAccount() != null ? transaction.getToAccount().getId() : null
        );
        dto.setAmount(transaction.getAmount());

        return dto;
    }

    @Transactional
    public Transaction transfer(TransactionDTO dto) {
        Account fromAccount = accountRepository.findById(dto.getFromAccountId())
                .orElseThrow(() -> new RuntimeException("Sender account not found"));

        Account toAccount = accountRepository.findById(dto.getToAccountId())
                .orElseThrow(() -> new RuntimeException("Receiver account not found"));

        if (fromAccount.getBalance() < dto.getAmount()) {
            throw new RuntimeException("Not enough money");
        }

        fromAccount.setBalance(fromAccount.getBalance() - dto.getAmount());
        toAccount.setBalance(toAccount.getBalance() + dto.getAmount());

        accountRepository.save(fromAccount);
        accountRepository.save(toAccount);

        Transaction transaction = new Transaction();
        transaction.setFromAccount(fromAccount);
        transaction.setToAccount(toAccount);
        transaction.setAmount(dto.getAmount());

        return transactionRepository.save(transaction);
    }
}