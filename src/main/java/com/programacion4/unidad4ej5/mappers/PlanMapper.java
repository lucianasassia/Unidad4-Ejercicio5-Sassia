package com.programacion4.unidad4ej5.mappers;

import com.programacion4.unidad4ej5.feature.socio.dtos.request.PlanCreateDTO;
import com.programacion4.unidad4ej5.feature.socio.dtos.response.PlanResponseDTO;
import com.programacion4.unidad4ej5.models.Plan;

public class PlanMapper {

    public static PlanResponseDTO toDto(Plan plan) {
        if (plan == null) {
            return null;
        }
        return new PlanResponseDTO(
                plan.getId(),
                plan.getSocio() != null ? plan.getSocio().getId() : null,
                plan.getObjetivo(),
                plan.getFrecuenciaSemanal(),
                plan.getPeso(),
                plan.getAltura(),
                plan.getEjercicios());
    }

    public static Plan toEntity(PlanCreateDTO dto) {
        if (dto == null) {
            return null;
        }
        Plan plan = new Plan();
        plan.setObjetivo(dto.getObjetivo());
        plan.setFrecuenciaSemanal(dto.getFrecuenciaSemanal());
        plan.setPeso(dto.getPeso());
        plan.setAltura(dto.getAltura());
        plan.setEjercicios(dto.getEjercicios());
        return plan;
    }
}
