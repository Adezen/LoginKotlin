package com.paycraft.modelo

import kotlinx.serialization.Serializable

@Serializable
enum class Rol { ADMIN, CAJERO }

@Serializable
data class LoginRequest(val usuario: String, val contrasena: String)

@Serializable
data class Usuario(val id: Int, val usuario: String, val nombre: String, val rol: Rol)

class CredencialesIncorrectasException : Exception("Credenciales incorrectas")

class ServidorNoDisponibleException : Exception("Servidor no disponible")