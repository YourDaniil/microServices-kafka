package ru.demo.payments.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import ru.demo.common.events.KafkaTopics;
import ru.demo.common.events.OrderCreatedEvent;
import ru.demo.common.events.PaymentProcessedEvent;

import java.time.Instant;
import java.util.UUID;

@Component
public class PaymentConsumer {

    private final PaymentProducer paymentProducer;

    public PaymentConsumer(PaymentProducer paymentProducer) {
        this.paymentProducer = paymentProducer;
    }

    @KafkaListener(topics = "order-events", groupId = "payment-service-group")
    public void listen(OrderCreatedEvent event) {
        System.out.println("Payment processing...");

        try {
            Thread.sleep(5000); // Имитация работы банка
            System.out.println("Payment processed successfully!");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        PaymentProcessedEvent paymentProcessedEvent = new PaymentProcessedEvent(
                event.orderUuid(),
                true,
                null,
                Instant.now()
        );

        paymentProducer.sendMessage(KafkaTopics.PAYMENTS, event.orderUuid(), paymentProcessedEvent);
    }
}
