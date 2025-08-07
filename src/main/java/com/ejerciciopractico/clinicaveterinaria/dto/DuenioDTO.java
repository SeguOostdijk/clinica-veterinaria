package com.ejerciciopractico.clinicaveterinaria.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Representa a los dueños de las mascotas")
public class DuenioDTO {
    @Schema(description = "ID del dueño",example = "1")
    private Long id;
    @Schema(description = "dni",example = "12345678")
    private String dni;
    @Schema(description = "nombre",example = "Juan")
    private String nombre;
    @Schema(description = "apellido",example = "Perez")
    private String apellido;
    @Schema(description = "celular",example = "2983567896")
    private String celular;

    public DuenioDTO() {
    }

    public DuenioDTO(Long id, String dni, String nombre, String apellido, String celular) {
        this.id = id;
        this.dni = dni;
        this.nombre = nombre;
        this.apellido = apellido;
        this.celular = celular;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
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

    public String getCelular() {
        return celular;
    }

    public void setCelular(String celular) {
        this.celular = celular;
    }
}
