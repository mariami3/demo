package com.example.demoppr5.service;

import com.example.demoppr5.model.Order;
import com.example.demoppr5.repository.OrderRepository;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

@Service
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    // Асинхронное создание нового заказа
    @Async
    public CompletableFuture<Order> saveOrderAsync(Order order) {
        return CompletableFuture.completedFuture(orderRepository.save(order));
    }

    // Синхронное сохранение для PUT
    public Order saveOrderSync(Order order) {
        return orderRepository.save(order);
    }

    // Удаление заказа
    public void deleteOrder(Long id) {
        orderRepository.deleteById(id);
    }

    // Получение всех заказов
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    // Получение заказа по ID
    public Optional<Order> getOrderById(Long id) {
        return orderRepository.findById(id);
    }
}
