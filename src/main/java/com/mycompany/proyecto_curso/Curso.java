/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_curso;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Sala Sistemas
 */
public class Curso {
    
    private short grupo;
    private short totalCupos;
    
    
   //asociaciónes 
   private Periodo periodo;
   private Docente docente;
   private Asignatura asignatura;
   
   //Asociaciones
   private List<Horario> horarios = new ArrayList<>();
   private List<Cupo> cupos = new ArrayList<>();

   
    public Curso(short grupo, short totalCupos, Periodo periodo, Asignatura asignatura, Horario horario) {
        this.grupo = grupo;
        this.totalCupos = totalCupos;
        this.periodo = periodo;
        this.docente = docente;
        this.asignatura = asignatura;
           
    }
   
   

    
   
   
   
   
    
}
