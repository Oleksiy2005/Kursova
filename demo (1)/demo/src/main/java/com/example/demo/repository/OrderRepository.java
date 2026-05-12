package com.example.demo.repository;

import com.example.demo.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {

    // Spring Data JPA автоматично згенерує SQL-запит на основі назви методу
    List<Order> findByClientId(Long clientId);

    // Кастомний метод для пошуку за статусом (наприклад, тільки ACTIVE)
    List<Order> findByStatus(Order.Status status);
}