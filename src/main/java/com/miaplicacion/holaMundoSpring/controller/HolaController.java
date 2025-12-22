package com.miaplicacion.holaMundoSpring.controller;

import com.miaplicacion.holaMundoSpring.model.Cliente;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api") // Prefijo para todos los endpoints del controlador
public class HolaController {

//     @GetMapping("/hola")
//     public String decirHola() {
//         return "ESCUELA POLITECNICA NACIONAL - Hola Mundo con Spring Boot";
//     }
//
//     @GetMapping("/hola/{nombre}/{edad}/{carrera}") // Path que recibe parámetros
//     public String decirHola(@PathVariable String nombre,
//                             @PathVariable int edad,
//                             @PathVariable String carrera) {
//         return "ESCUELA POLITECNICA NACIONAL: Estudiante: " + nombre +
//                ", Edad: " + edad + " años, Carrera: " + carrera;
//     }

    // http://localhost:8080/api/hola/Cristopher%20Balseca/24/Desarrollo%20de%20Software

//    @GetMapping("/holaRequestParam")
//    public String decirHolaRequestParam(
//            @RequestParam String nombre,
//            @RequestParam int edad,
//            @RequestParam String carrera) {
//
//        return "ESCUELA POLITECNICA NACIONAL: Estudiante: " + nombre +
//                ", Edad: " + edad + " años, Carrera: " + carrera;
//    }

    // http://localhost:8080/api/holaRequestParam?nombre=Cristopher%20Balseca&edad=24&carrera=Desarrollo%20de%20Software

//    @GetMapping("/notas/{nota1}/{nota2}")
//    public String calcularPromedio(@PathVariable double nota1, @PathVariable double nota2){
//        double suma = (nota1 + nota2);
//        return "La suma de las notas " + nota1 + " y " + nota2 + " es: " + suma;
//    }
    // http://localhost:8080/api/hola/14.5/15.0

//    @GetMapping("/IMCRequestParam")
//    public String calculoIMC(
//            @RequestParam double peso,
//            @RequestParam double altura) {
//
//        double imc = peso / (altura * altura);
//
//        if (imc < 18.5) {
//            return "Peso insuficiente";
//        } else if (imc >= 18.6 && imc < 24.9) {
//            return "Peso normal";
//        } else if (imc >= 25.0 && imc < 29.9) {
//            return "Sobrepeso";
//        } else if (imc >= 30.0) {
//            return "Obesidad";
//        } else {
//            return "Valor de IMC no válido";
//        }
//    }
    // http://localhost:8080/api/IMCRequestParam?peso=70&altura=1.75

    //Lista global de clientes (simula una base de datos)
    private List<Cliente> listaClientes = new ArrayList<>();
    public HolaController() {
        //Lista inicial de clientes
        listaClientes.add(new Cliente(1L, "Zlatan", "Ibrahimovic"));
        listaClientes.add(new Cliente(2L, "Ronaldinho", "Gaucho"));
        listaClientes.add(new Cliente(3L, "Lionel", "Messi"));
        listaClientes.add(new Cliente(4L, "Lionel", "Scaloni"));
        listaClientes.add(new Cliente(5L, "Cristiano", "Ronaldo"));
    }
    @PostMapping("/cliente")
    public void crearCliente(@RequestBody Cliente cli){
        listaClientes.add(cli);  //Simular que se guarda en la base de datos
        System.out.println("Cliente creado");
        System.out.println("ID: " + cli.getId());
        System.out.println("Nombre: " + cli.getNombre());
        System.out.println("Apellido: " + cli.getApellido());
        //@RequestBody se usa para recibir un objeto JSON en el cuerpo de la petición
    }
}
