package com.programacion4.unidad4ej5.feature.socio.dtos.request;

import java.time.LocalDate;

import org.hibernate.validator.constraints.URL;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import com.programacion4.unidad4ej5.groups.CreateGroup;
import com.programacion4.unidad4ej5.validators.MayorDeEdad;

public class SocioCreateDTO {

    @NotBlank(groups = CreateGroup.class, message = "El nombre no puede estar vacío")
    private String nombre;

    @NotBlank(groups = CreateGroup.class, message = "El apellido no puede estar vacío")
    private String apellido;

    @Pattern(regexp = "\\d{8}", groups = CreateGroup.class, message = "El DNI debe tener exactamente 8 dígitos")
    private String dni;

    @Email(groups = CreateGroup.class, message = "Debe ser un formato de correo válido")
    private String email;

    @NotNull(groups = CreateGroup.class, message = "La fecha de nacimiento es obligatoria")
    @Past(groups = CreateGroup.class, message = "La fecha de nacimiento debe ser una fecha pasada")
    @MayorDeEdad(groups = CreateGroup.class)
    private LocalDate fechaNacimiento;

    @NotBlank(groups = CreateGroup.class, message = "El teléfono no puede estar vacío")
    @Pattern(regexp = "^\\+\\d{1,3}\\d{1,14}$", groups = CreateGroup.class, message = "El teléfono debe seguir el formato internacional (ej: +549...)")
    private String telefono;

    @URL(groups = CreateGroup.class, message = "URL de Foto: Debe ser una URL válida")
    private String urlFoto;

    @Size(min = 3, max = 15, groups = CreateGroup.class, message = "Alias: Debe tener entre 3 y 15 caracteres")
    @Pattern(regexp = "^\\S+$", groups = CreateGroup.class, message = "El alias no debe contener espacios")
    private String alias;

    public SocioCreateDTO() {
    }

    public SocioCreateDTO(String nombre, String apellido, String dni, String email, LocalDate fechaNacimiento,
            String telefono, String urlFoto, String alias) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.dni = dni;
        this.email = email;
        this.fechaNacimiento = fechaNacimiento;
        this.telefono = telefono;
        this.urlFoto = urlFoto;
        this.alias = alias;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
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
