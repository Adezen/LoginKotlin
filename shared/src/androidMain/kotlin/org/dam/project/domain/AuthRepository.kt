


interface AuthRepository {
    suspend fun login(usuario: String, contraseña: String): ResultadoLogin
}