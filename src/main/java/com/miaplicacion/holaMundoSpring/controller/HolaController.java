package com.miaplicacion.holaMundoSpring.controller;

import com.miaplicacion.holaMundoSpring.model.Cliente;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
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
    //En curl (PowerShell): curl.exe --% -X POST http://localhost:8080/api/cliente -H "Content-Type: application/json"

    @GetMapping("/cliente/traer") //Consultar todos los clientes
    @ResponseBody
    public List<Cliente> traerClientes(){
        return listaClientes; //Simular que se trae de la base de datos
    }

    //Simular un 201
    @GetMapping("/pruebaResponseEntity")
    ResponseEntity<String> traerRespuesta() {
        return new ResponseEntity<>("Esta es una prueba de respuesta exitosa", HttpStatus.CREATED);
    }

    @GetMapping("cliente/traerResponseEntity") //Consultar todos los clientes con ResponseEntity
    public ResponseEntity<List<Cliente>> traerClientesResponseEntity(){
        return ResponseEntity
                .status(HttpStatus.OK)                                                          //Codigo de estado correcto 200
                .header("Content-Type", "application/json")             //Formato del body
                .header("Cache-Control", "no-cache")                    //No guardar en cache, evita respuestas obsoletas
                .header("X-App-Version", "1.0")                         //Version de la API
                .header("x-Response-Time", LocalDateTime.now().toString())
                .body(listaClientes);                                                           // Cuerpo con los clientes
    }

    // Consultar clientes por nombre con RequestParam
    @GetMapping("/cliente/consultarCliente")
    public ResponseEntity<List<Cliente>> traerClientes(@RequestParam String nombre) {
        // Lista auxiliar para guardar solo los que coincidan con el nombre consultado
        List<Cliente> resultado = new ArrayList<>();
        for (Cliente c : listaClientes) {
            if (c.getNombre().equalsIgnoreCase(nombre)) {
                resultado.add(c);
            }
        }

        // Si no hay resultados, retornar 404
        if (resultado.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        // Si hay resultados, retornar 200 OK con la lista
        return ResponseEntity.status(HttpStatus.OK).body(resultado);
    }
    //http://localhost:8080/api/cliente/consultarCliente?nombre=Lionel

    //Crear un PostMapping ("/clienteCrearResponseEntity") crear un endpoint post para mandar a guardar un cliente, usando ResponseEntity
    @PostMapping("/clienteCrearResponseEntity")
    public ResponseEntity <Cliente> crearClienteResponseEntity(@RequestBody Cliente cli){
        listaClientes.add(cli);
        //Mostrar cliente
        System.out.println("Cliente creado");
        System.out.println("ID: " + cli.getId());
        System.out.println("Nombre: " + cli.getNombre());
        System.out.println("Apellido: " + cli.getApellido());
        return ResponseEntity
                .status(HttpStatus.CREATED)                                                          //Codigo de estado correcto 200
                .header("Content-Type", "application/json")             //Formato del body
                .header("Cache-Control", "no-cache")                    //No guardar en cache, evita respuestas obsoletas
                .header("X-App-Version", "1.0")                         //Version de la API
                .header("x-Response-Time", LocalDateTime.now().toString())
                .body(cli);                                                    // Cuerpo con el cliente creado
    }

}
