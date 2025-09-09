sealed class ResultadoLogin {
    data class Exito(val perfil: Usuario) : ResultadoLogin()
    data class Error(val mensaje: String) : ResultadoLogin()
    data object Autenticando : ResultadoLogin()
}
