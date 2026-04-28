package com.example.stationery.service;

import com.example.stationery.dto.AccountDTO;
import com.example.stationery.model.Account;
import com.example.stationery.model.Client;
import com.example.stationery.repository.AccountRepository;
import com.example.stationery.repository.ClientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepository accountRepository;
    private final ClientRepository clientRepository;

    @Cacheable("accounts")
    public List<Account> findAll() {
        return accountRepository.findAll();
    }

    @Cacheable(value = "accountById", key = "#id")
    public AccountDTO findDtoById(Long id) {
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        AccountDTO dto = new AccountDTO();
        dto.setOwner(account.getOwner());
        dto.setBalance(account.getBalance());

        if (account.getClient() != null) {
            dto.setClientId(account.getClient().getId());
        }

        return dto;
    }

    @CacheEvict(value = {"accounts", "accountById"}, allEntries = true)
    public Account create(AccountDTO dto) {
        Client client = clientRepository.findById(dto.getClientId())
                .orElseThrow(() -> new RuntimeException("Client not found"));

        Account account = new Account();
        account.setOwner(dto.getOwner());
        account.setBalance(dto.getBalance());
        account.setClient(client);

        return accountRepository.save(account);
    }

    @CacheEvict(value = {"accounts", "accountById"}, allEntries = true)
    public Account update(Long id, AccountDTO dto) {
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        Client client = clientRepository.findById(dto.getClientId())
                .orElseThrow(() -> new RuntimeException("Client not found"));

        account.setOwner(dto.getOwner());
        account.setBalance(dto.getBalance());
        account.setClient(client);

        return accountRepository.save(account);
    }

    @CacheEvict(value = {"accounts", "accountById"}, allEntries = true)
    public void deleteById(Long id) {
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        accountRepository.delete(account);
    }
}