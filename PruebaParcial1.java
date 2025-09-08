/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package prueba.parcial.pkg1;

/**
 *
 * @author Duoc
 */
import java.time.LocalDate;
public class PruebaParcial1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Sede sede1 = new Sede(1,"alameda","Santiago");
        
        Docente docente1 = new Docente("15.951.326-k", 166, "Juan Perez",
                LocalDate.of(2020, 3, 31), sede1);
        
        Estudiante estudiante1 = new Estudiante("21.856.789-6", "María Paz",
                20, LocalDate.of(2005, 2, 5));
        
         Asignatura asignatura1 = new Asignatura("PRG", "Programacion",
                estudiante1, docente1, 4.5, 6.0, 5.2);
        
        System.out.println("===== RESULTADOS =====");
        System.out.println("Estudiante: " + estudiante1.getNombre());
        System.out.println("Docente: " + docente1.getNombre() + " (Sede: " + docente1.getSede().getNombre() + ")");
        System.out.println("Asignatura: " + asignatura1.calcNotaPresentacion());

        System.out.println("Nota de Presentación: " + asignatura1.calcNotaPresentacion());
        System.out.println("¿Eximido?: " + (asignatura1.estaEximido() ? "Sí" : "No"));

        double notaExamen = 5.9 ;
        System.out.println(asignatura1.calcularNotaFinal(notaExamen));
    }


    }
    

