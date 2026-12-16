package com.paycraft.datos

import com.paycraft.modelo.CredencialesIncorrectasException
import com.paycraft.modelo.LoginRequest
import com.paycraft.modelo.ServidorNoDisponibleException
import com.paycraft.modelo.Usuario
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.engine.cio.CIO
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.HttpStatusCode
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.CancellationException

class ApiAuthRepository(private val urlBase: String) : AuthRepository {

    private val cliente = HttpClient(CIO) {
        install(ContentNegotiation) { json() }
        install(HttpTimeout) {
            requestTimeoutMillis = 5_000
            connectTimeoutMillis = 3_000
        }
    }

    override suspend fun login(usuario: String, contrasena: String): Result<Usuario> =
        try {
            val respuesta = cliente.post("$urlBase/api/login") {
                contentType(ContentType.Application.Json)
                setBody(LoginRequest(usuario, contrasena))
            }
            when (respuesta.status) {
                HttpStatusCode.OK -> Result.success(respuesta.body<Usuario>())
                HttpStatusCode.Unauthorized -> Result.failure(CredencialesIncorrectasException())
                else -> Result.failure(ServidorNoDisponibleException())
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Result.failure(ServidorNoDisponibleException())
        }
}