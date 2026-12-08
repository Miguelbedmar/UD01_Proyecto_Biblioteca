package controlador

import modelo.FuncionesBiblioteca
import modelo.Libro
import modelo.Prestamo
import modelo.Usuario

class GestorListaLibro: FuncionesBiblioteca {
    override fun registrarLibro(libros: MutableList<Libro>) {
        TODO("Not yet implemented")
    }

    override fun registrarUsuario(usuarios: MutableList<Usuario>) {
        TODO("Not yet implemented")
    }

    override fun listarLibros(libros: List<Libro>) {
        TODO("Not yet implemented")
    }

    override fun listarUsuarios(usuarios: List<Usuario>) {
        TODO("Not yet implemented")
    }

    override fun realizarPrestamo(
        libros: MutableList<Libro>,
        usuarios: List<Usuario>,
        prestamos: MutableList<Prestamo>
    ) {
        TODO("Not yet implemented")
    }

    override fun devolverLibro(
        libros: MutableList<Libro>,
        prestamos: MutableList<Prestamo>
    ) {
        TODO("Not yet implemented")
    }

    override fun consultarPrestamosActivos(
        libros: List<Libro>,
        usuarios: List<Usuario>,
        prestamos: List<Prestamo>
    ) {
        TODO("Not yet implemented")
    }

    override fun buscarLibro(libros: List<Libro>) {
        TODO("Not yet implemented")
    }
}