package com.ejerciciopractico.clinicaveterinaria.controller;

import com.ejerciciopractico.clinicaveterinaria.dto.DuenioDTO;
import com.ejerciciopractico.clinicaveterinaria.service.DuenioService;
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

@RestController
@Tag(name = "Dueños", description = "Gestión de dueños de mascotas")
public class DuenioController {

    @Autowired
    private DuenioService duenioService;

    @Operation(summary = "Crear un nuevo dueño")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Dueño creado correctamente",content = @Content(mediaType = "application/json", schema = @Schema(implementation = DuenioDTO.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content)
    })
    @PostMapping("/dueños/crear")
    public ResponseEntity<?> setDuenio(@RequestBody DuenioDTO duenioDTO){
        try {
            return new ResponseEntity<>(duenioService.saveDuenio(duenioDTO), HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>("Error al crear dueño", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @Operation(summary = "Obtener todos los dueños")
    @ApiResponse(responseCode = "200", description = "Lista completa de dueños",content = @Content(mediaType = "application/json",array = @ArraySchema(schema = @Schema(implementation = DuenioDTO.class))))
    @GetMapping("/dueños")
    public ResponseEntity<List<DuenioDTO>> getDuenios() {
        return new ResponseEntity<>(duenioService.getDuenios(), HttpStatus.OK);
    }

    @PutMapping("/dueños/editar")
    @Operation(summary = "Editar un dueño")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Dueño actualizado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = DuenioDTO.class))),
            @ApiResponse(responseCode = "404", description = "Dueño no encontrado", content = @Content)
    })
    public ResponseEntity<?> updateDuenios(@RequestBody DuenioDTO duenioDTO){
        try {
            return new ResponseEntity<>(duenioService.updateDuenio(duenioDTO),HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(),HttpStatus.NOT_FOUND);
        }
    }

    @Operation(summary = "Eliminar un dueño por su ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Dueño eliminado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = DuenioDTO.class))),
            @ApiResponse(responseCode = "404", description = "Dueño no encontrado", content = @Content)
    })
    @DeleteMapping("/dueños/eliminar")
    public ResponseEntity<?> deleteDuenio(@RequestParam @Parameter(description = "ID del dueño") Long id){
        try {
            return new ResponseEntity<>(duenioService.deletaDuenio(id),HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(),HttpStatus.NOT_FOUND);
        }
    }
}
