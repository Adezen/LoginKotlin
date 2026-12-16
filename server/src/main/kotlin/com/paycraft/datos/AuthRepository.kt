package com.paycraft.datos

import com.paycraft.modelo.Usuario

interface AuthRepository {
    suspend fun login(usuario: String, contrasena: String): Result<Usuario>
}