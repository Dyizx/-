package com.example.stationery.service;

import com.example.stationery.dto.CardDTO;
import com.example.stationery.model.Account;
import com.example.stationery.model.Card;
import com.example.stationery.model.Client;
import com.example.stationery.repository.AccountRepository;
import com.example.stationery.repository.CardRepository;
import com.example.stationery.repository.ClientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CardService {

    private final CardRepository cardRepository;
    private final ClientRepository clientRepository;
    private final AccountRepository accountRepository;

    public List<Card> getAll() {
        return cardRepository.findAll();
    }

    public Card create(CardDTO dto) {
        Client client = clientRepository.findById(dto.getClientId())
                .orElseThrow(() -> new RuntimeException("Client not found"));

        Account account = accountRepository.findById(dto.getAccountId())
                .orElseThrow(() -> new RuntimeException("Account not found"));

        Card card = new Card();
        card.setNumber(dto.getNumber());
        card.setBalance(dto.getBalance());
        card.setClient(client);
        card.setAccount(account);

        return cardRepository.save(card);
    }

    public Card update(Long id, CardDTO dto) {
        Card card = cardRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Card not found"));

        Client client = clientRepository.findById(dto.getClientId())
                .orElseThrow(() -> new RuntimeException("Client not found"));

        Account account = accountRepository.findById(dto.getAccountId())
                .orElseThrow(() -> new RuntimeException("Account not found"));

        card.setNumber(dto.getNumber());
        card.setBalance(dto.getBalance());
        card.setClient(client);
        card.setAccount(account);

        return cardRepository.save(card);
    }

    public void delete(Long id) {
        Card card = cardRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Card not found"));

        cardRepository.delete(card);
    }

    public CardDTO findDtoById(Long id) {
        Card card = cardRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Card not found"));

        CardDTO dto = new CardDTO();
        dto.setNumber(card.getNumber());
        dto.setBalance(card.getBalance());
        dto.setClientId(card.getClient() != null ? card.getClient().getId() : null);
        dto.setAccountId(card.getAccount() != null ? card.getAccount().getId() : null);

        return dto;
    }
}