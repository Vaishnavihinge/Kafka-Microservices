package com.rabbitmqconsumer.config;


import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.FanoutExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
 public class RabbitConfig {

    public static final String INVENTORY_QUEUE= "inventoryQueue";
    public static final String NOTIFICATION_QUEUE= "notificationQueue";
    public static final String Exchange= "orderExchange";

    @Bean
    public Queue inventoryQueue(){
        return new Queue(INVENTORY_QUEUE);
    }

    @Bean
    public Queue notificationQueue(){
        return new Queue(NOTIFICATION_QUEUE);
    }

    @Bean
    public FanoutExchange exchange(){
        return new FanoutExchange(Exchange);
    }

    @Bean
    public Binding inventoryBinding(){
        return BindingBuilder.bind(inventoryQueue())
                .to(exchange());
    }

    @Bean
    public Binding notificationBinding() {
        return BindingBuilder.bind(notificationQueue())
                .to(exchange());
    }
 }
