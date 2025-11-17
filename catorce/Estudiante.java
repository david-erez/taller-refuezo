package catorce;
/* 14. Clase Estudiante
Crea una clase Estudiante con nombre, programa y lista de calificaciones. Incluye un método para calcular el promedio y otro para mostrar si aprobó.
Conceptos: listas, métodos, condicionales. */

public class Estudiante {
    private String nombre;
    private double[] calificaciones;

public Estudiante(String nombre, double[] calificaciones) {
    this.nombre = nombre;
    this.calificaciones = calificaciones;
}

public double calcularPromedio() {
    double suma = 0;
    for (double nota : calificaciones) {
        suma += nota;
    }
    return suma / calificaciones.length;
}

public void determinaAprueba() {
    double promedio = calcularPromedio();
    if (promedio >= 60) {
        System.out.println(nombre + " ha aprobado con un promedio de: " + promedio);
    } else {
        System.out.println(nombre + " no ha aprobado con un promedio de: " + promedio);
     }
}

    public static void main(String[] args) {
        double[] calificaciones = {75.5, 82.0, 68.5, 90.0};
        Estudiante estudiante = new Estudiante("Juan", calificaciones);
        estudiante.determinaAprueba();
    }
    
}
