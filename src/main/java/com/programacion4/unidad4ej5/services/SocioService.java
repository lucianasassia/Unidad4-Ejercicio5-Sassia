package com.programacion4.unidad4ej5.services;

import com.programacion4.unidad4ej5.feature.socio.dtos.request.SocioCreateDTO;
import com.programacion4.unidad4ej5.feature.socio.dtos.request.SocioUpdateDTO;
import com.programacion4.unidad4ej5.feature.socio.dtos.response.SocioResponseDTO;
import com.programacion4.unidad4ej5.mappers.SocioMapper;
import com.programacion4.unidad4ej5.models.Socio;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SocioService {

    private final List<Socio> listaSocios = new ArrayList<>();
    private Long idContador = 1L;

    public SocioResponseDTO crearSocio(SocioCreateDTO dto) {
        Socio socio = SocioMapper.toEntity(dto);
        socio.setId(idContador++);
        listaSocios.add(socio);
        return SocioMapper.toDto(socio);
    }

    public SocioResponseDTO actualizarSocio(SocioUpdateDTO dto) {
        Socio socioEncontrado = listaSocios.stream()
                .filter(s -> s.getId().equals(dto.getId()))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Socio no encontrado con el ID: " + dto.getId()));

        SocioMapper.updateEntityFromDto(dto, socioEncontrado);
        return SocioMapper.toDto(socioEncontrado);
    }

    public Socio buscarPorId(Long id) {
        return listaSocios.stream()
                .filter(s -> s.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Socio no encontrado con el ID: " + id));
    }

    public List<Socio> obtenerTodos() {
        return listaSocios;
    }
}
