package com.miaplicacion.holaMundoSpring.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api") //Prefijo a todos los endpoints de controlador
public class HolaController {

//    @GetMapping ("/hola")
//    public String decirHola() {
//        return "ESCUELA POLITECNICA NACIONAL - Hola Mundo con Springboot";
//    }

    @GetMapping ("/hola/{nombre}/{edad}/{carrera}")  //path que recibe parametros
    public String decirHola(@PathVariable String nombre,
                            @PathVariable int edad,
                            @PathVariable String carrera) {
        return "ESCUELA POLITECNICA NACIONAL: Estudiante: " + nombre + ", Edad: " + edad + " años, Carrera: " + carrera;
    }
    //http://localhost:8080/api/hola/Cristopher%20Balseca/24/Desarrollo%20de%20Software    %20 = espacio, automatico en el navegador
}
