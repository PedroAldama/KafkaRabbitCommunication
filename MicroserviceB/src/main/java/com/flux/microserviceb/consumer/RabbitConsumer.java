package com.flux.microserviceb.consumer;

import com.flux.microserviceb.entity.UserEvent;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class RabbitConsumer {

    @RabbitListener(queues = "queue.a")
    public void receiveMessage(UserEvent message) {
        System.out.println(message);
    }
}
