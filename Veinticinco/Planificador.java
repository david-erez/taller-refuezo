package Veinticinco;


import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Planificador {
    private List<Tarea> tareas;

    public Planificador() {
        this.tareas = new ArrayList<>();
    }

    public void agregarTarea(String nombre, int prioridad) {
        tareas.add(new Tarea(nombre, prioridad));
        System.out.println("✓ Tarea agregada: " + nombre);
    }

    public void completarTarea(String nombre) {
        for (Tarea tarea : tareas) {
            if (tarea.getNombre().equalsIgnoreCase(nombre)) {
                tarea.completar();
                System.out.println("✓ Tarea completada: " + nombre);
                return;
            }
        }
        System.out.println(" Tarea no encontrada: " + nombre);
    }

    public void listarTareasPendientes() {
        System.out.println("\n--- TAREAS PENDIENTES ---");
        boolean hayPendientes = false;
        for (Tarea tarea : tareas) {
            if (!tarea.isCompletada()) {
                System.out.println(tarea);
                hayPendientes = true;
            }
        }
        if (!hayPendientes) {
            System.out.println("No hay tareas pendientes.");
        }
    }

    public void listarTareasCompletadas() {
        System.out.println("\n--- TAREAS COMPLETADAS ---");
        boolean hayCompletadas = false;
        for (Tarea tarea : tareas) {
            if (tarea.isCompletada()) {
                System.out.println(tarea);
                hayCompletadas = true;
            }
        }
        if (!hayCompletadas) {
            System.out.println("No hay tareas completadas.");
        }
    }

    public void listarTodasLasTareas() {
        System.out.println("\n--- TODAS LAS TAREAS ---");
        if (tareas.isEmpty()) {
            System.out.println("No hay tareas registradas.");
        } else {
            for (Tarea tarea : tareas) {
                System.out.println(tarea);
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Planificador planificador = new Planificador();

        System.out.println("=== PLANIFICADOR DE TAREAS ===\n");

        while (true) {
            System.out.println("\n1. Agregar tarea");
            System.out.println("2. Completar tarea");
            System.out.println("3. Ver tareas pendientes");
            System.out.println("4. Ver tareas completadas");
            System.out.println("5. Ver todas las tareas");
            System.out.println("6. Salir");
            System.out.print("Opción: ");

            int opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Nombre de la tarea: ");
                    String nombre = sc.nextLine();
                    System.out.print("Prioridad (1=Baja, 2=Media, 3=Alta): ");
                    int prioridad = sc.nextInt();
                    try {
                        planificador.agregarTarea(nombre, prioridad);
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case 2:
                    System.out.print("Nombre de la tarea a completar: ");
                    String nombreCompletar = sc.nextLine();
                    planificador.completarTarea(nombreCompletar);
                    break;

                case 3:
                    planificador.listarTareasPendientes();
                    break;

                case 4:
                    planificador.listarTareasCompletadas();
                    break;

                case 5:
                    planificador.listarTodasLasTareas();
                    break;

                case 6:
                    System.out.println("¡Hasta luego!");
                    sc.close();
                    return;

                default:
                    System.out.println("Opción inválida.");
            }
        }
    }
}