package com.rabbitmqproducer.controller;

import com.rabbitmqproducer.dto.Order;
import com.rabbitmqproducer.service.MessageProducer;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class MessageController {

    private final MessageProducer messageProducer;

    public MessageController(MessageProducer messageProducer) {
        this.messageProducer = messageProducer;
    }

    @PostMapping("/send")
    public String placeOrder(@RequestBody Order order){
        messageProducer.sendOrder(order);
        return "Order sent successfully";
    }
}
