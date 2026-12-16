package org.dam.project.data

import kotlinx.coroutines.delay
import org.dam.project.domain.AuthRepository
import org.dam.project.domain.ErrorLogin
import org.dam.project.domain.ResultadoLogin


class AuthRepositoryFalso : AuthRepository{
    override suspend fun login(usuario: String, password: String) : ResultadoLogin {
        delay(800)
        // Usuarios especiales para enseñar los errores sin servidor
        if (usuario == "offline") return ResultadoLogin.Error(ErrorLogin.SERVIDOR_NO_DISPONIBLE)
        if (usuario == "sinbd") return ResultadoLogin.Error(ErrorLogin.BASE_DE_DATOS_CAIDA)
        val encontrado = UsuariosPrueba.lista.find{
            it.usuario == usuario && it.password == password
        }
        return if (encontrado != null) ResultadoLogin.Ok(encontrado.nombre)
            else ResultadoLogin.Error(ErrorLogin.CREDENCIALES_INCORRECTAS)
    }
}
