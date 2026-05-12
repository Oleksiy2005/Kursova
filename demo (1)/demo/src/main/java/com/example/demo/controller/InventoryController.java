package com.example.demo.controller;

import com.example.demo.model.Inventory;
import com.example.demo.repository.InventoryRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/inventory")
public class InventoryController {

    private final InventoryRepository inventoryRepository;

    public InventoryController(InventoryRepository inventoryRepository) {
        this.inventoryRepository = inventoryRepository;
    }

    // Отримання всього інвентарю
    @GetMapping
    public List<Inventory> getAllInventory() {
        log.info("Отримано запит на список інвентарю");
        return inventoryRepository.findAll();
    }

    // Додавання нового тренажера
    @PostMapping
    public Inventory addInventory(@RequestBody Inventory inventory) {
        log.info("Додавання нового інвентарю: {}", inventory.getEquipmentName());
        return inventoryRepository.save(inventory);
    }

    // Видалення (списання) інвентарю
    @DeleteMapping("/{id}")
    public void deleteInventory(@PathVariable Long id) {
        log.info("Видалення інвентарю з ID: {}", id);
        inventoryRepository.deleteById(id);
    }
}