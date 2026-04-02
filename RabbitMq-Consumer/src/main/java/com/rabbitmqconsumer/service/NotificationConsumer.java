package com.rabbitmqconsumer.service;

import com.rabbitmqconsumer.config.RabbitConfig;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class NotificationConsumer {
    @RabbitListener(queues = RabbitConfig.NOTIFICATION_QUEUE)
    public void sendNotification(String message){

        System.out.println("Notification send for order : " + message);
    }
}
