package controlador

import modelo.FuncionesBiblioteca
import modelo.Libro
import modelo.Prestamo
import modelo.Usuario
import showMessage

class GestorListaLibro : FuncionesBiblioteca {
    override fun registrarLibro(libros: MutableList<Libro>) {
        try {


            print("Introduce el titulo del Libro\n : ")
            val titulo = readln().trim()
            print("Introduce el autor del Libro\n : ")
            val autor = readln().trim()

            val libro = Libro(titulo = titulo, autor = autor)
            libros.add(libro)
            print("Se ha registrado el libro correctamente ")
        } catch (e: IllegalArgumentException) {
            showMessage("Error! inesperado durante el registro del libro ")

        }
    }

    override fun registrarUsuario(usuarios: MutableList<Usuario>) {
        try {

            // Pedimos el nombre y apellido del alumno
            print("Introduce el apellido del Alumno\n : ")
            val nombre = readln().trim()
            print("Introduce el apellido del Alumno\n : ")
            val apellido = readln().trim()

            usuarios.add(Usuario(nombre = nombre, apellidos = apellido))  // Añadimos a la lista el registro
            println("Se ha registrado el Usuario correctamente")

        } catch (e: IllegalArgumentException) {
            showMessage("Error! inesperado durante el registro del usuario ")
        }
    }

    override fun listarLibros(libros: List<Libro>) {
        if (libros.isEmpty()) {
            showMessage("Error! Lista vacia")
            return
        }
        libros.forEachIndexed { index, libro -> println("${index + 1} .${libro.id} - ${libro.titulo} - ${libro.autor}") }
    }

    override fun listarUsuarios(usuarios: List<Usuario>) {
        if (usuarios.isEmpty()) {
            showMessage("Error! Lista vacia")
            return
        }
        usuarios.forEachIndexed { index, usuario -> println("${index + 1} .${usuario.id} - ${usuario.nombre}- ${usuario.apellidos}") }
    }

    override fun realizarPrestamo(
        libros: MutableList<Libro>,
        usuarios: List<Usuario>,
        prestamos: MutableList<Prestamo>
    ) {
        val disponibilidad = libros.filter { it.disponible }
        if (usuarios.isEmpty()) {
            showMessage("Error! Lista usuario vacia")
            return
        }
        if (libros.isEmpty()) {
            showMessage("Error! Lista libro vacia")
            return
        }

        usuarios.forEachIndexed { index, usuario -> println("${index + 1} .${usuario.id} - ${usuario.nombre}- ${usuario.apellidos}") }
        println("Elige un usuario\n:")
        val usuario = leerIndice(usuarios.size)?.let { usuarios[it] }
            ?: return showMessage("Error! inesperado usuario no valido ")


        disponibilidad.forEachIndexed { index, libro -> println("${index + 1} .${libro.id} - ${libro.titulo} - ${libro.autor}") }
        println("Selecciona un libro \n:")
        val libro = leerIndice(libros.size)?.let { disponibilidad[it] }
            ?: return showMessage("Error! inesperado libro no valido ")


        prestamos.add(Prestamo(idLibro = libro.id, idUsuario = usuario.id))
        libro.disponible = false
        println("Prestamo realizado a : '${libro.titulo}' para '${usuario.nombre}' correctamente")
    }

    override fun devolverLibro(
        libros: MutableList<Libro>,
        prestamos: MutableList<Prestamo>
    ) {
        val prestamoActivo = prestamos.filter { !it.devuelto }
        if (prestamoActivo.isEmpty()) {
            return showMessage(" No hay prestamos activos actualmente")
        }

        prestamoActivo.forEachIndexed { it, prestamo ->
            val tituloLibro = libros.find { it.id == prestamo.idLibro }?.titulo ?: "Libro desconocido"
            println("${it+1}.$tituloLibro (usuario ${prestamo.idUsuario})")
        }
        print("Elige libro a devolver \n :")
        val prestamoDevolver=leerIndice(libros.size)?.let { prestamoActivo[it]} ?: return showMessage("Error! al efectuar la devolucion")
        
        prestamoDevolver.devuelto = true
        libros.find { it.id == prestamoDevolver.idLibro }?.disponible = true
        println("Se ha devuelto el libro correctamente")

    }

    override fun consultarPrestamosActivos(
        libros: List<Libro>,
        usuarios: List<Usuario>,
        prestamos: List<Prestamo>
    ) {
        val prestamoActivo = prestamos.filter { !it.devuelto }
        if (prestamoActivo.isEmpty()) {
            return showMessage(" No hay prestamos activos actualmente")
        }
        prestamoActivo.forEach { prestamo ->
            val libro = libros.find { it.id == prestamo.idLibro }
            val usuario = usuarios.find { it.id == prestamo.idUsuario }

            println(
                "'${libro?.titulo ?: "?"}' -> '${usuario?.nombre ?: "?"}' ${usuario?.apellidos ?: "?"}" +
                        "desde ${prestamo.fechaPrestamo}"
            )
        }

    }

    override fun buscarLibro(libros: List<Libro>) {
        if (libros.isEmpty()) { // Comprueba si la lista esta vacia
            showMessage("Error!  lista de libros   vacia ")
            return
        }
        println("Introduce el metodo de busqueda del libro  (titulo, autor) ")
        val libroBuscado = readln().trim() // Lee el alumno  ya sea por nombre o por apellido

        if (libroBuscado.isEmpty()) { // Comprobamos el nombre o apellido no este vacio
            showMessage("Error! el alumno no puede estar vacio")
            return
        }
        val libroEncontrado = libros.filter {
            /** Realizamos un filtro por nombre o apellido en donde se mostrara el resultado de manera dinamica**/
            it.titulo.contains(libroBuscado, ignoreCase = true) ||
                    it.autor.contains(libroBuscado, ignoreCase = true)
        }
        if (libroEncontrado.isEmpty()) { // En el caso de fallar en la busqueda se imprime un mensaje
            showMessage("Error!  no se ha encontrado ningun alumno ")
        } else {
            libroEncontrado.forEach { libro ->
                val estadoLibro = if (libro.disponible) "Disponible" else "Prestado"
                println("[${libro.id}] - [${libro.titulo}] - [${libro.autor}] - [$estadoLibro]")

            }
        }

    }

    /**FUNCION AUXILIAR*/
    private fun leerIndice(tamanio: Int): Int? {
        val indice = (readln().trim().toIntOrNull() ?: return null) - 1
        return if (indice in 0 until tamanio) indice else null
    }
}