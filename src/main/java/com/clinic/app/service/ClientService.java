package com.clinic.app.service;

import com.clinic.app.model.Client;
import com.clinic.app.repository.ClientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ClientService {

    private final ClientRepository clientRepository;

    public Client createClient(Client client) {
        if (clientRepository.findByCpf(client.getCpf()).isPresent()) {
            throw new RuntimeException("Cliente com este CPF já existe");
        }
        return clientRepository.save(client);
    }

    public List<Client> getAllClients() {
        return clientRepository.findAll();
    }

    public Optional<Client> getClientByCpf(String cpf) {
        return clientRepository.findByCpf(cpf);
    }

    public Client updateClient(String cpf, Client clientDetails) {
        Client client = clientRepository.findByCpf(cpf)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));
        client.setName(clientDetails.getName());
        return clientRepository.save(client);
    }

    @Transactional
    public void deleteClient(String cpf) {
        clientRepository.deleteByCpf(cpf);
    }
}
