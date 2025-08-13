package com.flux.microservicea.controllers;

import com.flux.microservicea.entity.UserEvent;
import com.flux.microservicea.productor.RabbitProducerServiceA;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/a")
public class ApiControllerA {
    private final RabbitProducerServiceA producerServiceA;
    public ApiControllerA(RabbitProducerServiceA producerServiceA) {
        this.producerServiceA = producerServiceA;
    }

    @PostMapping("/send")
    public ResponseEntity<String> sendMessage(@RequestBody UserEvent message) {
        producerServiceA.send(message);
        return ResponseEntity.ok("Message sent");
    }
}
