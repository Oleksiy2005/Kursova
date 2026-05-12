package com.example.demo.service;

import com.example.demo.model.Client;
import com.example.demo.model.Trainer;
import com.example.demo.repository.ClientRepository;
import com.example.demo.repository.TrainerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClientService {

    private final ClientRepository clientRepository;
    private final TrainerRepository trainerRepository;

    // Spring автоматично підставить обидва репозиторії при створенні сервісу
    public ClientService(ClientRepository clientRepository, TrainerRepository trainerRepository) {
        this.clientRepository = clientRepository;
        this.trainerRepository = trainerRepository;
    }

    public List<Client> getAllClients() {
        return clientRepository.findAll();
    }

    public Client createClient(Client client) {
        return clientRepository.save(client);
    }

    public Optional<Client> getClientByEmail(String email) {
        return clientRepository.findByEmail(email);
    }

    public void deleteClient(Long id) {
        clientRepository.deleteById(id);
    }

    // Новий метод для призначення існуючого тренера клієнту
    public Client assignTrainerToClient(Long clientId, Long trainerId) {
        Client client = clientRepository.findById(clientId)
                .orElseThrow(() -> new RuntimeException("Клієнта з ID " + clientId + " не знайдено"));

        Trainer trainer = trainerRepository.findById(trainerId)
                .orElseThrow(() -> new RuntimeException("Тренера з ID " + trainerId + " не знайдено"));

        client.setTrainer(trainer);
        return clientRepository.save(client); // Зберігаємо оновленого клієнта в БД
    }
}