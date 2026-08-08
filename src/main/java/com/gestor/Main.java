package com.gestor;

import com.gestor.modelo.Estado;
import com.gestor.modelo.Prioridad;
import com.gestor.modelo.Usuario;
import com.gestor.servicio.GestorTareas;
import com.gestor.vista.Menu;

/**
 * Punto de entrada del Gestor de Tareas.
 * Precarga algunos datos de ejemplo para facilitar la demostracion.
 */
public class Main {

    public static void main(String[] args) {
        GestorTareas gestor = new GestorTareas();
        cargarDatosDeEjemplo(gestor);

        Menu menu = new Menu(gestor);
        menu.iniciar();
    }

    /**
     * Crea usuarios y tareas de ejemplo para no partir de cero en la demo.
     */
    private static void cargarDatosDeEjemplo(GestorTareas gestor) {
        Usuario ana = gestor.crearUsuario("Ana");
        Usuario luis = gestor.crearUsuario("Luis");

        gestor.crearTarea("Disenar base de datos", "Modelo entidad-relacion", Prioridad.ALTA);
        gestor.crearTarea("Maquetar login", "Pantalla de inicio de sesion", Prioridad.MEDIA);
        gestor.crearTarea("Escribir README", "Documentacion del proyecto", Prioridad.BAJA);
        gestor.crearTarea("Corregir bug de login", "Falla al validar clave", Prioridad.ALTA);

        gestor.asignarTarea(1, ana.getId());
        gestor.asignarTarea(4, ana.getId());
        gestor.asignarTarea(2, luis.getId());

        gestor.cambiarEstado(1, Estado.EN_PROCESO);
        gestor.cambiarEstado(2, Estado.FINALIZADA);
    }
}