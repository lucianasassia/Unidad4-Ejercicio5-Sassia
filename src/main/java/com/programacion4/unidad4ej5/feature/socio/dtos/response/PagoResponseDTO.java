package com.programacion4.unidad4ej5.feature.socio.dtos.response;

import java.time.LocalDate;

public class PagoResponseDTO {
    private Long id;
    private Long socioId;
    private Double monto;
    private String codigoTransaccion;
    private LocalDate fechaDePago;

    public PagoResponseDTO() {
    }

    public PagoResponseDTO(Long id, Long socioId, Double monto, String codigoTransaccion, LocalDate fechaDePago) {
        this.id = id;
        this.socioId = socioId;
        this.monto = monto;
        this.codigoTransaccion = codigoTransaccion;
        this.fechaDePago = fechaDePago;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getSocioId() {
        return socioId;
    }

    public void setSocioId(Long socioId) {
        this.socioId = socioId;
    }

    public Double getMonto() {
        return monto;
    }

    public void setMonto(Double monto) {
        this.monto = monto;
    }

    public String getCodigoTransaccion() {
        return codigoTransaccion;
    }

    public void setCodigoTransaccion(String codigoTransaccion) {
        this.codigoTransaccion = codigoTransaccion;
    }

    public LocalDate getFechaDePago() {
        return fechaDePago;
    }

    public void setFechaDePago(LocalDate fechaDePago) {
        this.fechaDePago = fechaDePago;
    }

}