package com.producer_service.producer_service;

import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    public static final String QUEUE_NAME = "exampleQueue2";

    @Bean
    public Queue exampleQueue2() {
        return new Queue(QUEUE_NAME, true);
    }
}