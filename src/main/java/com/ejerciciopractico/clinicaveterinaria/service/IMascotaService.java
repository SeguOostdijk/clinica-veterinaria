package com.ejerciciopractico.clinicaveterinaria.service;

import com.ejerciciopractico.clinicaveterinaria.dto.MascotaConDuenioDTO;
import com.ejerciciopractico.clinicaveterinaria.dto.MascotaDTO;
import com.ejerciciopractico.clinicaveterinaria.model.Mascota;

import java.util.List;

public interface IMascotaService {

    public MascotaDTO saveMascota(MascotaDTO mascotaDTO);
    public List<MascotaDTO> getMascotas();
    public MascotaDTO updateMascota(MascotaDTO mascotaDTO);
    public MascotaDTO deleteMascota(Long id);
    public Mascota findMascotaById(Long id);
    public List<MascotaDTO> getMascotas(String especie,String raza);
    public List<MascotaConDuenioDTO> getMascotasConDuenio();
}
