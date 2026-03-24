/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_curso;

/**
 *
 * @author Sala Sistemas
 */

//Nota 1.0

public class Programa {
    
    private short codigo;
    private String nombre;
    
    //Asociaciones
    private Cupo cupo;
    private Estudiante estudiante;
    

    public Programa(short codigo, String nombre, Cupo cupo, Estudiante estudiante) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.cupo = cupo;
        this.estudiante = estudiante;
    }

   
   
}
