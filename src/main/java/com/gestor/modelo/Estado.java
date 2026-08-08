package com.gestor.modelo;

/**
 * Estados posibles de una tarea, como las columnas de un tablero Trello.
 * El flujo normal es: POR_REALIZAR -> EN_PROCESO -> FINALIZADA
 */
public enum Estado {
    POR_REALIZAR("Por realizar"),
    EN_PROCESO("En proceso"),
    FINALIZADA("Finalizada");

    private final String etiqueta;

    Estado(String etiqueta) {
        this.etiqueta = etiqueta;
    }

    public String getEtiqueta() {
        return etiqueta;
    }
}
