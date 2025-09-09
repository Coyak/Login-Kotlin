import kotlinx.coroutines.delay

object Autenticacion {
    suspend fun autenticarUsuario(usuario: String, contrasena: String): ResultadoLogin {
        delay(5000) // simula red
        return if (usuario == "admin" && contrasena == "1234") {
            ResultadoLogin.Exito(
                Usuario("admin", "admin@empresa.com")
            )
        } else {
            ResultadoLogin.Error("Credenciales incorrectas")
        }
    }
}
