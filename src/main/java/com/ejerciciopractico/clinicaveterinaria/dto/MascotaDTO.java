package com.ejerciciopractico.clinicaveterinaria.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Representa a las mascotas")
public class MascotaDTO {
    @Schema(description = "ID de la mascota",example = "1")
    private Long id;
    @Schema(description = "nombre",example = "Rocco")
    private String nombre;
    @Schema(description = "especie",example = "Perro")
    private String especie;
    @Schema(description = "raza",example = "Sharpei")
    private String raza;
    @Schema(description = "color",example = "Beige")
    private String color;
    @Schema(description = "ID del dueño de la mascota",example = "1")
    private Long id_duenio;

    public MascotaDTO() {
    }

    public MascotaDTO(Long id, String nombre, String especie, String raza, String color, Long id_duenio) {
        this.id = id;
        this.nombre = nombre;
        this.especie = especie;
        this.raza = raza;
        this.color = color;
        this.id_duenio = id_duenio;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public String getRaza() {
        return raza;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public Long getId_duenio() {
        return id_duenio;
    }

    public void setId_duenio(Long id_duenio) {
        this.id_duenio = id_duenio;
    }
}
