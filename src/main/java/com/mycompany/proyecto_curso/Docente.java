/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_curso;

/**
 *
 * @author Sala Sistemas
 */
public class Docente extends Persona {
    
    private String profesion;

    public Docente(String profesion, short nuip, String nombres, String apellidos, Genero genero) {
        super(nuip, nombres, apellidos, genero);
        this.profesion = profesion;
    } 
}
