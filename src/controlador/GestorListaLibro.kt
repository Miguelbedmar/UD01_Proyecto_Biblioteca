package controlador

import modelo.FuncionesBiblioteca
import modelo.Libro
import modelo.Prestamo
import modelo.Usuario
import showMessage
var controlBucle =true
class GestorListaLibro : FuncionesBiblioteca {
    override fun registrarLibro(libros: MutableList<Libro>) {

           try {
               print("Introduce el titulo del Libro\n : ")
               val titulo = readln().trim()
               print("Introduce el autor del Libro\n : ")
               val autor = readln().trim()


               val libro = Libro(titulo = titulo, autor = autor)
               libros.add(libro)
               print("Se ha registrado el libro correctamente\n ")
               controlBucle=false
           } catch (e: IllegalArgumentException) {
               showMessage("Error! ${e.message} ")           }
       }


    override fun registrarUsuario(usuarios: MutableList<Usuario>) {
        try {

            // Pedimos el nombre y apellido del usuario
            print("Introduce el nombre del usuario\n : ")
            val nombre = readln().trim()
            print("Introduce el apellido del usuario\n : ")
            val apellido = readln().trim()

            usuarios.add(Usuario(nombre = nombre, apellidos = apellido))  // Añadimos a la lista el registro
            println("Se ha registrado el Usuario correctamente\n")

        } catch (e: IllegalArgumentException) {
            showMessage("Error! ${e.message} ")
        }
    }

    override fun listarLibros(libros: List<Libro>) {
        if (libros.isEmpty()) {
            showMessage("Error! No hay libros registrados")
            return
        }
        libros.forEach { libro ->
            val estado = if (libro.disponible) "Disponible" else "Prestado"
            println("[${libro.id}] ${libro.titulo} - ${libro.autor} ($estado)")
        }
    }

    override fun listarUsuarios(usuarios: List<Usuario>) {
        if (usuarios.isEmpty()) {
            showMessage("Error! No hay usuarios registrados")
            return
        }
        usuarios.forEach { usuario ->
            println("[${usuario.id}] ${usuario.nombre} ${usuario.apellidos}")
        }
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
        if (disponibilidad.isEmpty()) {
            showMessage("Error! No hay libros disponible")
            return
        }

        usuarios.forEach { println("[${it.id}] ${it.nombre} ${it.apellidos}") }
        print("Introduce el id del usuario\n : ")
        val usuario = readln().trim().toIntOrNull()
            ?.let { id -> usuarios.find { it.id == id } }
            ?: return showMessage("Error! Usuario no válido")


        disponibilidad.forEach { println("[${it.id}] ${it.titulo} - ${it.autor}") }
        print("Introduce el id del libro\n : ")
        val libro = readln().trim().toIntOrNull()
            ?.let { id -> disponibilidad.find { it.id == id } }
            ?: return showMessage("Error! Libro no válido")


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

        prestamoActivo.forEachIndexed { index, prestamo ->
            val tituloLibro = libros.find { it.id == prestamo.idLibro }?.titulo ?: "Libro desconocido"
            println("${index+1}.$tituloLibro (usuario ${prestamo.idUsuario})")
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

        if (libroBuscado.isEmpty()) { // Comprobamos que el titulo o autor no esten vacios
            showMessage("Error! el libro no puede estar vacio")
            return
        }
        val libroEncontrado = libros.filter {
            /** Realizamos un filtro por titulo o autor en donde se mostrara el resultado de manera dinamica**/
            it.titulo.contains(libroBuscado, ignoreCase = true) ||
                    it.autor.contains(libroBuscado, ignoreCase = true)
        }
        if (libroEncontrado.isEmpty()) { // En el caso de fallar en la busqueda se imprime un mensaje
            showMessage("No se ha encontrado ningun libro ")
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