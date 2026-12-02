package org.dam.project.data

import kotlinx.coroutines.delay
import org.dam.project.domain.AuthRepository
import org.dam.project.domain.ResultadoLogin


class AuthRepositoryFalso : AuthRepository{
    override suspend fun login(usuario: String, password: String) : ResultadoLogin {
        delay(800)
        val encontrado = UsuariosPrueba.lista.find{
            it.usuario == usuario && it.password == password
        }
        return if (encontrado != null) ResultadoLogin.Ok(encontrado.nombre)
            else ResultadoLogin.Error("Usuario o contraseña incorrectos")
    }
}
