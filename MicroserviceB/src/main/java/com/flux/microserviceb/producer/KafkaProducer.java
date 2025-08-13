package com.flux.microserviceb.producer;

import com.flux.microserviceb.entity.UserEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducer {
    private final KafkaTemplate<String, UserEvent> kafkaTemplate;
    public static final String TOPIC = "topic.b";

    public KafkaProducer(KafkaTemplate<String, UserEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendMessage(UserEvent message) {
        kafkaTemplate.send(TOPIC, message);
        System.out.printf("B -> Kafka Message sent: %s%n", message);
    }
}
