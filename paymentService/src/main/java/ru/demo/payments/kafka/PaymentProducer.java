package ru.demo.payments.kafka;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import ru.demo.common.events.PaymentProcessedEvent;

import java.time.Instant;
import java.util.UUID;

@Service
public class PaymentProducer {
    private final KafkaTemplate<String, Object> kafkaTemplate;

    public PaymentProducer(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendMessage(String topic, UUID key, PaymentProcessedEvent paymentProcessedEvent) {
        System.out.println("Sending event to topic: " + topic + ", key: " + key);
        kafkaTemplate.send(topic, String.valueOf(key), paymentProcessedEvent);
    }
}

