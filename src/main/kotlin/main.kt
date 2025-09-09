import kotlinx.coroutines.runBlocking

fun main() = runBlocking {
    // Caso 1: credenciales correctas
    println("Estado: Autenticando...")
    val Usuario1 = Autenticacion.autenticarUsuario("admin", "1234")

    when (Usuario1) {
        is ResultadoLogin.Exito -> {
            Usuario1.perfil.let { perfil ->
                println("Login exitoso ✅")
                println("Usuario: ${perfil.nombreUsuario}")
                println("Email: ${perfil.email}")
            }
        }
        is ResultadoLogin.Error -> println("Login fallido ❌: ${Usuario1.mensaje}")
        ResultadoLogin.Autenticando -> println("Sigue autenticando...")
    }

    // Caso 2: credenciales incorrectas
    println("\nUsuario 2")
    println("\nEstado: Autenticando...")
    val Usuario2 = Autenticacion.autenticarUsuario("usuario", "0000")

    when (Usuario2) {
        is ResultadoLogin.Exito -> {
            Usuario2.perfil.let { perfil ->
                println("Login exitoso ✅")
                println("Usuario: ${perfil.nombreUsuario}")
                println("Email: ${perfil.email}")
            }
        }
        is ResultadoLogin.Error -> println("Login fallido ❌: ${Usuario2.mensaje}")
        ResultadoLogin.Autenticando -> println("Sigue autenticando...")
    }
}
