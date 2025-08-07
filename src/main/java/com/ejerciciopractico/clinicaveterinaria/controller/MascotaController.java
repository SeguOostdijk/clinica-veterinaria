package com.ejerciciopractico.clinicaveterinaria.controller;

import com.ejerciciopractico.clinicaveterinaria.dto.MascotaConDuenioDTO;
import com.ejerciciopractico.clinicaveterinaria.dto.MascotaDTO;
import com.ejerciciopractico.clinicaveterinaria.service.MascotaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Mascotas",description = "Gestión de mascotas")
@RestController
public class MascotaController {

    @Autowired
    private MascotaService mascotaService;

    @Operation(summary = "Crear una nueva mascota")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Mascota creada correctamente",content = @Content(mediaType = "application/json", schema = @Schema(implementation = MascotaDTO.class))),
            @ApiResponse(responseCode = "404", description = "Dueño de mascota no encontrado", content = @Content)
    })
    @PostMapping("/mascotas/crear")
    public ResponseEntity<?> saveMascota(@RequestBody MascotaDTO mascotaDTO) {
        try {
            return new ResponseEntity<>(mascotaService.saveMascota(mascotaDTO), HttpStatus.CREATED);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }
    @Operation(summary = "Obtener todas las mascotas")
    @ApiResponse(responseCode = "200", description = "Lista completa de mascotas",content = @Content(mediaType = "application/json",array = @ArraySchema(schema = @Schema(implementation = MascotaDTO.class))))
    @GetMapping("/mascotas")
    public ResponseEntity<List<MascotaDTO>> getMascotas() {
        return new ResponseEntity<>(mascotaService.getMascotas(), HttpStatus.OK);
    }
    @Operation(summary = "Obtener información de las mascotas y sus dueños")
    @ApiResponse(responseCode = "200", description = "Lista completa de mascotas con sus dueños",content = @Content(mediaType = "application/json",array = @ArraySchema(schema = @Schema(implementation = MascotaConDuenioDTO.class))))
    @GetMapping("/mascotas_con_dueño")
    public ResponseEntity<List<MascotaConDuenioDTO>> getMascotasConDuenio(){
        return new ResponseEntity<>(mascotaService.getMascotasConDuenio(),HttpStatus.OK);
    }
    @Operation(summary = "Filtrar mascotas por especie y raza")
    @ApiResponse(responseCode = "200", description = "Lista completa de mascotas de una especie y raza específica",content = @Content(mediaType = "application/json",array = @ArraySchema(schema = @Schema(implementation = MascotaDTO.class))))
    @GetMapping("/mascotas/filtrar/{especie}/{raza}")
    public ResponseEntity<List<MascotaDTO>> getMascotas(@PathVariable String especie,
                                                        @PathVariable String raza){
        return new ResponseEntity<>(mascotaService.getMascotas(especie,raza),HttpStatus.OK);
    }
    @Operation(summary = "Editar una mascota")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Mascota actualizada", content = @Content(mediaType = "application/json", schema = @Schema(implementation = MascotaDTO.class))),
            @ApiResponse(responseCode = "404", description = "Mascota o dueño no encontrado", content = @Content)
    })
    @PutMapping("/mascotas/editar")
    public ResponseEntity<?> updateMascotas(@RequestBody MascotaDTO mascotaDTO){
        try {
            return new ResponseEntity<>(mascotaService.updateMascota(mascotaDTO),HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(),HttpStatus.NOT_FOUND);
        }
    }

    @Operation(summary = "Eliminar una mascota por su ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Mascota eliminada", content = @Content(mediaType = "application/json", schema = @Schema(implementation = MascotaDTO.class))),
            @ApiResponse(responseCode = "404", description = "Mascota no encontrada", content = @Content)
    })
    @DeleteMapping("/mascotas/eliminar")
    public ResponseEntity<?> deleteMascota(@RequestParam @Parameter(description = "ID de la mascota") Long id){
        try {
            return new ResponseEntity<>(mascotaService.deleteMascota(id),HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(),HttpStatus.NOT_FOUND);
        }
    }

}
