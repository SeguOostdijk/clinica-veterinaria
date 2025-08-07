package com.ejerciciopractico.clinicaveterinaria.service;

import com.ejerciciopractico.clinicaveterinaria.dto.DuenioDTO;
import com.ejerciciopractico.clinicaveterinaria.dto.DuenioMapper;
import com.ejerciciopractico.clinicaveterinaria.model.Duenio;
import com.ejerciciopractico.clinicaveterinaria.repository.IDuenioRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DuenioService implements IDuenioService{

    @Autowired
    private IDuenioRepository duenioRepo;

    @Autowired
    private DuenioMapper duenioMapper;

    @Override
    public DuenioDTO saveDuenio(DuenioDTO duenioDTO) {
        if (duenioDTO.getId()!=null)
            duenioDTO.setId(null);
        Duenio duenioGuardado = duenioRepo.save(duenioMapper.dtoToDuenio(duenioDTO));
        return duenioMapper.duenioToDto(duenioGuardado);
    }

    @Override
    public List<DuenioDTO> getDuenios() {
        return duenioMapper.dueniosToDto(duenioRepo.findAll());
    }

    @Override
    public DuenioDTO updateDuenio(DuenioDTO duenioDTO) {
        Duenio duenio=this.findDuenioById(duenioDTO.getId());
        duenioRepo.save(duenioMapper.dtoToDuenio(duenioDTO));
        return duenioDTO;
    }

    @Override
    public DuenioDTO deletaDuenio(Long id) {
        Duenio duenio=this.findDuenioById(id);
        duenioRepo.delete(duenio);
        return duenioMapper.duenioToDto(duenio);
    }

    @Override
    public Duenio findDuenioById(Long id) {
        return duenioRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("ERROR. Dueño no encontrado"));
    }
}
