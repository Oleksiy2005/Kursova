package com.example.demo.controller;

import com.example.demo.model.Order;
import com.example.demo.repository.OrderRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/orders")
public class GlobalOrderController {

    private final OrderRepository orderRepository;

    public GlobalOrderController(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    // Отримуємо всі продані абонементи по всьому клубу
    @GetMapping
    public List<Order> getAllOrdersGlobally() {
        log.info("Отримано запит на всі абонементи для підрахунку статистики");
        return orderRepository.findAll();
    }
}