package com.clinic.app.controller;

import com.clinic.app.model.Client;
import com.clinic.app.service.ClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/clients")
@RequiredArgsConstructor
public class ClientController {

    private final ClientService clientService;

    //CRIA O PACIENTE
    @PostMapping
    public ResponseEntity<Client> createClient(@RequestBody Client client) {
        return ResponseEntity.ok(clientService.createClient(client));
    }
    //BUSCA TODOS OS PACIENTES
    @GetMapping
    public ResponseEntity<List<Client>> getAllClients() {
        return ResponseEntity.ok(clientService.getAllClients());
    }

    //BUSCA PACIENTE PELO CPF
    @GetMapping("/{cpf}")
    public ResponseEntity<Client> getClientByCpf(@PathVariable String cpf) {
        return clientService.getClientByCpf(cpf)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    //ALTERA PACIENTE PELO CPF
    @PutMapping("/{cpf}")
    public ResponseEntity<Client> updateClient(@PathVariable String cpf, @RequestBody Client clientDetails) {
        try {
            return ResponseEntity.ok(clientService.updateClient(cpf, clientDetails));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    //DELETA PACIENTE PELO CPF
    @DeleteMapping("/{cpf}")
    public ResponseEntity<Void> deleteClient(@PathVariable String cpf) {
        clientService.deleteClient(cpf);
        return ResponseEntity.noContent().build();
    }
}
