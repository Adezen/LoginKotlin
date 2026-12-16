package org.dam.project.server

import io.ktor.http.HttpStatusCode
import io.ktor.serialization.JsonConvertException
import io.ktor.serialization.kotlinx.json.json
import io.ktor.server.application.Application
import io.ktor.server.application.install
import io.ktor.server.engine.embeddedServer
import io.ktor.server.netty.Netty
import io.ktor.server.plugins.BadRequestException
import io.ktor.server.plugins.contentnegotiation.ContentNegotiation
import io.ktor.server.request.receive
import io.ktor.server.response.respond
import io.ktor.server.response.respondText
import io.ktor.server.routing.get
import io.ktor.server.routing.post
import io.ktor.server.routing.routing
import java.sql.SQLException

const val PUERTO = 8081

fun main() {
    embeddedServer(Netty, port = PUERTO) {
        configurarRutas()
    }.start(wait = true)
}

fun Application.configurarRutas(
    autenticacion: AutenticacionServicio = AutenticacionServicio()
) {
    install(ContentNegotiation) { json() }

    routing {
        get("/") { call.respondText("Servidor funcionando") }

        for (ruta in listOf("/api/login", "/login")) {
            post(ruta) {
                val peticion = try {
                    call.receive<LoginPeticion>()
                } catch (_: BadRequestException) {
                    call.respond(
                        HttpStatusCode.BadRequest,
                        LoginRespuesta(ok = false, mensaje = "Solicitud de login no válida")
                    )
                    return@post
                } catch (_: JsonConvertException) {
                    call.respond(
                        HttpStatusCode.BadRequest,
                        LoginRespuesta(ok = false, mensaje = "Solicitud de login no válida")
                    )
                    return@post
                } catch (_: IllegalStateException) {
                    call.respond(
                        HttpStatusCode.BadRequest,
                        LoginRespuesta(ok = false, mensaje = "Solicitud de login no válida")
                    )
                    return@post
                }

                val resultado = try {
                    autenticacion.iniciarSesion(peticion.usuario, peticion.password)
                } catch (_: SQLException) {
                    call.respond(
                        HttpStatusCode.ServiceUnavailable,
                        LoginRespuesta(ok = false, mensaje = "Base de datos no disponible")
                    )
                    return@post
                }

                when (resultado) {
                    is ResultadoAutenticacion.Aceptado -> {
                        val usuario = resultado.usuario
                        call.respond(
                            LoginRespuesta(
                                ok = true,
                                nombre = usuario.nombre,
                                usuarioId = usuario.id,
                                rol = usuario.rol?.nombre
                            )
                        )
                    }
                    ResultadoAutenticacion.Rechazado -> {
                        call.respond(
                            HttpStatusCode.Unauthorized,
                            LoginRespuesta(ok = false, mensaje = "Usuario o contraseña incorrectos")
                        )
                    }
                }
            }
        }
    }
}
