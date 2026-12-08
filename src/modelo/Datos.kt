package modelo

import  RESET
import  ROJO

data class Libro(
    val id: Int,
    val titulo: String,
    val autor: String,
    var disponible: Boolean = true
) {
    init {
        require(id > 1) { "El id no puede ser menor que uno" }
        require(titulo.isNotBlank()) { "${ROJO} El titulo no puede estar vacio $RESET" }
        require(autor.isNotBlank()) { "${ROJO} El autor no puede estar vacio $RESET" }
        require(!disponible) { "${ROJO} Libro no disponible $RESET" }
    }
}

data class Usuario(
    val id: Int,
    val nombre: String,
    val apellidos: String
) {
    init {
        require(nombre.isNotBlank()){"${ROJO} el nombre no puede estar vacio $RESET"}
        require(apellidos.isNotBlank()){"${ROJO} el apellido no puede estar vacio $RESET"}

    }
}

data class Prestamo(
    val idLibro: Int,
    val idUsuario: Int,
    val fechaPrestamo: String,
    var devuelto: Boolean = false
)

interface FuncionesBiblioteca {
    fun registrarLibro(libros: MutableList<Libro>)
    fun registrarUsuario(usuarios: MutableList<Usuario>)
    fun listarLibros(libros: List<Libro>)
    fun listarUsuarios(usuarios: List<Usuario>)
    fun realizarPrestamo(
        libros: MutableList<Libro>,
        usuarios: List<Usuario>,
        prestamos: MutableList<Prestamo>
    )

    fun devolverLibro(
        libros: MutableList<Libro>,
        prestamos: MutableList<Prestamo>
    )

    fun consultarPrestamosActivos(
        libros: List<Libro>,
        usuarios: List<Usuario>,
        prestamos: List<Prestamo>
    )

    fun buscarLibro(libros: List<Libro>)
}