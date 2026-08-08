package com.gestor.modelo;

/**
 * Niveles de prioridad de una tarea.
 * El valor "nivel" permite ordenar las tareas de mayor a menor prioridad.
 */
public enum Prioridad {
    ALTA(3),
    MEDIA(2),
    BAJA(1);

    private final int nivel;

    Prioridad(int nivel) {
        this.nivel = nivel;
    }

    public int getNivel() {
        return nivel;
    }
}
