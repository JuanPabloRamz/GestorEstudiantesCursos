
package gestionestudiantescursos;

public class GestionEstudiantesCursos {

    public static void main(String[] args) {
        Estudiante e1 = new Estudiante("Juan", "A001", 8.5);
        Estudiante e2 = new Estudiante("Pablo", "A002", 9.2);
        Curso curso = new Curso("Programación", "CS101", 5);

        curso.agregarEstudiante(e1);
        curso.agregarEstudiante(e2);

        curso.mostrarCurso();
        System.out.println("\nPromedio general del curso: " + curso.promedioGeneral());
        System.out.println("Total de estudiantes registrados: " + Estudiante.totalEstudiantes);
    }
 }
    

