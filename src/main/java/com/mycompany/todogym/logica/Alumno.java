/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.todogym.logica;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

/**
 *
 * @author danim
 */
@Entity
public class Alumno implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;
    private String nombre;
    private String apellido;
    private String observacionesMedicas;
    @Temporal(TemporalType.DATE)
    private Date abono;
    
    //metodo constructor
    public Alumno(){
        
    }
    
    public Alumno(int id, String nombre, String apellido, String observacionesMedicas, Date abono){
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.observacionesMedicas = observacionesMedicas;
        this.abono = abono;
        
    }
    
    //getters setters
    public int getId(){
        return id;
    }
    public void setId(int id){
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public String getApellido(){
        return apellido;
    }
    public void setApellido(String apellido){
        this.apellido = apellido;
    }


    public String getObservacionesMedicas() {
        return observacionesMedicas;
    }

    public void setObservacionesMedicas(String observacionesMedicas) {
        this.observacionesMedicas = observacionesMedicas;
    }

    public Date getAbono() {
        return abono;
    }
    public void setAbono(Date abono) {
        this.abono = abono;
    }
    
    
    
    
    
    
}
