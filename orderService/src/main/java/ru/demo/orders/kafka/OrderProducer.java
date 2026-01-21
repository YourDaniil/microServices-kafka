package ru.demo.orders.kafka;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class OrderProducer {
    private final KafkaTemplate<String, Object> kafkaTemplate;

    public OrderProducer(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendMessage(String topic, UUID key, Object payload) {
        System.out.println("Sending event to topic: " + topic + ", key: " + key);
        // ключи нужны, если важен порядок сообщений, в нашем случае да,
        // так как надо сначала получить сообщение о покупке,
        // а потом только менять его статус на "оплаченный"
        kafkaTemplate.send(topic, String.valueOf(key), payload);
    }
}
