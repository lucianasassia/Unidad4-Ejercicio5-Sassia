package com.programacion4.unidad4ej5.feature.socio.dtos.request;

import java.util.List;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class PlanCreateDTO {

    @NotNull(message = "El ID del socio es obligatorio")
    private Long socioId;

    @Size(min = 10, max = 200, message = "El objetivo debe tener entre 10 y 200 caracteres")
    private String objetivo;

    @Min(value = 1, message = "La frecuencia mínima es 1")
    @Max(value = 7, message = "La frecuencia máxima es 7")
    private Integer frecuenciaSemanal;

    @DecimalMin(value = "30.0", message = "El peso inicial mínimo es 30.0")
    @DecimalMax(value = "250.0", message = "El peso inicial máximo es 250.0")
    private Double peso;

    @DecimalMin(value = "1.0", message = "La altura mínima es 1m")
    @DecimalMax(value = "2.5", message = "La altura máxima es 2,5m")
    private Double altura;

    @NotEmpty(message = "La lista no puede estar vacía")
    @Size(min = 3, message = "La lista debe contener al menos 3 ejercicios definidos")
    private List<String> ejercicios;

    public PlanCreateDTO() {
    }

    public PlanCreateDTO(Long socioId, String objetivo, Integer frecuenciaSemanal, Double peso, Double altura,
            List<String> ejercicios) {
        this.socioId = socioId;
        this.objetivo = objetivo;
        this.frecuenciaSemanal = frecuenciaSemanal;
        this.peso = peso;
        this.altura = altura;
        this.ejercicios = ejercicios;
    }

    public String getObjetivo() {
        return objetivo;
    }

    public void setObjetivo(String objetivo) {
        this.objetivo = objetivo;
    }

    public Integer getFrecuenciaSemanal() {
        return frecuenciaSemanal;
    }

    public void setFrecuenciaSemanal(Integer frecuenciaSemanal) {
        this.frecuenciaSemanal = frecuenciaSemanal;
    }

    public Double getPeso() {
        return peso;
    }

    public void setPeso(Double peso) {
        this.peso = peso;
    }

    public Double getAltura() {
        return altura;
    }

    public void setAltura(Double altura) {
        this.altura = altura;
    }

    public List<String> getEjercicios() {
        return ejercicios;
    }

    public void setEjercicios(List<String> ejercicios) {
        this.ejercicios = ejercicios;
    }

    public Long getSocioId() {
        return socioId;
    }

    public void setSocioId(Long socioId) {
        this.socioId = socioId;
    }

}