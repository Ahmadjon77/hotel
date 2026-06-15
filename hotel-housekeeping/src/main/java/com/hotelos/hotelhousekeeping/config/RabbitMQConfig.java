package com.hotelos.hotelhousekeeping.config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    public static final String ROOM_RELEASED_QUEUE = "room.released";
    public static final String ROOM_CLEANED_QUEUE = "room.cleaned";
    public static final String HOTEL_EXCHANGE = "hotel.exchange";

    @Bean
    public TopicExchange hotelExchange() {
        return new TopicExchange(HOTEL_EXCHANGE);
    }

    @Bean
    public Queue roomReleasedQueue() {
        return new Queue(ROOM_RELEASED_QUEUE, true);
    }

    @Bean
    public Queue roomCleanedQueue() {
        return new Queue(ROOM_CLEANED_QUEUE, true);
    }

    @Bean
    public Binding roomReleasedBinding() {
        return BindingBuilder.bind(roomReleasedQueue())
                .to(hotelExchange())
                .with(ROOM_RELEASED_QUEUE);
    }

    @Bean
    public Binding roomCleanedBinding() {
        return BindingBuilder.bind(roomCleanedQueue())
                .to(hotelExchange())
                .with(ROOM_CLEANED_QUEUE);
    }

    @Bean
    public org.springframework.web.client.RestTemplate restTemplate() {
        return new org.springframework.web.client.RestTemplate();
    }

    @Bean
    public JacksonJsonMessageConverter messageConverter() {
        return new JacksonJsonMessageConverter();
    }

    @Bean
    public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory) {
        RabbitTemplate template = new RabbitTemplate(connectionFactory);
        template.setMessageConverter(messageConverter());
        return template;
    }
}