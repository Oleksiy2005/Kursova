package com.example.demo.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "inventory")
public class Inventory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String equipmentName;
    private String gymZone; // Наприклад: "Кардіо", "Вільні ваги"
    private LocalDate lastMaintenanceDate;

    // Зв'язок з тренером, який відповідає за цей тренажер[cite: 1]
    @ManyToOne
    @JoinColumn(name = "trainer_id")
    @JsonIgnore // Уникаємо зациклення JSON[cite: 1]
    private Trainer responsibleTrainer;

    public Inventory() {}

    // Геттери та сеттери
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getEquipmentName() { return equipmentName; }
    public void setEquipmentName(String equipmentName) { this.equipmentName = equipmentName; }
    public String getGymZone() { return gymZone; }
    public void setGymZone(String gymZone) { this.gymZone = gymZone; }
    public LocalDate getLastMaintenanceDate() { return lastMaintenanceDate; }
    public void setLastMaintenanceDate(LocalDate lastMaintenanceDate) { this.lastMaintenanceDate = lastMaintenanceDate; }
    public Trainer getResponsibleTrainer() { return responsibleTrainer; }
    public void setResponsibleTrainer(Trainer responsibleTrainer) { this.responsibleTrainer = responsibleTrainer; }
}