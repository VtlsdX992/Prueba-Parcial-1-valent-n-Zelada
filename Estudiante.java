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
public class Estudiante {
    private String rut;
    private String nombre;
    private int edad;
    private LocalDate fechaNacimiento;

    public Estudiante(String rut, String nombre, int edad, LocalDate fechaNacimiento){
          if (nombre == null || nombre.isEmpty()) {
            throw new IllegalArgumentException("El nombre del estudiante no puede quedar vacío.");
        }
        if (edad < 18 || edad >= 100) {
            throw new IllegalArgumentException("La edad del estudiante debe ser entre 18 y 99.");
        }
        this.rut = rut;
        this.nombre = nombre;
        this.edad = edad;
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getRut() {
        return rut;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }
    
    
    
}
