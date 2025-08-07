package com.ejerciciopractico.clinicaveterinaria.dto;

import com.ejerciciopractico.clinicaveterinaria.model.Duenio;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface DuenioMapper {

    public DuenioDTO duenioToDto(Duenio duenio);
    public Duenio dtoToDuenio(DuenioDTO duenioDTO);
    public List<DuenioDTO> dueniosToDto(List<Duenio> duenios);

}
