
package gestionestudiantescursos;

public class Estudiante {
    String nombre;
    String matricula;
    double promedio;
    static int totalEstudiantes = 0;

    public Estudiante(String nombre, String matricula, double promedio) {
        this.nombre = nombre;
        this.matricula = matricula;
        this.promedio = promedio;
        totalEstudiantes++;
    }

    public String mostrarInfo() {
        return nombre + " (" + matricula + ") - Promedio: " + promedio;
    }
}
