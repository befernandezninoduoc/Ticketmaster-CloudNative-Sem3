package com.duoc.TicketMaster.messaging;

import com.duoc.TicketMaster.dto.ResumenCompraMessage;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class ResumenCompraProducer {

    private final RabbitTemplate rabbitTemplate;

    @Value("${app.rabbitmq.exchange}")
    private String exchangeName;

    @Value("${app.rabbitmq.routing-key}")
    private String routingKey;

    public ResumenCompraProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void enviarBoleta(ResumenCompraMessage message) {
        if (message.getFechaEmision() == null) {
            message.setFechaEmision(LocalDateTime.now());
        }
        rabbitTemplate.convertAndSend(exchangeName, routingKey, message);
    }
}