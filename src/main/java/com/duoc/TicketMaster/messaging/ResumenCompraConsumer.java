package com.duoc.TicketMaster.messaging;

import com.duoc.TicketMaster.dto.ResumenCompraMessage;
import com.duoc.TicketMaster.model.ResumenCompraMq;
import com.duoc.TicketMaster.repository.ResumenCompraMqRepository;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class ResumenCompraConsumer {

    private final ResumenCompraMqRepository repository;

    public ResumenCompraConsumer(ResumenCompraMqRepository repository) {
        this.repository = repository;
    }

    @RabbitListener(queues = "${app.rabbitmq.queue}")
    public void consumirResumenCompra(ResumenCompraMessage msg) {
        try {
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return;
        }

        ResumenCompraMq resumenMq = new ResumenCompraMq();
        resumenMq.setCodigoBoleta(msg.getCodigoBoleta());
        resumenMq.setEvento(msg.getEvento());
        resumenMq.setCantidadEntradas(msg.getCantidadEntradas());
        resumenMq.setMontoTotal(msg.getMontoTotal());
        resumenMq.setCorreoComprador(msg.getCorreoComprador());
        resumenMq.setFechaEmision(msg.getFechaEmision());
        repository.save(resumenMq);
    }
}