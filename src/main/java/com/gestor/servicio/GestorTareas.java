package com.gestor.servicio;

import com.gestor.modelo.Estado;
import com.gestor.modelo.Prioridad;
import com.gestor.modelo.Tarea;
import com.gestor.modelo.Usuario;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Contiene toda la logica del gestor: guardar tareas y usuarios,
 * crearlos, asignarlos, cambiar estados y filtrar.
 */
public class GestorTareas {

    private final List<Tarea> tareas = new ArrayList<>();
    private final List<Usuario> usuarios = new ArrayList<>();
    private int siguienteIdTarea = 1;
    private int siguienteIdUsuario = 1;

    public Usuario crearUsuario(String nombre) {
        Usuario usuario = new Usuario(siguienteIdUsuario, nombre);
        siguienteIdUsuario++;
        usuarios.add(usuario);
        return usuario;
    }

    public List<Usuario> getUsuarios() {
        return usuarios;
    }

    public Usuario buscarUsuarioPorId(int id) {
        for (Usuario u : usuarios) {
            if (u.getId() == id) {
                return u;
            }
        }
        return null;
    }

    public Tarea crearTarea(String titulo, String descripcion, Prioridad prioridad) {
        Tarea tarea = new Tarea(siguienteIdTarea, titulo, descripcion, prioridad);
        siguienteIdTarea++;
        tareas.add(tarea);
        return tarea;
    }

    public List<Tarea> getTareas() {
        return tareas;
    }

    public Tarea buscarTareaPorId(int id) {
        for (Tarea t : tareas) {
            if (t.getId() == id) {
                return t;
            }
        }
        return null;
    }

    public boolean asignarTarea(int idTarea, int idUsuario) {
        Tarea tarea = buscarTareaPorId(idTarea);
        Usuario usuario = buscarUsuarioPorId(idUsuario);
        if (tarea == null || usuario == null) {
            return false;
        }
        tarea.setAsignado(usuario);
        return true;
    }

    public boolean cambiarEstado(int idTarea, Estado nuevoEstado) {
        Tarea tarea = buscarTareaPorId(idTarea);
        if (tarea == null) {
            return false;
        }
        tarea.setEstado(nuevoEstado);
        return true;
    }

    public List<Tarea> tareasDeUsuarioPorPrioridad(int idUsuario) {
        List<Tarea> resultado = new ArrayList<>();
        for (Tarea t : tareas) {
            if (t.getAsignado() != null && t.getAsignado().getId() == idUsuario) {
                resultado.add(t);
            }
        }
        resultado.sort(Comparator.comparingInt(
                (Tarea t) -> t.getPrioridad().getNivel()).reversed());
        return resultado;
    }

    public List<Tarea> tareasPorEstado(Estado estado) {
        List<Tarea> resultado = new ArrayList<>();
        for (Tarea t : tareas) {
            if (t.getEstado() == estado) {
                resultado.add(t);
            }
        }
        return resultado;
    }
}
