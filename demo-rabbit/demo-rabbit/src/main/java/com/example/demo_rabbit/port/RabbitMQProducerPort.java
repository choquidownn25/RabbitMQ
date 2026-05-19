package com.example.demo_rabbit.port;

public interface RabbitMQProducerPort {
    void sendMessage(String message);
}
