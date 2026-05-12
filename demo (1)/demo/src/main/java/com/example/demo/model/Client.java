package com.example.demo.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import java.util.List;

@Entity
@Table(name = "clients")
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "ПІБ не може бути порожнім")
    private String fullName;

    @Email(message = "Некоректний формат email")
    @NotBlank
    private String email;

    @Pattern(regexp = "^(\\+38)?0\\d{9}$", message = "Телефон має бути у форматі 0XXXXXXXXX або +380XXXXXXXXX")
    private String phone;

    private Boolean isActive = true;

    @OneToMany(mappedBy = "client", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<Order> orders;

    // Зв'язок ManyToOne з Trainer (Кілька клієнтів можуть мати одного тренера)[cite: 1]
    @ManyToOne
    @JoinColumn(name = "trainer_id")
    private Trainer trainer;

    public Client() {}

    // Геттери та сеттери
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public Boolean getActive() { return isActive; }
    public void setActive(Boolean active) { this.isActive = active; }

    public List<Order> getOrders() { return orders; }
    public void setOrders(List<Order> orders) { this.orders = orders; }

    public Trainer getTrainer() { return trainer; }
    public void setTrainer(Trainer trainer) { this.trainer = trainer; }
}