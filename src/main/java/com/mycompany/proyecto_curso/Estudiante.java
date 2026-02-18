/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_curso;

/**
 *
 * @author Sala Sistemas
 */
public class Estudiante extends Persona{
    
    private short codigoEstudiante;
    private Tabulado tabulado;

    public Estudiante(short codigoEstudiante, Tabulado tabulado, short nuip, String nombres, String apellidos, Genero genero) {
        super(nuip, nombres, apellidos, genero);
        this.codigoEstudiante = codigoEstudiante;
        this.tabulado = tabulado;
    }

    
    
    
    
    
    
}
