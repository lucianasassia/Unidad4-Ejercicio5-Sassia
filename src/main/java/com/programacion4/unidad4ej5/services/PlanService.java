package com.programacion4.unidad4ej5.services;

import com.programacion4.unidad4ej5.feature.socio.dtos.request.PlanCreateDTO;
import com.programacion4.unidad4ej5.feature.socio.dtos.response.PlanResponseDTO;
import com.programacion4.unidad4ej5.mappers.PlanMapper;
import com.programacion4.unidad4ej5.models.Plan;
import com.programacion4.unidad4ej5.models.Socio;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class PlanService {

    private final SocioService socioService;
    private final List<Plan> listaPlanes = new ArrayList<>();
    private Long idContador = 1L;

    public PlanService(SocioService socioService) {
        this.socioService = socioService;
    }

    public PlanResponseDTO crearPlan(PlanCreateDTO dto) {
        Socio socioExistente = socioService.buscarPorId(dto.getSocioId());

        Plan plan = PlanMapper.toEntity(dto);
        plan.setId(idContador++);
        plan.setSocio(socioExistente);

        listaPlanes.add(plan);

        return PlanMapper.toDto(plan);
    }

    public List<Plan> obtenerTodos() {
        return listaPlanes;
    }
}