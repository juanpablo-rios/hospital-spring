package com.hospital.hospital.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hospital.hospital.model.Paciente;
import com.hospital.hospital.repository.PacienteRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class PacienteService {

    @Autowired
    private PacienteRepository pacienteRepository;

    public List<Paciente> buscarTodos(){
        return pacienteRepository.findAll();
    }

    public Paciente buscarPorId(Long id){
        return pacienteRepository.findById(id).get();
    }

    public Paciente guardar(Paciente paciente){
        return pacienteRepository.save(paciente);
    }

    public void borrar(Long id){
        pacienteRepository.deleteById(id);
    }
}
