/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prueba.parcial.pkg1;

/**
 *
 * @author Duoc
 */
import java.time.LocalDate;
public class Docente {
    private String nombre;
    private int nrDocente;
    private String rut;
    private LocalDate fechaIngreso;
    private Sede sede;

    public Docente(String nombre, int nrDocente, String rut, LocalDate fechaIngreso, Sede sede){
        if(nombre == null || nombre.isEmpty()){
            throw new IllegalArgumentException("el nombre del docente no puede quedar vacio");
        }
        if (fechaIngreso.isAfter(LocalDate.now())){
            throw new IllegalArgumentException("la fecha de ingreso del docente no puede ser pasado hoy");
        }
        this.nombre = nombre;
        this.nrDocente = nrDocente;
        this.rut = rut;
        this.fechaIngreso = fechaIngreso;
        this.sede = sede;
    }

    public Docente(String nombre, Sede sede) {
        this.nombre = nombre;
        this.sede = sede;
    }

    String getNombre() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    Object getSede() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
     
}
