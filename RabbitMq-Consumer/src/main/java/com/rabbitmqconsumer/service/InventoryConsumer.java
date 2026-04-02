package com.rabbitmqconsumer.service;

import com.rabbitmqconsumer.config.RabbitConfig;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class InventoryConsumer {

    @RabbitListener(queues = RabbitConfig.INVENTORY_QUEUE)
    public void updateStock(String message){

        System.out.println("Inventory updated for : " + message);
    }
}
