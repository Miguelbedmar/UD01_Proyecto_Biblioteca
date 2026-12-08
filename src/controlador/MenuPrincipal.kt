package controlador
import formateoMenuPrincipalContacto
import  ROJO
import  RESET
import java.util.Scanner
import java.util.Locale
import showMessage
import modelo.Libro
import modelo.Usuario
import modelo.Prestamo

val sc: Scanner = Scanner(System.`in`).useLocale(Locale.US)
val gestor = GestorListaLibro()
val libros = mutableListOf<Libro>()
val usuarios = mutableListOf<Usuario>()
val prestamos = mutableListOf<Prestamo>()
fun menuPrincipal() {
    var salir = false
    val ancho = 48 // Ancho predeterminado para rellenar con <==>

    do {
        try {
            println(" SISTEMA DE BIBLIOTECA".formateoMenuPrincipalContacto(ancho))
            println("0. Salir".formateoMenuPrincipalContacto(ancho))
            println("1. Registrar Libro".formateoMenuPrincipalContacto(ancho))
            println("2. Registrar usuario".formateoMenuPrincipalContacto(ancho))
            println("3. Listar libros".formateoMenuPrincipalContacto(ancho))
            println("4. Listar usuarios".formateoMenuPrincipalContacto(ancho))
            println("5. Realizar Prestamos".formateoMenuPrincipalContacto(ancho))
            println("6. Devolver Libro".formateoMenuPrincipalContacto(ancho))
            println("7. Consultar prestamos libros".formateoMenuPrincipalContacto(ancho))
            println("8. Buscar Libros".formateoMenuPrincipalContacto(ancho))
            println("Seleccione una opción".formateoMenuPrincipalContacto(ancho))
            if (!sc.hasNextInt()) {
                sc.next()
                println("${ROJO}Error: La opción seleccionada no está disponible$RESET")
                continue // salto de linea
            }
            val opcion = sc.nextInt()
            when (opcion) {
                1 ->gestor.registrarLibro(libros)
                2 ->gestor.registrarUsuario(usuarios)
                3 -> gestor.listarLibros(libros)
                4 -> gestor.listarUsuarios(usuarios)
                5 ->gestor.realizarPrestamo(libros, usuarios, prestamos)
                6 -> gestor.devolverLibro(libros, prestamos)
                7-> gestor.consultarPrestamosActivos(libros, usuarios, prestamos)
                8-> gestor.buscarLibro(libros)
                0 -> {
                    salir = true
                    println("Hasta luego")
                    println("Has salido del programa....")
                }

                else -> println("Opción introducida no disponible.")


            }


        } catch (ex: IllegalArgumentException) {
            showMessage("Error! Valor inválido detectado " )
        } catch (e: NoSuchElementException) {
            showMessage("ERROR! Has salido fuera del fichero")
            salir = true
        }
    } while (!salir)
}


