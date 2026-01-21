package ru.demo.orders.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.demo.common.events.KafkaTopics;
import ru.demo.common.events.OrderCreatedEvent;
import ru.demo.orders.controller.CreateOrderRequest;
import ru.demo.orders.domain.OrderRepository;
import ru.demo.orders.domain.Order;
import ru.demo.orders.kafka.OrderProducer;

import java.time.Instant;
import java.util.UUID;

@Service
public class OrderService {
    private final OrderRepository orderRepository;
    private final OrderProducer orderProducer;

    public OrderService(OrderRepository orderRepository, OrderProducer orderProducer) {
        this.orderRepository = orderRepository;
        this.orderProducer = orderProducer;
    }

    public UUID createOrder(CreateOrderRequest createOrderRequest) {
        UUID uuid = UUID.randomUUID();

        OrderCreatedEvent orderCreatedEvent = new OrderCreatedEvent(
                uuid,
                createOrderRequest.getAmount(),
                createOrderRequest.getCurrency(),
                createOrderRequest.getUserId(),
                Instant.now()
        );
        saveOrder(new Order(
                uuid,
                createOrderRequest.getAmount(),
                createOrderRequest.getCurrency(),
                createOrderRequest.getUserId(),
                orderCreatedEvent.createdAt(),
                null,
                null,
                null
        ));
        orderProducer.sendMessage(KafkaTopics.ORDERS, uuid, orderCreatedEvent);
        return uuid;
    }

    @Transactional
    public Order saveOrder(Order order) {
        return orderRepository.save(order);
    }

    @Transactional
    public Order updateOrder(UUID orderId, Boolean isSuccess,
                             String failReason, Instant processedAt) {
        Order order1 = orderRepository.findById(orderId).
                orElseThrow(() -> new RuntimeException("Order: " + orderId + " not found!"));
        order1.setSuccess(isSuccess);
        order1.setFailReason(failReason);
        order1.setProcessedAt(processedAt);
        return orderRepository.save(order1);
    }
}
