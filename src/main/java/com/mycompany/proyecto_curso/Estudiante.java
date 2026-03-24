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


public class Estudiante extends Persona{
    
    private short codigoEstudiante;
    
    private Programa programa;

    public Estudiante(short codigoEstudiante, Programa programa, short nuip, String nombres, String apellidos, Genero genero) {
        super(nuip, nombres, apellidos, genero);
        this.codigoEstudiante = codigoEstudiante;
        this.programa = programa;
    }

    public short getCodigoEstudiante() {
        return codigoEstudiante;
    }

    public Programa getPrograma() {
        return programa;
    }

    

    
    
    
    
    
    
}
