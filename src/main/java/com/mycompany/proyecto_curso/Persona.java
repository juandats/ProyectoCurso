/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_curso;

/**
 *
 * @author Sala Sistemas
 */
public class Persona {
    private short nuip;
    private String nombres;
    private String apellidos;
    private Genero genero;

    public Persona(short nuip, String nombres, String apellidos, Genero genero) {
        this.nuip = nuip;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.genero = genero;
    }

    public short getNuip() {
        return nuip;
    }

    public String getNombres() {
        return nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public Genero getGenero() {
        return genero;
    }

    
    
    
}
