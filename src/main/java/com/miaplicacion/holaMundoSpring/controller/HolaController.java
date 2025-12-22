package com.miaplicacion.holaMundoSpring.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api") // Prefijo para todos los endpoints del controlador
public class HolaController {

    // @GetMapping("/hola")
    // public String decirHola() {
    //     return "ESCUELA POLITECNICA NACIONAL - Hola Mundo con Spring Boot";
    // }

    // @GetMapping("/hola/{nombre}/{edad}/{carrera}") // Path que recibe parámetros
    // public String decirHola(@PathVariable String nombre,
    //                         @PathVariable int edad,
    //                         @PathVariable String carrera) {
    //     return "ESCUELA POLITECNICA NACIONAL: Estudiante: " + nombre +
    //            ", Edad: " + edad + " años, Carrera: " + carrera;
    // }

    // http://localhost:8080/api/hola/Cristopher%20Balseca/24/Desarrollo%20de%20Software

    @GetMapping("/holaRequestParam")
    public String decirHolaRequestParam(
            @RequestParam String nombre,
            @RequestParam int edad,
            @RequestParam String carrera) {

        return "ESCUELA POLITECNICA NACIONAL: Estudiante: " + nombre +
                ", Edad: " + edad + " años, Carrera: " + carrera;
    }

    // http://localhost:8080/api/holaRequestParam?nombre=Cristopher%20Balseca&edad=24&carrera=Desarrollo%20de%20Software
}
