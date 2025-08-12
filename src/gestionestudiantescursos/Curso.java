
package gestionestudiantescursos;

public class Curso {
    String nombre;
    String codigo;
    Estudiante[] estudiantes;
    int contador = 0;

    public Curso(String nombre, String codigo, int capacidad) {
        this.nombre = nombre;
        this.codigo = codigo;
        estudiantes = new Estudiante[capacidad];
    }

    public void agregarEstudiante(Estudiante e) {
        if (contador < estudiantes.length) {
            estudiantes[contador] = e;
            System.out.println("Estudiante agregado: " + e.mostrarInfo());
            contador++;
        } else {
            System.out.println("El curso está lleno.");
        }
    }

    public void mostrarCurso() {
        System.out.println("\nCurso: " + nombre + " (" + codigo + ")");
        for (int i = 0; i < contador; i++) {
            System.out.println("- " + estudiantes[i].mostrarInfo());
        }
    }

    public double promedioGeneral() {
        double suma = 0;
        for (int i = 0; i < contador; i++) {
            suma += estudiantes[i].promedio;
        }
        return (contador > 0) ? suma / contador : 0;
    }
}
