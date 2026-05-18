package com.programacion4.unidad4ej5.feature.socio.dtos.request;

import org.hibernate.validator.constraints.URL;
import com.programacion4.unidad4ej5.groups.CreateGroup;
import com.programacion4.unidad4ej5.groups.UpdateGroup;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Null;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class SocioUpdateDTO {

    @NotNull(groups = UpdateGroup.class, message = "ID del Socio: Obligatorio solo en la actualización")
    @Null(groups = CreateGroup.class, message = "ID del Socio: Debe ser nulo en la creación")
    private Long id;

    @URL(groups = { UpdateGroup.class,
            CreateGroup.class }, message = "URL de Foto: Debe ser una URL válida si se proporciona")
    private String urlFoto;

    @Size(min = 3, max = 15, groups = { UpdateGroup.class,
            CreateGroup.class }, message = "Alias: Debe tener entre 3 y 15 caracteres")
    @Pattern(regexp = "^\\S+$", groups = { UpdateGroup.class,
            CreateGroup.class }, message = "El alias no debe contener espacios")
    private String alias;

    public SocioUpdateDTO() {
    }

    public SocioUpdateDTO(Long id, String urlFoto, String alias) {
        this.id = id;
        this.urlFoto = urlFoto;
        this.alias = alias;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUrlFoto() {
        return urlFoto;
    }

    public void setUrlFoto(String urlFoto) {
        this.urlFoto = urlFoto;
    }

    public String getAlias() {
        return alias;
    }

    public void setAlias(String alias) {
        this.alias = alias;
    }

}
