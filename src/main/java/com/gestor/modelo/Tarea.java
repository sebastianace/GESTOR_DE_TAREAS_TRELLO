package com.gestor.modelo;

/**
 * Representa una tarea del gestor. Tiene una prioridad, un estado y,
 * opcionalmente, un usuario asignado.
 */
public class Tarea {

    private int id;
    private String titulo;
    private String descripcion;
    private Prioridad prioridad;
    private Estado estado;
    private Usuario asignado;

    public Tarea(int id, String titulo, String descripcion, Prioridad prioridad) {
        this.id = id;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.prioridad = prioridad;
        this.estado = Estado.POR_REALIZAR;
        this.asignado = null;
    }

    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Prioridad getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(Prioridad prioridad) {
        this.prioridad = prioridad;
    }

    public Estado getEstado() {
        return estado;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    public Usuario getAsignado() {
        return asignado;
    }

    public void setAsignado(Usuario asignado) {
        this.asignado = asignado;
    }

    public String nombreAsignado() {
        return (asignado == null) ? "Sin asignar" : asignado.getNombre();
    }

    @Override
    public String toString() {
        return "[#" + id + "] " + titulo
                + " | Prioridad: " + prioridad
                + " | Estado: " + estado.getEtiqueta()
                + " | Asignado a: " + nombreAsignado();
    }
}
