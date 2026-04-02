package com.rabbitmqproducer.service;

import com.rabbitmqproducer.config.RabbitConfig;
import com.rabbitmqproducer.dto.Order;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
public class MessageProducer {

    private final RabbitTemplate rabbitTemplate;

    public MessageProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void sendOrder(Order order){
        rabbitTemplate.convertAndSend(RabbitConfig.Exchange,
               " ", order);
    }
}
