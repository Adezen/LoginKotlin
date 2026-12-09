package com.paycraft.datos

import com.paycraft.modelo.CredencialesIncorrectasException
import com.paycraft.modelo.Rol
import com.paycraft.modelo.ServidorNoDisponibleException
import com.paycraft.modelo.Usuario
import kotlinx.coroutines.delay

/**
 * Repositorio falso para probar el login sin servidor.
 * - admin / admin1234 -> entra como ADMIN
 * - cajero1 / cajero1234 -> entra como CAJERO
 * - usuario "offline" -> simula el servidor apagado
 */
class FakeAuthRepository : AuthRepository {

    override suspend fun login(usuario: String, contrasena: String): Result<Usuario> {
        delay(600)
        return when {
            usuario == "offline" -> Result.failure(ServidorNoDisponibleException())
            usuario == "admin" && contrasena == "admin1234" ->
                Result.success(Usuario(1, "admin", "Administrador", Rol.ADMIN))
            usuario == "cajero1" && contrasena == "cajero1234" ->
                Result.success(Usuario(2, "cajero1", "Cajero 1", Rol.CAJERO))
            else -> Result.failure(CredencialesIncorrectasException())
        }
    }
}