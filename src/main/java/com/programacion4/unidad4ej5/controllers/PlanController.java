package com.programacion4.unidad4ej5.controllers;

import com.programacion4.unidad4ej5.feature.socio.dtos.request.PlanCreateDTO;
import com.programacion4.unidad4ej5.feature.socio.dtos.response.PlanResponseDTO;
import com.programacion4.unidad4ej5.services.PlanService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/planes")
public class PlanController {

    private final PlanService planService;

    public PlanController(PlanService planService) {
        this.planService = planService;
    }

    @PostMapping
    public ResponseEntity<PlanResponseDTO> crearPlan(@Valid @RequestBody PlanCreateDTO dto) {
        PlanResponseDTO response = planService.crearPlan(dto);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
}