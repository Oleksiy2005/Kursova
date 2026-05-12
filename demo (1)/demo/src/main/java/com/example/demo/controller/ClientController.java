package com.example.demo.controller;

import com.example.demo.model.Client;
import com.example.demo.service.ClientService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j // Анотація Lombok для генерації логера[cite: 1]
@RestController
@RequestMapping("/clients")
public class ClientController {

    private final ClientService clientService;

    public ClientController(ClientService clientService) {
        this.clientService = clientService;
    }

    @GetMapping
    public List<Client> getAllClients() {
        log.info("Отримано GET-запит на пошук всіх клієнтів фітнес-клубу"); // Записуємо подію в лог[cite: 1]
        return clientService.getAllClients();
    }

    @PostMapping
    public Client createClient(@RequestBody Client client) {
        log.info("Отримано POST-запит на створення нового клієнта: {}", client.getFullName());
        return clientService.createClient(client);
    }

    @PutMapping("/{clientId}/trainer/{trainerId}")
    public Client assignTrainer(@PathVariable("clientId") Long clientId, @PathVariable("trainerId") Long trainerId) {
        log.info("Отримано PUT-запит: Призначення тренера ID {} для клієнта ID {}", trainerId, clientId);
        return clientService.assignTrainerToClient(clientId, trainerId);
    }

    @DeleteMapping("/{id}")
    public void deleteClient(@PathVariable Long id) {
        log.info("Отримано DELETE-запит: видалення клієнта з ID {}", id);
        clientService.deleteClient(id);
    }
}