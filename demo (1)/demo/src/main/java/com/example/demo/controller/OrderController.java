package com.example.demo.controller;

import com.example.demo.model.Order;
import com.example.demo.service.OrderService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clients/{clientId}/orders") // Вкладений шлях для зв'язку[cite: 1]
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public Order createOrder(@PathVariable("clientId") Long clientId, @RequestBody Order order) {
        return orderService.createOrder(clientId, order);
    }

    @GetMapping
    public List<Order> getOrdersByClient(@PathVariable("clientId") Long clientId) {
        return orderService.getOrdersByClient(clientId);
    }

    @DeleteMapping("/{orderId}")
    public void deleteOrder(@PathVariable("clientId") Long clientId, @PathVariable("orderId") Long orderId) {
        orderService.deleteOrder(orderId);
    }
}