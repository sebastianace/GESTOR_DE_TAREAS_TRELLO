# 🗂️ Gestor de Tareas (estilo Trello)

Aplicación de escritorio en **Java** para gestionar tareas al estilo de **Jira** o
**Trello**: se crean tareas con una prioridad, se asignan a usuarios, se cambia su
estado a lo largo del flujo de trabajo y se visualizan organizadas por prioridad o
por estado (como las columnas de un tablero).

Este proyecto fue desarrollado como un trabajo académico en equipo, con especial
énfasis en **buenas prácticas de trabajo colaborativo con Git**: uso de ramas,
Pull Requests con revisión cruzada y *Conventional Commits*.

---

## ✨ Funcionalidades

- **Registrar usuarios** a los que asignar trabajo.
- **Crear tareas** con prioridad **ALTA**, **MEDIA** o **BAJA**.
- **Asignar** una tarea a un usuario.
- **Ver las tareas de un usuario** ordenadas automáticamente de mayor a menor prioridad.
- **Cambiar el estado** de una tarea a lo largo del flujo: *Por realizar → En proceso → Finalizada*.
- **Ver las tareas por estado**, como las columnas de un tablero Kanban.
- **Listar todas las tareas** registradas.
- Interfaz gráfica sencilla e intuitiva con ventanas `JOptionPane`.
- Validación de entradas (campos vacíos, textos donde se esperan números, cancelaciones).

---

## 🛠️ Tecnologías utilizadas

| Tecnología | Uso en el proyecto |
|------------|--------------------|
| **Java 17** | Lenguaje principal |
| **Swing (JOptionPane)** | Interfaz gráfica de usuario |
| **Maven** | Estructura y organización del proyecto |
| **Git y GitHub** | Control de versiones y trabajo en equipo |

---

## 🧱 Arquitectura del proyecto

El código está organizado en paquetes según la responsabilidad de cada clase, siguiendo
una separación clara entre **modelo**, **lógica** e **interfaz**:

```
src/main/java/com/gestor/
├── Main.java                 # Punto de entrada + datos de ejemplo
│
├── modelo/                   # Representa los datos del dominio
│   ├── Prioridad.java        # enum: ALTA, MEDIA, BAJA
│   ├── Estado.java           # enum: POR_REALIZAR, EN_PROCESO, FINALIZADA
│   ├── Usuario.java          # id + nombre
│   └── Tarea.java            # id, título, descripción, prioridad, estado, asignado
│
├── servicio/                 # Contiene toda la lógica del sistema
│   └── GestorTareas.java     # Crear, asignar, cambiar estado, filtrar y ordenar
│
└── vista/                    # Interacción con el usuario
    └── Menu.java             # Menús y diálogos con JOptionPane
```

Esta separación permite que la **lógica sea independiente de la interfaz**: el
`GestorTareas` podría reutilizarse con una interfaz de consola, web o de escritorio
sin cambiar una sola línea de su código.

---

## 🚀 Cómo ejecutar el proyecto

### Requisitos previos
- Tener instalado **Java 17** o superior (`java -version` para comprobarlo).

### Opción 1 — Desde un IDE (recomendado)
1. Clona el repositorio.
2. Ábrelo en **IntelliJ IDEA**, **Eclipse** o **VS Code** (con extensiones de Java).
3. Ejecuta el archivo `Main.java`.

### Opción 2 — Desde la terminal
Situado en la carpeta raíz del proyecto:

```bash
# 1. Compilar todo el código fuente
javac -d build $(find src -name "*.java")

# 2. Ejecutar la aplicación
java -cp build com.gestor.Main
```

> Al iniciar, el programa carga automáticamente algunos usuarios y tareas de ejemplo
> para que puedas probar todas las funciones de inmediato.

---

## 🖱️ Cómo se usa

Al ejecutar, aparece un menú principal con las siguientes opciones:

1. **Registrar usuario** – añade una persona al sistema.
2. **Crear tarea** – define una tarea nueva y su prioridad.
3. **Asignar tarea a un usuario** – vincula una tarea con un usuario.
4. **Cambiar estado de una tarea** – mueve la tarea por el flujo de trabajo.
5. **Ver tareas de un usuario** – muestra sus tareas ordenadas por prioridad.
6. **Ver tareas por estado** – muestra la "columna" de un estado (vista de tablero).
7. **Ver todas las tareas** – lista completa del sistema.
0. **Salir**.

---

## 🌿 Metodología de trabajo con Git

El desarrollo siguió un flujo de ramas para mantener `main` siempre estable:

- Cada funcionalidad se desarrolló en su propia rama `feature/...`.
- Los cambios se integraron a `main` únicamente mediante **Pull Requests**.
- Cada PR fue **revisado por el otro integrante** antes de hacer *merge*.
- Los mensajes de commit siguen la convención **Conventional Commits**
  (`feat:`, `fix:`, `refactor:`, `docs:`, `chore:`).

Ejemplos reales de commits del proyecto:

```
feat: agregar enums Prioridad y Estado
feat: implementar GestorTareas con crear, asignar y filtrar
feat: agregar menu con JOptionPane
refactor: unificar modelo con enums y gestor compatible con la vista
```

---

## 👥 Equipo

| Integrante | Rol principal |
|------------|---------------|
| **Sebastián** | Estructura, modelo, vista e integración del proyecto |
| **leonardo Hernández** | Modelo, lógica del gestor y presentación |


---
