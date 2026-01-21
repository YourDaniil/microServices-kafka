package ru.demo.orders.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import ru.demo.common.events.OrderCreatedEvent;
import ru.demo.common.events.PaymentProcessedEvent;
import ru.demo.orders.service.OrderService;

import java.time.Instant;

@Component
public class OrderConsumer {
    private final OrderService orderService;

    public OrderConsumer(OrderService orderService) {
        this.orderService = orderService;
    }

    @KafkaListener(topics = "payment-events", groupId = "order-service-group")
    public void listen(PaymentProcessedEvent event) {
        orderService.updateOrder(
                event.orderUuid(),
                event.isSuccess(),
                event.failReason(),
                event.processedAt()
        );
        System.out.println("\"Order " + event.orderUuid() + " processed. Success: " + event.isSuccess());
    }
}
