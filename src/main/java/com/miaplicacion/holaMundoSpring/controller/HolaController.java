package com.miaplicacion.holaMundoSpring.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api") //Prefijo a todos los endpoints de controlador
public class HolaController {

    @GetMapping ("/hola")
    public String decirHola() {
        return "ESCUELA POLITECNICA NACIONAL - Hola Mundo con Springboot";
    }

}
