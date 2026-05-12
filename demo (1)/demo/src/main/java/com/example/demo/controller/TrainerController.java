package com.example.demo.controller;

import com.example.demo.model.Trainer;
import com.example.demo.model.Client;
import com.example.demo.repository.TrainerRepository;
import com.example.demo.repository.ClientRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/trainers")
public class TrainerController {

    private final TrainerRepository trainerRepository;
    private final ClientRepository clientRepository;

    // Впроваджуємо обидва репозиторії
    public TrainerController(TrainerRepository trainerRepository, ClientRepository clientRepository) {
        this.trainerRepository = trainerRepository;
        this.clientRepository = clientRepository;
    }

    @GetMapping
    public List<Trainer> getAllTrainers() {
        return trainerRepository.findAll();
    }

    @PostMapping
    public Trainer addTrainer(@RequestBody Trainer trainer) {
        return trainerRepository.save(trainer);
    }

    // НОВИЙ МЕТОД: Безпечне видалення
    @DeleteMapping("/{id}")
    public void deleteTrainer(@PathVariable Long id) {
        log.info("Видалення тренера з ID: {}", id);

        List<Client> clients = clientRepository.findAll();
        for (Client client : clients) {
            if (client.getTrainer() != null && client.getTrainer().getId().equals(id)) {
                client.setTrainer(null);
                clientRepository.save(client);
            }
        }

        trainerRepository.deleteById(id);
    }
}