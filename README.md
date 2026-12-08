# UD01_Proyecto_Biblioteca

➡️ Este proyecto está realizado por Miguel Bedmar, actual alumno de segundo de Desarrollo de Aplicaciones Multimedia.

## 📋 Descripción.

Aplicación de consola desarrollada en Kotlin donde se pueden registrar libros y usuarios, listarlos, buscar libros por título o autor, realizar préstamos, devolver libros y consultar los préstamos activos.

El sistema utiliza listas mutables de `Libro`, `Usuario` y `Prestamo`. Cada una es una data class que se valida a sí misma mediante el bloque `init` y `require`. La clase `GestorListaLibro` implementa la interfaz `FuncionesBiblioteca`. Los identificadores de libros y usuarios se generan automáticamente con un contador en el `companion object`.

## 🎯 Objetivo.

- Practicar el uso de listas mutables y la relación entre varias colecciones.
- Mejorar las validaciones respecto a anteriores proyectos.
- Reutilizar código que cubra tareas repetitivas.

## 🏗️ Estructura de proyecto.
````
UD01_Proyecto_Biblioteca/
└── src/
├── controlador/
│   ├── GestorListaLibro.kt
│   └── MenuPrincipal.kt
├── main/
│   └── Main.kt
└── modelo/
└── Datos.kt
````
## 👩‍💻 Tecnologías.

- Kotlin: lenguaje principal de la aplicación.
- Git: control de versiones.
- GitHub: repositorio.
- Librerías personales: `showMessage` y `formateoMenuPrincipalContacto`, métodos reutilizados de un proyecto anterior o de otro lenguaje como Java.