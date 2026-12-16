package org.dam.project.server

import kotlinx.serialization.Serializable

// @Serializable = Ktor puede convertir esta clase a JSON y desde JSON.

// Lo que la app nos ENVÍA al hacer login. En JSON se ve así:
//   { "usuario": "admin", "password": "1234" }
@Serializable
data class LoginPeticion(val usuario: String, val password: String)

// Lo que el servidor RESPONDE a la app. Por ejemplo:
//   { "ok": true,  "nombre": "admin" }
//   { "ok": false, "mensaje": "Usuario o contraseña incorrectos" }
@Serializable
data class LoginRespuesta(
    val ok: Boolean,
    val nombre: String? = null,   // ? = puede ser null (vacío)
    val mensaje: String? = null,
    val usuarioId: Int? = null,
    val rol: String? = null
)

// Una fila de la tabla "usuarios" (solo las columnas que necesitamos)
data class Usuario(
    val id: Int,
    val nombre: String,
    val passwordHash: String,
    val rol: Rol? = null
)
