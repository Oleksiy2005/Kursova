package com.example.demo.service;

import com.example.demo.model.Inventory;
import com.example.demo.model.Trainer;
import com.example.demo.repository.InventoryRepository;
import com.example.demo.repository.TrainerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InventoryService {

    private final InventoryRepository inventoryRepository;
    private final TrainerRepository trainerRepository;

    public InventoryService(InventoryRepository inventoryRepository, TrainerRepository trainerRepository) {
        this.inventoryRepository = inventoryRepository;
        this.trainerRepository = trainerRepository;
    }

    public List<Inventory> getAllInventory() {
        return inventoryRepository.findAll();
    }

    public Inventory addInventory(Inventory inventory) {
        return inventoryRepository.save(inventory);
    }

    // Метод для призначення тренера відповідальним за інвентар
    public Inventory assignTrainerToInventory(Long inventoryId, Long trainerId) {
        Inventory inventory = inventoryRepository.findById(inventoryId)
                .orElseThrow(() -> new RuntimeException("Інвентар з ID " + inventoryId + " не знайдено"));

        Trainer trainer = trainerRepository.findById(trainerId)
                .orElseThrow(() -> new RuntimeException("Тренера з ID " + trainerId + " не знайдено"));

        inventory.setResponsibleTrainer(trainer);
        return inventoryRepository.save(inventory);
    }
}