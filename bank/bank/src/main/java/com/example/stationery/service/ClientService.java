package com.example.stationery.service;

import com.example.stationery.dto.ClientDTO;
import com.example.stationery.model.Client;
import com.example.stationery.repository.ClientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClientService {

    private final ClientRepository clientRepository;

    @Cacheable("clients")
    public List<Client> getAll() {
        return clientRepository.findAll();
    }

    @Cacheable(value = "clientById", key = "#id")
    public ClientDTO findDtoById(Long id) {
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Client not found"));

        ClientDTO dto = new ClientDTO();
        dto.setName(client.getName());
        dto.setEmail(client.getEmail());

        return dto;
    }

    @CacheEvict(value = {"clients", "clientById"}, allEntries = true)
    public Client create(ClientDTO dto) {
        Client client = new Client();
        client.setName(dto.getName());
        client.setEmail(dto.getEmail());

        return clientRepository.save(client);
    }

    @CacheEvict(value = {"clients", "clientById"}, allEntries = true)
    public Client update(Long id, ClientDTO dto) {
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Client not found"));

        client.setName(dto.getName());
        client.setEmail(dto.getEmail());

        return clientRepository.save(client);
    }

    @CacheEvict(value = {"clients", "clientById"}, allEntries = true)
    public void delete(Long id) {
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Client not found"));

        clientRepository.delete(client);
    }
}