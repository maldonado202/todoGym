/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.todogym.logica;

import com.mycompany.todogym.persistencia.controladoraPersistencia;
import java.util.Date;
import java.util.List;

/**
 *
 * @author danim
 */
public class controladora {
    controladoraPersistencia controlPersis = new controladoraPersistencia(); //conecto con la persistencia
    //la logica recibe los datos de la igu y crea el objeto

    public void guardarAlumno(String nombre, String apellido, String observacionesMedicas, Date abono) {
        Alumno alu = new Alumno();
        alu.setNombre(nombre);
        alu.setApellido(apellido);
        alu.setObservacionesMedicas(observacionesMedicas);
        alu.setAbono(abono);
        controlPersis.guardarAlumno(alu);
    }

    public List<Alumno> traerAlumnos() {
       //llamo a la persistencia, ella ejecuta el metodo traerAlumnos y 
        //lo retorna a quien haya llamado a este metodo que es Registro y 
        //Registro carga los autos en la igu
        return controlPersis.traerAlumnos();
        
    }

    public void borrarAlumno(int idAlumno) {
        controlPersis.borrarAlumno(idAlumno);
    }

    public Alumno traerAlumnos(int idAlumno) {
        return controlPersis.traerAlumnos(idAlumno);
    }

    public void modificarAlumno(Alumno alumno, String nombre, String apellido, String observacionesMedicas, Date abono) {
        alumno.setNombre(nombre);
        alumno.setApellido(apellido);
        alumno.setObservacionesMedicas(observacionesMedicas);
        alumno.setAbono(abono);
        //pido a la persistencia  que lo modifique
        controlPersis.modificarAlumno(alumno);
    }

    

    

    
    
}
