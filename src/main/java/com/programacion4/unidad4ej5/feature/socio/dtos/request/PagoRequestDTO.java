package com.programacion4.unidad4ej5.feature.socio.dtos.request;

import java.time.LocalDate;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public class PagoRequestDTO {

    @NotNull(message = "El monto es obligatorio")
    @DecimalMin(value = "1000.00", message = "El monto no puede ser menor a 1000.00")
    @Digits(integer = 10, fraction = 2, message = "El monto debe tener como máximo 2 decimales")
    private Double monto;

    @NotBlank(message = "El código es obligatorio")
    @Pattern(regexp = "^PAY-[A-Z0-9]{4}-[A-Z0-9]{4}$", message = "Debe seguir el patrón PAY-XXXX-XXXX")
    private String codigoTransaccion;

    @NotNull(message = "La fecha es obligatoria")
    @Future(message = "La fecha debe ser en el futuro")
    private LocalDate fechaVencimiento;

    @NotBlank(message = "El tipo de pago es obligatorio")
    @Pattern(regexp = "EFECTIVO|DEBITO|CREDITO|TRANSFERENCIA", message = "Solo se aceptan: EFECTIVO, DEBITO, CREDITO o TRANSFERENCIA")
    private String tipoPago;

    @NotNull(message = "El ID del socio es obligatorio")
    private Long socioId;

    public PagoRequestDTO() {
    }

    public PagoRequestDTO(Long socioId, Double monto, String codigoTransaccion, LocalDate fechaVencimiento,
            String tipoPago) {
        this.socioId = socioId;
        this.monto = monto;
        this.codigoTransaccion = codigoTransaccion;
        this.fechaVencimiento = fechaVencimiento;
        this.tipoPago = tipoPago;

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

    public LocalDate getFechaVencimiento() {
        return fechaVencimiento;
    }

    public void setFechaVencimiento(LocalDate fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    public String getTipoPago() {
        return tipoPago;
    }

    public void setTipoPago(String tipoPago) {
        this.tipoPago = tipoPago;
    }

}