package com.gestor.servicio;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.gestor.modelo.Tarea;
import com.gestor.modelo.Usuario;


public class GestorTareas {

    // Almacenamiento en memoria usando un HashMap para búsquedas ultra rápidas
    private Map<Integer, Tarea> tareas;

    // Constructor que inicializa el mapa para evitar NullPointerException
    public GestorTareas() {
        this.tareas = new HashMap<>();
    }

    /**
     * Crea una nueva tarea. Por defecto, su estado inicial es "Pendiente".
     */
    public void crearTarea(int id, String descripcion, String prioridad, Usuario usuarioAsignado) {
        if (tareas.containsKey(id)) {
            throw new IllegalArgumentException("Ya existe una tarea con el ID: " + id);
        }
        if (descripcion == null || descripcion.trim().isEmpty()) {
            throw new IllegalArgumentException("La descripción de la tarea no puede estar vacía.");
        }
        
        // El estado inicial siempre será "Pendiente" al crearla
        Tarea nuevaTarea = new Tarea(id, descripcion, prioridad, "Pendiente", usuarioAsignado);
        tareas.put(id, nuevaTarea);
    }

    /**
     * Asigna un usuario a una tarea existente.
     */
    public void asignarTarea(int idTarea, Usuario nuevoUsuario) {
        Tarea tarea = tareas.get(idTarea);
        if (tarea == null) {
            throw new IllegalArgumentException("No se encontró ninguna tarea con el ID: " + idTarea);
        }
        tarea.setUsuarioAsignado(nuevoUsuario);
    }

    /**
     * Cambia el estado de una tarea (Pendiente, En Progreso, Completada).
     */
    public void cambiarEstado(int idTarea, String nuevoEstado) {
        Tarea tarea = tareas.get(idTarea);
        if (tarea == null) {
            throw new IllegalArgumentException("No se encontró ninguna tarea con el ID: " + idTarea);
        }
        if (nuevoEstado == null || nuevoEstado.trim().isEmpty()) {
            throw new IllegalArgumentException("El nuevo estado no puede ser nulo o vacío.");
        }
        tarea.setEstado(nuevoEstado);
    }

    /**
     * Filtra y lista tareas por su estado usando flujos (Streams).
     */
    public List<Tarea> listarTareasPorEstado(String estado) {
        if (estado == null) {
            return new ArrayList<>();
        }
        return tareas.values().stream()
                .filter(t -> t.getEstado().equalsIgnoreCase(estado))
                .collect(Collectors.toList());
    }

    /**
     * Retorna todas las tareas registradas (útil para la visualización global).
     */
    public List<Tarea> obtenerTodasLasTareas() {
        return new ArrayList<>(tareas.values());
    }
    
}
