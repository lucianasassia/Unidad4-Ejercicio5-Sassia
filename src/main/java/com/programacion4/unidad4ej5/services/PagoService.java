package com.programacion4.unidad4ej5.services;

import com.programacion4.unidad4ej5.feature.socio.dtos.request.PagoRequestDTO;
import com.programacion4.unidad4ej5.feature.socio.dtos.response.PagoResponseDTO;
import com.programacion4.unidad4ej5.mappers.PagoMapper;
import com.programacion4.unidad4ej5.models.Pago;
import com.programacion4.unidad4ej5.models.Socio;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class PagoService {

    private final SocioService socioService;
    private final List<Pago> listaPagos = new ArrayList<>();
    private Long idContador = 1L;

    public PagoService(SocioService socioService) {
        this.socioService = socioService;
    }

    public PagoResponseDTO registrarPago(PagoRequestDTO dto) {
        Socio socioExistente = socioService.buscarPorId(dto.getSocioId());

        Pago pago = PagoMapper.toEntity(dto);
        pago.setId(idContador++);
        pago.setSocio(socioExistente);

        listaPagos.add(pago);

        return PagoMapper.toDto(pago);
    }

    public List<Pago> obtenerTodos() {
        return listaPagos;
    }
}
