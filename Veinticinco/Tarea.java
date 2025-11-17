package Veinticinco;
/* 25. Planificador de tareas
Crea una clase Tarea (nombre, prioridad, estado) y una clase Planificador que gestione una lista de tareas. Permite agregar, completar y listar tareas pendientes o finalizadas.
Conceptos: POO, listas, filtrado y lógica condicional. */


public class Tarea {
    private String nombre;
    private int prioridad; // 1=baja, 2=media, 3=alta
    private boolean completada;

    public Tarea(String nombre, int prioridad) {
        this.nombre = nombre;
        this.prioridad = validarPrioridad(prioridad);
        this.completada = false;
    }

    private int validarPrioridad(int prioridad) {
        if (prioridad < 1 || prioridad > 3) {
            throw new IllegalArgumentException("Prioridad debe ser 1 (baja), 2 (media) o 3 (alta)");
        }
        return prioridad;
    }

    public String getNombre() {
        return nombre;
    }

    public int getPrioridad() {
        return prioridad;
    }

    public boolean isCompletada() {
        return completada;
    }

    public void completar() {
        this.completada = true;
    }

    public String getPrioridadTexto() {
        switch (prioridad) {
            case 1: return "Baja";
            case 2: return "Media";
            case 3: return "Alta";
            default: return "Desconocida";
        }
    }

    @Override
    public String toString() {
        String estado = completada ? "✓ Completada" : "○ Pendiente";
        return String.format("[%s] %s - Prioridad: %s", estado, nombre, getPrioridadTexto());
    }
}
