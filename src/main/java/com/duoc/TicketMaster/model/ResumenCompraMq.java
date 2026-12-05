package com.duoc.TicketMaster.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "RESUMEN_COMPRA_MQ")
public class ResumenCompraMq {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "CODIGO_BOLETA", nullable = false, length = 100)
    private String codigoBoleta;

    @Column(name = "EVENTO", nullable = false, length = 200)
    private String evento;

    @Column(name = "CANTIDAD_ENTRADAS", nullable = false)
    private Integer cantidadEntradas;

    @Column(name = "MONTO_TOTAL", nullable = false, precision = 12, scale = 2)
    private BigDecimal montoTotal;

    @Column(name = "CORREO_COMPRADOR", length = 200)
    private String correoComprador;

    @Column(name = "FECHA_EMISION")
    private LocalDateTime fechaEmision;

    @Column(name = "FECHA_REGISTRO")
    private LocalDateTime fechaRegistro;

    @PrePersist
    protected void onCreate() {
        if (this.fechaRegistro == null) {
            this.fechaRegistro = LocalDateTime.now();
        }
    }

    // Getters y setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCodigoBoleta() { return codigoBoleta; }
    public void setCodigoBoleta(String codigoBoleta) { this.codigoBoleta = codigoBoleta; }
    public String getEvento() { return evento; }
    public void setEvento(String evento) { this.evento = evento; }
    public Integer getCantidadEntradas() { return cantidadEntradas; }
    public void setCantidadEntradas(Integer cantidadEntradas) { this.cantidadEntradas = cantidadEntradas; }
    public BigDecimal getMontoTotal() { return montoTotal; }
    public void setMontoTotal(BigDecimal montoTotal) { this.montoTotal = montoTotal; }
    public String getCorreoComprador() { return correoComprador; }
    public void setCorreoComprador(String correoComprador) { this.correoComprador = correoComprador; }
    public LocalDateTime getFechaEmision() { return fechaEmision; }
    public void setFechaEmision(LocalDateTime fechaEmision) { this.fechaEmision = fechaEmision; }
    public LocalDateTime getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(LocalDateTime fechaRegistro) { this.fechaRegistro = fechaRegistro; }
}