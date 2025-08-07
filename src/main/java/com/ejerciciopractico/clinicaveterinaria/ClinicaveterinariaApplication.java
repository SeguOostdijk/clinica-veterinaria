package com.ejerciciopractico.clinicaveterinaria;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@OpenAPIDefinition(
		info = @Info(
				title = "Clinica Veterinaria API",
				version = "1.0",
				description = "Documentación de la API para la gestión de una clinica veterinaria."
		)
)
@SpringBootApplication
public class ClinicaveterinariaApplication {

	public static void main(String[] args) {
		SpringApplication.run(ClinicaveterinariaApplication.class, args);
	}

}
