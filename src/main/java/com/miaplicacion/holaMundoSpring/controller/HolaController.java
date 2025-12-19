package com.miaplicacion.holaMundoSpring.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HolaController {

    @GetMapping
    public String decirHola() {
        return "ESCUELA POLITECNICA NACIONAL - Hola Mundo con Springboot";
    }

}
