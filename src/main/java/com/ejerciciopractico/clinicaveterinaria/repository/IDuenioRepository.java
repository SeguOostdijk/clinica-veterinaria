package com.ejerciciopractico.clinicaveterinaria.repository;

import com.ejerciciopractico.clinicaveterinaria.model.Duenio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IDuenioRepository extends JpaRepository<Duenio,Long> {
}
