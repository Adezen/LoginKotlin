


data class UsuarioPrueba(
    val usuario: String,
    val contraseña: String,
    val nombre: String,
    val apellidos: String
)

object UsuariosPrueba{
    val lista = listOf(
        UsuarioPrueba(admin,abc123.,nombre1,apellido1),
        UsuarioPrueba(user1,abc123.,nombre2,apellido2),
        UsuarioPrueba(user2,abc123.,nombre3,apellido3)
    )
}