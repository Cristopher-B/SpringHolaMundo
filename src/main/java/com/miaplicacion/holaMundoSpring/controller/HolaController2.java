package com.miaplicacion.holaMundoSpring.controller;
import com.miaplicacion.holaMundoSpring.model.Cliente;
import com.miaplicacion.holaMundoSpring.model.Paciente;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class HolaController2 {
    private List<Paciente> listaPacientes = new ArrayList<>();
    public HolaController2 () {
        listaPacientes.add(new Paciente(1L, "0102030405", "Juan", "Perez", "1990-01-01"));
        listaPacientes.add(new Paciente(2L, "0203040506", "Maria", "Gomez", "1985-05-15"));
    }
    @PostMapping("/paciente")
    public void crearPaciente(@RequestBody Paciente paciente){
        listaPacientes.add(paciente);
        System.out.println("Paciente creado");
        System.out.println("ID: " + paciente.getId());
        System.out.println("DNI: " + paciente.getDni());
        System.out.println("Nombre: " + paciente.getNombre());
        System.out.println("Apellido: " + paciente.getApellido());
        System.out.println("Fecha de Nacimiento: " + paciente.getFechaNacimiento());
    }

    @GetMapping("/paciente/traer") //Consultar todos los pacientes
    @ResponseBody
    public List<Paciente> traerClientes(){
        return listaPacientes;
    }
}
