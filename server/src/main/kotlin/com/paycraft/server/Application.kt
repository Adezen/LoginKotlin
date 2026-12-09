package com.paycraft.server

import io.ktor.http.HttpStatusCode
import io.ktor.serialization.kotlinx.json.json
import io.ktor.server.application.Application
import io.ktor.server.application.call
import io.ktor.server.application.install
import io.ktor.server.engine.embeddedServer
import io.ktor.server.netty.Netty
import io.ktor.server.plugins.contentnegotiation.ContentNegotiation
import io.ktor.server.request.receive
import io.ktor.server.response.respond
import io.ktor.server.routing.post
import io.ktor.server.routing.routing
import kotlinx.serialization.Serializable
import java.security.MessageDigest

@Serializable
enum class Rol { ADMIN, CAJERO }

@Serializable
data class LoginRequest(val usuario: String, val contrasena: String)

@Serializable
data class Usuario(val id: Int, val usuario: String, val nombre: String, val rol: Rol)

// Provisional: HT-09 lo sustituirá por la tabla de usuarios real con hash de contraseña.
private data class UsuarioRegistrado(val usuario: Usuario, val hashContrasena: String)

private fun sha256(texto: String): String =
    MessageDigest.getInstance("SHA-256")
        .digest(texto.toByteArray())
        .joinToString("") { "%02x".format(it) }

private val usuarios = listOf(
    UsuarioRegistrado(Usuario(1, "admin", "Administrador", Rol.ADMIN), sha256("admin1234")),
    UsuarioRegistrado(Usuario(2, "cajero1", "Cajero 1", Rol.CAJERO), sha256("cajero1234"))
)

fun main() {
    embeddedServer(Netty, port = 8080, host = "0.0.0.0", module = Application::module)
        .start(wait = true)
}

fun Application.module() {
    install(ContentNegotiation) { json() }

    routing {
        post("/api/login") {
            val peticion = call.receive<LoginRequest>()
            val encontrado = usuarios.firstOrNull {
                it.usuario.usuario == peticion.usuario &&
                        it.hashContrasena == sha256(peticion.contrasena)
            }
            if (encontrado == null) {
                call.respond(HttpStatusCode.Unauthorized)
            } else {
                call.respond(HttpStatusCode.OK, encontrado.usuario)
            }
        }
    }
}