package ru.demo.orders.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import ru.demo.orders.kafka.OrderProducer;
import ru.demo.orders.service.OrderService;

import java.util.UUID;

@RestController
public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("api/order")
    public UUID createOrder(@RequestBody CreateOrderRequest createOrderRequest) {
        // Это вся логика должна быть в сервисе, контроллер должен только принять сообщение и отдать ответ!
        return orderService.createOrder(createOrderRequest);
    }
}
