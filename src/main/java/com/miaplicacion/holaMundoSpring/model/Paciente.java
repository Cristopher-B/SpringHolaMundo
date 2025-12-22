package com.miaplicacion.holaMundoSpring.model;
import lombok.AllArgsConstructor; //Constructor con todos los atributos
import lombok.Getter;   //Getters y Setters con Lombok
import lombok.Setter;

@Getter @Setter
@AllArgsConstructor
//@NotAllArgsConstructor //Constructor vacio
public class Paciente{
    private Long id;
    private String dni;
    private String nombre;
    private String apellido;
    private String fechaNacimiento;
}