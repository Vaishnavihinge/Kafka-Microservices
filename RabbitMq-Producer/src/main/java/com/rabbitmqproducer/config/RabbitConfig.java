package com.rabbitmqproducer.config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import static org.springframework.amqp.core.Binding.DestinationType.QUEUE;


@Configuration
public class RabbitConfig {

    public static final String Exchange= "orderExchange";
    public static final String INVENTORY_QUEUE= "inventoryQueue";
    public static final String NOTIFICATION_QUEUE= "notificationQueue";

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
    public Binding notificationBinding(){
        return BindingBuilder.bind(notificationQueue())
                .to(exchange());
    }

    @Bean
    public JacksonJsonMessageConverter jacksonJsonMessageConverter(){
        return new JacksonJsonMessageConverter();
    }
}
