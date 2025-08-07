package com.ejerciciopractico.clinicaveterinaria.dto;

import com.ejerciciopractico.clinicaveterinaria.model.Mascota;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface MascotaMapper {

    @Mapping(source = "duenio.id",target = "id_duenio")
    public MascotaDTO mascotaToDto(Mascota mascota);
    @Mapping(source = "id_duenio",target = "duenio.id")
    public Mascota dtoToMascota(MascotaDTO mascotaDTO);
    public List<MascotaDTO> mascotasToDto(List<Mascota> mascotas);
    @Mapping(source = "nombre",target = "nombre_mascota")
    @Mapping(source = "duenio.nombre",target = "nombre_duenio")
    @Mapping(source = "duenio.apellido",target = "apellido_duenio")
    public MascotaConDuenioDTO mascotaToMcdDto(Mascota mascota);
    public List<MascotaConDuenioDTO> mascotasToMcdDto(List<Mascota> mascotas);

}
