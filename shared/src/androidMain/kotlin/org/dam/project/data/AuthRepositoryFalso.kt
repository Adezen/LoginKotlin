


class AuthRepositoryFalso : AuthRepository{
    override suspend fun login(usuario:String,contraseña:String): ResultadoLogin {
        delay(800)
        val encontrado = UsuariosPrueba.lista.find{
            it.usuario == usuario && it.contraseña == contraseña
        }
        return if (encontrado != null) ResultadoLogin.Ok(encontraso.nombre)
            else ResultadoLogin.Error("Usuario o contraseña equivocados")
    }
}