package org.dam.project.domain


interface AuthRepository {
    suspend fun login(usuario: String, password: String) : ResultadoLogin
}
