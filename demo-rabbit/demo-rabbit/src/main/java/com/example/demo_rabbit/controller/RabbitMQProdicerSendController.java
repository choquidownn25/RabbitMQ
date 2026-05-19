package com.example.demo_rabbit.controller;

import com.example.demo_rabbit.port.RabbitMQProducerPort;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/rabbitmq/producer")
@RequiredArgsConstructor
public class RabbitMQProdicerSendController {
    private final RabbitMQProducerPort rabbitMQProducerPort;

    @PostMapping("/send")
    public ResponseEntity<String> sendMessage(@RequestBody String message) {
        rabbitMQProducerPort.sendMessage(message);
        return ResponseEntity.ok("Message sent to RabbitMQ: " + message);
    }
}
