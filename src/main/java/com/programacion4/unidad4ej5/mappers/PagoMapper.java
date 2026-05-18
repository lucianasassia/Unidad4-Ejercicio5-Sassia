package com.programacion4.unidad4ej5.mappers;

import com.programacion4.unidad4ej5.feature.socio.dtos.request.PagoRequestDTO;
import com.programacion4.unidad4ej5.feature.socio.dtos.response.PagoResponseDTO;
import com.programacion4.unidad4ej5.models.Pago;

import java.time.LocalDate;

public class PagoMapper {

    public static PagoResponseDTO toDto(Pago pago) {
        if (pago == null) {
            return null;
        }
        return new PagoResponseDTO(
                pago.getId(),
                pago.getSocio() != null ? pago.getSocio().getId() : null,
                pago.getMonto(),
                pago.getCodigo(),
                pago.getFechaDePago());
    }

    public static Pago toEntity(PagoRequestDTO dto) {
        if (dto == null) {
            return null;
        }
        Pago pago = new Pago();
        pago.setMonto(dto.getMonto());
        pago.setCodigo(dto.getCodigoTransaccion());
        pago.setFechaVencimiento(dto.getFechaVencimiento());
        pago.setTipoPago(dto.getTipoPago());
        pago.setFechaDePago(LocalDate.now());
        return pago;
    }
}