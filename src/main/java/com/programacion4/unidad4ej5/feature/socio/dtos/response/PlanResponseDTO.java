package com.programacion4.unidad4ej5.feature.socio.dtos.response;

import java.util.List;

public class PlanResponseDTO {
    private Long id;
    private Long socioId;
    private String objetivo;
    private Integer frecuenciaSemanal;
    private Double peso;
    private Double altura;
    private List<String> ejercicios;

    public PlanResponseDTO() {
    }

    public PlanResponseDTO(Long id, Long socioId, String objetivo, Integer frecuenciaSemanal, Double peso,
            Double altura,
            List<String> ejercicios) {
        this.id = id;
        this.socioId = socioId;
        this.objetivo = objetivo;
        this.frecuenciaSemanal = frecuenciaSemanal;
        this.peso = peso;
        this.altura = altura;
        this.ejercicios = ejercicios;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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
