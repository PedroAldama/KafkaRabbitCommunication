package com.flux.microservicea.productor;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;
import com.flux.microservicea.entity.UserEvent;

@Service
public class RabbitProducerServiceA {
    private final RabbitTemplate rabbitTemplate;
    private static final String QUEUE = "queue.a";


    public RabbitProducerServiceA(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void send(UserEvent event) {
        rabbitTemplate.convertAndSend(QUEUE, event);
        System.out.println("A -> RabbitMQ enviado: " + event);
    }
}
