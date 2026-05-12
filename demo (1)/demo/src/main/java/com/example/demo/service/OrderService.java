package com.example.demo.service;

import com.example.demo.model.Client;
import com.example.demo.model.Order;
import com.example.demo.repository.ClientRepository;
import com.example.demo.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final ClientRepository clientRepository;

    public OrderService(OrderRepository orderRepository, ClientRepository clientRepository) {
        this.orderRepository = orderRepository;
        this.clientRepository = clientRepository;
    }

    // Створення абонемента для конкретного клієнта
    public Order createOrder(Long clientId, Order order) {
        // Шукаємо клієнта, якщо немає - кидаємо помилку
        Client client = clientRepository.findById(clientId)
                .orElseThrow(() -> new RuntimeException("Клієнта з ID " + clientId + " не знайдено"));

        // Прив'язуємо замовлення до клієнта перед збереженням
        order.setClient(client);
        return orderRepository.save(order);
    }

    // Отримання всіх абонементів клієнта
    public List<Order> getOrdersByClient(Long clientId) {
        return orderRepository.findByClientId(clientId);
    }

    // Видалення абонемента
    public void deleteOrder(Long orderId) {
        orderRepository.deleteById(orderId);
    }
}