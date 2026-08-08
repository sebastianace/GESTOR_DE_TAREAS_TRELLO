# ðŸ—‚ï¸ Gestor de Tareas (estilo Trello)

AplicaciÃ³n de escritorio en **Java** para gestionar tareas al estilo de **Jira** o
**Trello**: se crean tareas con una prioridad, se asignan a usuarios, se cambia su
estado a lo largo del flujo de trabajo y se visualizan organizadas por prioridad o
por estado (como las columnas de un tablero).

Este proyecto fue desarrollado como un trabajo acadÃ©mico en equipo, con especial
Ã©nfasis en **buenas prÃ¡cticas de trabajo colaborativo con Git**: uso de ramas,
Pull Requests con revisiÃ³n cruzada y *Conventional Commits*.

---

## âœ¨ Funcionalidades

- **Registrar usuarios** a los que asignar trabajo.
- **Crear tareas** con prioridad **ALTA**, **MEDIA** o **BAJA**.
- **Asignar** una tarea a un usuario.
- **Ver las tareas de un usuario** ordenadas automÃ¡ticamente de mayor a menor prioridad.
- **Cambiar el estado** de una tarea a lo largo del flujo: *Por realizar â†’ En proceso â†’ Finalizada*.
- **Ver las tareas por estado**, como las columnas de un tablero Kanban.
- **Listar todas las tareas** registradas.
- Interfaz grÃ¡fica sencilla e intuitiva con ventanas `JOptionPane`.
- ValidaciÃ³n de entradas (campos vacÃ­os, textos donde se esperan nÃºmeros, cancelaciones).

---

## ðŸ› ï¸ TecnologÃ­as utilizadas

| TecnologÃ­a | Uso en el proyecto |
|------------|--------------------|
| **Java 17** | Lenguaje principal |
| **Swing (JOptionPane)** | Interfaz grÃ¡fica de usuario |
| **Maven** | Estructura y organizaciÃ³n del proyecto |
| **Git y GitHub** | Control de versiones y trabajo en equipo |

---

## ðŸ§± Arquitectura del proyecto

El cÃ³digo estÃ¡ organizado en paquetes segÃºn la responsabilidad de cada clase, siguiendo
una separaciÃ³n clara entre **modelo**, **lÃ³gica** e **interfaz**:

```
src/main/java/com/gestor/
â”œâ”€â”€ Main.java                 # Punto de entrada + datos de ejemplo
â”‚
â”œâ”€â”€ modelo/                   # Representa los datos del dominio
â”‚   â”œâ”€â”€ Prioridad.java        # enum: ALTA, MEDIA, BAJA
â”‚   â”œâ”€â”€ Estado.java           # enum: POR_REALIZAR, EN_PROCESO, FINALIZADA
â”‚   â”œâ”€â”€ Usuario.java          # id + nombre
â”‚   â””â”€â”€ Tarea.java            # id, tÃ­tulo, descripciÃ³n, prioridad, estado, asignado
â”‚
â”œâ”€â”€ servicio/                 # Contiene toda la lÃ³gica del sistema
â”‚   â””â”€â”€ GestorTareas.java     # Crear, asignar, cambiar estado, filtrar y ordenar
â”‚
â””â”€â”€ vista/                    # InteracciÃ³n con el usuario
    â””â”€â”€ Menu.java             # MenÃºs y diÃ¡logos con JOptionPane
```

Esta separaciÃ³n permite que la **lÃ³gica sea independiente de la interfaz**: el
`GestorTareas` podrÃ­a reutilizarse con una interfaz de consola, web o de escritorio
sin cambiar una sola lÃ­nea de su cÃ³digo.

---

## ðŸš€ CÃ³mo ejecutar el proyecto

### Requisitos previos
- Tener instalado **Java 17** o superior (`java -version` para comprobarlo).

### OpciÃ³n 1 â€” Desde un IDE (recomendado)
1. Clona el repositorio.
2. Ãbrelo en **IntelliJ IDEA**, **Eclipse** o **VS Code** (con extensiones de Java).
3. Ejecuta el archivo `Main.java`.

### OpciÃ³n 2 â€” Desde la terminal
Situado en la carpeta raÃ­z del proyecto:

```bash
# 1. Compilar todo el cÃ³digo fuente
javac -d build $(find src -name "*.java")

# 2. Ejecutar la aplicaciÃ³n
java -cp build com.gestor.Main
```

> Al iniciar, el programa carga automÃ¡ticamente algunos usuarios y tareas de ejemplo
> para que puedas probar todas las funciones de inmediato.

---

## ðŸ–±ï¸ CÃ³mo se usa

Al ejecutar, aparece un menÃº principal con las siguientes opciones:

1. **Registrar usuario** â€“ aÃ±ade una persona al sistema.
2. **Crear tarea** â€“ define una tarea nueva y su prioridad.
3. **Asignar tarea a un usuario** â€“ vincula una tarea con un usuario.
4. **Cambiar estado de una tarea** â€“ mueve la tarea por el flujo de trabajo.
5. **Ver tareas de un usuario** â€“ muestra sus tareas ordenadas por prioridad.
6. **Ver tareas por estado** â€“ muestra la "columna" de un estado (vista de tablero).
7. **Ver todas las tareas** â€“ lista completa del sistema.
0. **Salir**.

---

## ðŸŒ¿ MetodologÃ­a de trabajo con Git

El desarrollo siguiÃ³ un flujo de ramas para mantener `main` siempre estable:

- Cada funcionalidad se desarrollÃ³ en su propia rama `feature/...`.
- Los cambios se integraron a `main` Ãºnicamente mediante **Pull Requests**.
- Cada PR fue **revisado por el otro integrante** antes de hacer *merge*.
- Los mensajes de commit siguen la convenciÃ³n **Conventional Commits**
  (`feat:`, `fix:`, `refactor:`, `docs:`, `chore:`).

Ejemplos reales de commits del proyecto:

```
feat: agregar enums Prioridad y Estado
feat: implementar GestorTareas con crear, asignar y filtrar
feat: agregar menu con JOptionPane
refactor: unificar modelo con enums y gestor compatible con la vista
```

---

## ðŸ‘¥ Equipo

| Integrante | Rol principal |
|------------|---------------|
| **SebastiÃ¡n Acelas** | Estructura, modelo, vista e integraciÃ³n del proyecto |
| **leonardo HernÃ¡ndez** | Modelo, lÃ³gica del gestor y presentaciÃ³n |

---
