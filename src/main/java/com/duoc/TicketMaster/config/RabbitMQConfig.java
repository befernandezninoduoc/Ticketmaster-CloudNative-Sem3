package com.duoc.TicketMaster.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    @Value("${app.rabbitmq.queue}")
    private String queueName;

    @Value("${app.rabbitmq.exchange}")
    private String exchangeName;

    @Value("${app.rabbitmq.routing-key}")
    private String routingKey;

    @Bean
    public Queue resumenCompraQueue() {
        return new Queue(queueName, true);
    }

    @Bean
    public DirectExchange resumenCompraExchange() {
        return new DirectExchange(exchangeName, true, false);
    }

    @Bean
    public Binding resumenCompraBinding(Queue resumenCompraQueue, DirectExchange resumenCompraExchange) {
        return BindingBuilder.bind(resumenCompraQueue).to(resumenCompraExchange).with(routingKey);
    }

    @Bean
    public MessageConverter jsonMessageConverter() {
        return new JacksonJsonMessageConverter();
    }
}