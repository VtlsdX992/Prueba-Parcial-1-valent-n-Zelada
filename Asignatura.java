/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prueba.parcial.pkg1;

/**
 *
 * @author Duoc
 */
public class Asignatura {
    private String codigoUnico;
    private String nombreAsignatura;
    private Estudiante estudiante;
    private Docente docente;
    private double nota1;
    private double nota2;
    private double nota3;

    public Asignatura(String codigoUnico, String nombreAsignatura, Estudiante estudiante1, Docente docente1, double par, double par1, double par2) {
        this.codigoUnico = codigoUnico;
        this.nombreAsignatura = nombreAsignatura;
        this.estudiante = estudiante;
        this.docente = docente;
        this.nota1 = nota1;
        this.nota2 = nota2;
        this.nota3 = nota3;
    }
    
    public double calcNotaPresentacion(){
         return (nota1 * 0.4) + (nota2 * 0.4) + (nota3 * 0.2);
    }
    public boolean estaEximido() {
        return calcNotaPresentacion() >= 5.5;
    }
    public String calcularNotaFinal(double notaExamen) {
        double presentacion = calcNotaPresentacion();
        double notaFinal = (presentacion * 0.7) + (notaExamen * 0.3);

        if (notaFinal >= 4.5) {
            return "Nota Final: " + String.format("%.2f", notaFinal) + "Aprobado ";
        } else {
            return "Nota Final: " + String.format("%.2f", notaFinal) + " Reprobado";
        }
    }

    String getNombre() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    Object getSede() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
