package com.gestor.vista;

import com.gestor.modelo.Estado;
import com.gestor.modelo.Prioridad;
import com.gestor.modelo.Tarea;
import com.gestor.modelo.Usuario;
import com.gestor.servicio.GestorTareas;

import javax.swing.JOptionPane;
import java.util.List;

/**
 * Interfaz de usuario con ventanas JOptionPane.
 * Se encarga de mostrar menus y pedir datos; la logica vive en GestorTareas.
 */
public class Menu {

    private final GestorTareas gestor;

    public Menu(GestorTareas gestor) {
        this.gestor = gestor;
    }

    /**
     * Muestra el menu principal en bucle hasta que el usuario elija salir.
     */
    public void iniciar() {
        boolean salir = false;
        while (!salir) {
            String opcion = JOptionPane.showInputDialog(null,
                    "===== GESTOR DE TAREAS (estilo Trello) =====\n\n"
                            + "1. Registrar usuario\n"
                            + "2. Crear tarea\n"
                            + "3. Asignar tarea a un usuario\n"
                            + "4. Cambiar estado de una tarea\n"
                            + "5. Ver tareas de un usuario (por prioridad)\n"
                            + "6. Ver tareas por estado (tablero)\n"
                            + "7. Ver todas las tareas\n"
                            + "0. Salir\n\n"
                            + "Escribe el numero de la opcion:",
                    "Menu principal", JOptionPane.QUESTION_MESSAGE);

            if (opcion == null) {
                salir = confirmarSalida();
                continue;
            }

            switch (opcion.trim()) {
                case "1" -> registrarUsuario();
                case "2" -> crearTarea();
                case "3" -> asignarTarea();
                case "4" -> cambiarEstado();
                case "5" -> verTareasDeUsuario();
                case "6" -> verTareasPorEstado();
                case "7" -> verTodas();
                case "0" -> salir = confirmarSalida();
                default -> mostrarError("Opcion no valida. Intenta de nuevo.");
            }
        }
        JOptionPane.showMessageDialog(null, "Gracias por usar el Gestor de Tareas.");
    }

    private boolean confirmarSalida() {
        int r = JOptionPane.showConfirmDialog(null,
                "Seguro que deseas salir?", "Salir",
                JOptionPane.YES_NO_OPTION);
        return r == JOptionPane.YES_OPTION;
    }

    private void registrarUsuario() {
        String nombre = JOptionPane.showInputDialog(null, "Nombre del usuario:");
        if (esVacio(nombre)) {
            mostrarError("El nombre no puede estar vacio.");
            return;
        }
        Usuario u = gestor.crearUsuario(nombre.trim());
        JOptionPane.showMessageDialog(null, "Usuario registrado:\n" + u);
    }

    private void crearTarea() {
        String titulo = JOptionPane.showInputDialog(null, "Titulo de la tarea:");
        if (esVacio(titulo)) {
            mostrarError("El titulo no puede estar vacio.");
            return;
        }
        String descripcion = JOptionPane.showInputDialog(null, "Descripcion de la tarea:");
        if (descripcion == null) {
            descripcion = "";
        }

        Prioridad prioridad = elegirPrioridad();
        if (prioridad == null) {
            return;
        }

        Tarea t = gestor.crearTarea(titulo.trim(), descripcion.trim(), prioridad);
        JOptionPane.showMessageDialog(null, "Tarea creada:\n" + t);
    }

    private void asignarTarea() {
        if (gestor.getTareas().isEmpty() || gestor.getUsuarios().isEmpty()) {
            mostrarError("Necesitas al menos un usuario y una tarea registrados.");
            return;
        }
        Integer idTarea = leerEntero("ID de la tarea a asignar:\n\n" + listadoTareas());
        if (idTarea == null) return;

        Integer idUsuario = leerEntero("ID del usuario:\n\n" + listadoUsuarios());
        if (idUsuario == null) return;

        boolean ok = gestor.asignarTarea(idTarea, idUsuario);
        if (ok) {
            JOptionPane.showMessageDialog(null, "Tarea asignada correctamente.");
        } else {
            mostrarError("No se encontro la tarea o el usuario con ese ID.");
        }
    }

