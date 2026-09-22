/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.todogym.persistencia;

import com.mycompany.todogym.logica.Alumno;
import java.util.List;

/**
 *
 * @author danim
 */
public class controladoraPersistencia {
    //creo una instancia de JpaController para que mande los datos a la BD
    AlumnoJpaController aluJPA = new AlumnoJpaController();//necesita del driver de mysql en dependencies
    public List<Alumno> traerAlumnos(){
        return aluJPA.findAlumnoEntities();//trae todos los registros que hay en la DB de alumnos y
                                        // los devuelve al tipo de estructura que nosotros necesitemos
    }

    public void guardarAlumno(Alumno alu) {
        aluJPA.create(alu);
    }

    public void borrarAlumno(int idAlumno) {
        try {
            aluJPA.destroy(idAlumno);
        } catch (Exception ex) {
            System.getLogger(controladoraPersistencia.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    public Alumno traerAlumnos(int idAlumno) {
       return aluJPA.findAlumno(idAlumno);
    }

    public void modificarAlumno(Alumno alumno) {
        try {
            aluJPA.edit(alumno);
        } catch (Exception ex) {
            System.getLogger(controladoraPersistencia.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
    
}
