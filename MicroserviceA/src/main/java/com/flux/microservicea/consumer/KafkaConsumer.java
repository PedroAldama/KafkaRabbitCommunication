package com.flux.microservicea.consumer;

import com.flux.microservicea.entity.UserEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumer {
    @KafkaListener(topics = "topic.b", groupId = "group.microservice-a")
    public void listen(UserEvent message) {
        System.out.println(message);
    }
}
