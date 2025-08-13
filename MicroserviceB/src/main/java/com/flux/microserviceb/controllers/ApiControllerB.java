package com.flux.microserviceb.controllers;

import com.flux.microserviceb.entity.UserEvent;
import com.flux.microserviceb.producer.KafkaProducer;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/b")
public class ApiControllerB {
    private final KafkaProducer kafkaProducer;

    public ApiControllerB(KafkaProducer kafkaProducer) {
        this.kafkaProducer = kafkaProducer;
    }

    @PostMapping("/send")
    public ResponseEntity<UserEvent> sendMessage(@RequestBody UserEvent message) {
        kafkaProducer.sendMessage(message);
        return ResponseEntity.ok(message);
    }
}
