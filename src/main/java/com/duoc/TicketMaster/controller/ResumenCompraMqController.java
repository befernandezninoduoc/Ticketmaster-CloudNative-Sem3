package com.duoc.TicketMaster.controller;

import com.duoc.TicketMaster.dto.ResumenCompraMessage;
import com.duoc.TicketMaster.model.ResumenCompraMq;
import com.duoc.TicketMaster.messaging.ResumenCompraConsumer;
import com.duoc.TicketMaster.messaging.ResumenCompraProducer;
import com.duoc.TicketMaster.repository.ResumenCompraMqRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/resumenes/mq")
public class ResumenCompraMqController {

    private final ResumenCompraProducer producer;
    private final ResumenCompraConsumer consumer;
    private final ResumenCompraMqRepository repository;

    public ResumenCompraMqController(
            ResumenCompraProducer producer,
            ResumenCompraConsumer consumer,
            ResumenCompraMqRepository repository) {
        this.producer = producer;
        this.consumer = consumer;
        this.repository = repository;
    }

    @PostMapping("/publicar")
    public ResponseEntity<String> publicarEnCola(@RequestBody ResumenCompraMessage message) {
        producer.enviarBoleta(message);
        return ResponseEntity.ok("Boleta enviada a la cola RabbitMQ");
    }

    @PostMapping("/guardar")
    public ResponseEntity<ResumenCompraMq> guardarDirectoDesdeMensaje(@RequestBody ResumenCompraMessage message) {
        producer.enviarBoleta(message);
        ResumenCompraMq entity = new ResumenCompraMq();
        entity.setCodigoBoleta(message.getCodigoBoleta());
        entity.setEvento(message.getEvento());
        entity.setCantidadEntradas(message.getCantidadEntradas());
        entity.setMontoTotal(message.getMontoTotal());
        entity.setCorreoComprador(message.getCorreoComprador());
        entity.setFechaEmision(message.getFechaEmision());
        return ResponseEntity.ok(repository.save(entity));
    }

    @GetMapping
    public ResponseEntity<List<ResumenCompraMq>> listarGuardadosEnOracle() {
        return ResponseEntity.ok(repository.findAll());
    }
}