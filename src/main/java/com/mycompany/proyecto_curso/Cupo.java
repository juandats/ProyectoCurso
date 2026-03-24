/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_curso;

/**
 *
 * @author Sala Sistemas
 */
public class Cupo {
    
    private short cantidad;
    private short disponibles;
    
    //Asociacion
    private Programa programa;

    public Cupo(short cantidad, short disponibles, Programa programa) {
        this.cantidad = cantidad;
        this.disponibles = disponibles;
        this.programa = programa;
    }
    
    
    
    
}
