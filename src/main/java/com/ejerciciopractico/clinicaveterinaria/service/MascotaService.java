package com.ejerciciopractico.clinicaveterinaria.service;

import com.ejerciciopractico.clinicaveterinaria.dto.MascotaConDuenioDTO;
import com.ejerciciopractico.clinicaveterinaria.dto.MascotaDTO;
import com.ejerciciopractico.clinicaveterinaria.dto.MascotaMapper;
import com.ejerciciopractico.clinicaveterinaria.model.Duenio;
import com.ejerciciopractico.clinicaveterinaria.model.Mascota;
import com.ejerciciopractico.clinicaveterinaria.repository.IMascotaRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class MascotaService implements IMascotaService {

    @Autowired
    private IMascotaRepository mascotaRepo;

    @Autowired
    private IDuenioService duenioService;

    @Autowired
    private MascotaMapper mascotaMapper;

    @Override
    public MascotaDTO saveMascota(MascotaDTO mascotaDTO){
        mascotaDTO.setId(null);
        Duenio duenio=duenioService.findDuenioById(mascotaDTO.getId_duenio());
        Mascota mascota=mascotaMapper.dtoToMascota(mascotaDTO);
        mascota.setDuenio(duenio);
        Mascota mascotaGuardada=mascotaRepo.save(mascota);
        return mascotaMapper.mascotaToDto(mascotaGuardada);
    }

    @Override
    public List<MascotaDTO> getMascotas() {
        return mascotaMapper.mascotasToDto(mascotaRepo.findAll());
    }

    @Override
    public MascotaDTO updateMascota(MascotaDTO mascotaDTO) {
        Mascota mascota=findMascotaById(mascotaDTO.getId());
        mascotaRepo.save(mascotaMapper.dtoToMascota(mascotaDTO));
        return mascotaDTO;
    }

    @Override
    public MascotaDTO deleteMascota(Long id) {
        Mascota mascota=findMascotaById(id);
        mascotaRepo.delete(mascota);
        return mascotaMapper.mascotaToDto(mascota);
    }

    @Override
    public Mascota findMascotaById(Long id) {
        return mascotaRepo.findById(id).orElseThrow(()->new RuntimeException("ERROR.Mascota no encontrada"));
    }

    @Override
    public List<MascotaDTO> getMascotas(String especie, String raza) {
        List<Mascota> listaMascotas=new ArrayList<>();
        for (Mascota m:mascotaRepo.findAll()){
            if (m.getEspecie().equals(especie) && m.getRaza().equals(raza))
                listaMascotas.add(m);
        }
        return mascotaMapper.mascotasToDto(listaMascotas);
    }

    @Override
    public List<MascotaConDuenioDTO> getMascotasConDuenio() {
        return mascotaMapper.mascotasToMcdDto(mascotaRepo.findAll());
    }

}
