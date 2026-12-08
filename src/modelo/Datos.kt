package modelo
/**Importamos los colores personalizados del anterior proyecto y los reutilizamos como una libreria*/
import  RESET
import  ROJO
import java.time.LocalDate
import java.time.LocalTime


data class Libro(
    val id: Int = nextIdLibro++ ,
    val titulo: String,
    val autor: String,
    var disponible: Boolean = true
) {

    init {/**Bloque init de la data class Alumno donde es el propio alumno quien realiza las comprobaciones
    de  si el nombre no está vacio , apellido y nota se encuentra en un intervalo **/
        require(titulo.isNotBlank()) { "${ROJO} El titulo no puede estar vacio $RESET" }
        require(autor.isNotBlank()) { "${ROJO} El autor no puede estar vacio $RESET" }
    }

    companion object {
        private  var nextIdLibro =1
    }

}

data class Usuario(
    val id: Int = nextIdUsuario++,
    val nombre: String,
    val apellidos: String
) {
    init {
        require(nombre.isNotBlank()){"${ROJO} el nombre no puede estar vacio $RESET"}
        require(apellidos.isNotBlank()){"${ROJO} el apellido no puede estar vacio $RESET"}

    }
    companion object {    /** Constructos que permite definir propiedades  nivel de clase y funciones  */

    private  var nextIdUsuario =1

    }
}

data class Prestamo(
    val idLibro: Int,
    val idUsuario: Int,
    val fechaPrestamo: String = LocalDate.now().toString(),
    var devuelto: Boolean = false
){
}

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