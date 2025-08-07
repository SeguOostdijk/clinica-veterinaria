package com.ejerciciopractico.clinicaveterinaria.service;

import com.ejerciciopractico.clinicaveterinaria.dto.DuenioDTO;
import com.ejerciciopractico.clinicaveterinaria.model.Duenio;


import java.util.List;

public interface IDuenioService {

    public DuenioDTO saveDuenio(DuenioDTO duenioDTO);
    public List<DuenioDTO> getDuenios();
    public DuenioDTO updateDuenio(DuenioDTO duenioDTO);
    public DuenioDTO deletaDuenio(Long id);
    public Duenio findDuenioById(Long id);
}