    private void cambiarEstado() {
        if (gestor.getTareas().isEmpty()) {
            mostrarError("No hay tareas registradas.");
            return;
        }
        Integer idTarea = leerEntero("ID de la tarea:\n\n" + listadoTareas());
        if (idTarea == null) return;

        Estado estado = elegirEstado();
        if (estado == null) return;

        boolean ok = gestor.cambiarEstado(idTarea, estado);
        if (ok) {
            JOptionPane.showMessageDialog(null,
                    "Estado actualizado a: " + estado.getEtiqueta());
        } else {
            mostrarError("No se encontro una tarea con ese ID.");
        }
    }

    private void verTareasDeUsuario() {
        if (gestor.getUsuarios().isEmpty()) {
            mostrarError("No hay usuarios registrados.");
            return;
        }
        Integer idUsuario = leerEntero("ID del usuario:\n\n" + listadoUsuarios());
        if (idUsuario == null) return;

        Usuario u = gestor.buscarUsuarioPorId(idUsuario);
        if (u == null) {
            mostrarError("No existe un usuario con ese ID.");
            return;
        }

        List<Tarea> lista = gestor.tareasDeUsuarioPorPrioridad(idUsuario);
        if (lista.isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    u.getNombre() + " no tiene tareas asignadas.");
            return;
        }

        StringBuilder sb = new StringBuilder();
        sb.append("Tareas de ").append(u.getNombre())
                .append(" (ordenadas por prioridad):\n\n");
        for (Tarea t : lista) {
            sb.append(t).append("\n");
        }
        JOptionPane.showMessageDialog(null, sb.toString());
    }

    private void verTareasPorEstado() {
        Estado estado = elegirEstado();
        if (estado == null) return;

        List<Tarea> lista = gestor.tareasPorEstado(estado);
        StringBuilder sb = new StringBuilder();
        sb.append("Columna: ").append(estado.getEtiqueta()).append("\n\n");
        if (lista.isEmpty()) {
            sb.append("(sin tareas en este estado)");
        } else {
            for (Tarea t : lista) {
                sb.append(t).append("\n");
            }
        }
        JOptionPane.showMessageDialog(null, sb.toString());
    }

    private void verTodas() {
        if (gestor.getTareas().isEmpty()) {
            mostrarError("No hay tareas registradas.");
            return;
        }
        StringBuilder sb = new StringBuilder("Todas las tareas:\n\n");
        for (Tarea t : gestor.getTareas()) {
            sb.append(t).append("\n");
        }
        JOptionPane.showMessageDialog(null, sb.toString());
    }

    private Prioridad elegirPrioridad() {
        Object[] opciones = {"ALTA", "MEDIA", "BAJA"};
        int r = JOptionPane.showOptionDialog(null, "Selecciona la prioridad:",
                "Prioridad", JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE, null, opciones, opciones[1]);
        if (r == JOptionPane.CLOSED_OPTION) return null;
        return switch (r) {
            case 0 -> Prioridad.ALTA;
            case 1 -> Prioridad.MEDIA;
            case 2 -> Prioridad.BAJA;
            default -> null;
        };
    }

    private Estado elegirEstado() {
        Object[] opciones = {"Por realizar", "En proceso", "Finalizada"};
        int r = JOptionPane.showOptionDialog(null, "Selecciona el estado:",
                "Estado", JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE, null, opciones, opciones[0]);
        if (r == JOptionPane.CLOSED_OPTION) return null;
        return switch (r) {
            case 0 -> Estado.POR_REALIZAR;
            case 1 -> Estado.EN_PROCESO;
            case 2 -> Estado.FINALIZADA;
            default -> null;
        };
    }

    private String listadoTareas() {
        StringBuilder sb = new StringBuilder();
        for (Tarea t : gestor.getTareas()) {
            sb.append(t).append("\n");
        }
        return sb.toString();
    }

    private String listadoUsuarios() {
        StringBuilder sb = new StringBuilder();
        for (Usuario u : gestor.getUsuarios()) {
            sb.append(u).append("\n");
        }
        return sb.toString();
    }

    private Integer leerEntero(String mensaje) {
        String texto = JOptionPane.showInputDialog(null, mensaje);
        if (texto == null) return null;
        try {
            return Integer.parseInt(texto.trim());
        } catch (NumberFormatException e) {
            mostrarError("Debes escribir un numero valido.");
            return null;
        }
    }

    private boolean esVacio(String texto) {
        return texto == null || texto.trim().isEmpty();
    }

    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(null, mensaje, "Error",
                JOptionPane.ERROR_MESSAGE);
    }
}
