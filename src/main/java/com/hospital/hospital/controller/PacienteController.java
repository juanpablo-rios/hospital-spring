package com.hospital.hospital.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hospital.hospital.model.Paciente;
import com.hospital.hospital.service.PacienteService;

@RestController
@RequestMapping("/api/v1/pacientes")
public class PacienteController {

    @Autowired
    private PacienteService pacienteService;

    @GetMapping
    public ResponseEntity<List<Paciente>> listar(){
        List<Paciente> paciente = pacienteService.buscarTodos();
        if(paciente.isEmpty()){
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(paciente);
    }

    @GetMapping("{id}")
    public ResponseEntity<Paciente> buscarPorId(@PathVariable Long id){
        try{
            Paciente paciente= pacienteService.buscarPorId(id);
            return ResponseEntity.ok(paciente);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();

        }
    }

    @PostMapping
    public ResponseEntity<Paciente> guardar(@RequestBody Paciente paciente){
        Paciente productoNuevo = pacienteService.guardar(paciente);
        return ResponseEntity.status(HttpStatus.CREATED).body(productoNuevo);
    }

    @PutMapping("{id}")
    public ResponseEntity<Paciente> actualizar(@PathVariable Long id, @RequestBody Paciente paciente){

        try{
            Paciente pac= pacienteService.buscarPorId(id);
            pac.setNombre(paciente.getNombre());
            pac.setApellido(paciente.getApellido());
            pac.setCorreo(paciente.getCorreo());
            pac.setFechaNacimiento(paciente.getFechaNacimiento());
            pac.setRun(paciente.getRun());
            
            pacienteService.guardar(pac);
            return ResponseEntity.ok(pac);
        } catch (Exception e){
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> borrar(@PathVariable Long id){
        try{
            pacienteService.borrar(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e){
            return ResponseEntity.notFound().build();
        }
        
    }
}
