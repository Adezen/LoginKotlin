package org.dam.project.server

import io.ktor.http.HttpStatusCode
import io.ktor.serialization.kotlinx.json.json
import io.ktor.server.application.install
import io.ktor.server.engine.embeddedServer
import io.ktor.server.netty.Netty
import io.ktor.server.plugins.contentnegotiation.ContentNegotiation
import io.ktor.server.request.receive
import io.ktor.server.response.respond
import io.ktor.server.response.respondText
import io.ktor.server.routing.get
import io.ktor.server.routing.post
import io.ktor.server.routing.routing
import java.sql.SQLException

// Puerto donde escucha el servidor.
// OJO: el 8080 ya lo usa Adminer (la web para ver MySQL), por eso usamos el 8081.
const val PUERTO = 8081

fun main() {
    // Si la tabla está vacía, metemos unos usuarios de prueba (contraseña: 1234)
    crearUsuariosDePrueba()

    // Arrancamos el servidor web
    embeddedServer(Netty, port = PUERTO) {

        // Le decimos a Ktor que hablamos en JSON
        install(ContentNegotiation) { json() }

        // Las "rutas": qué hace el servidor según la dirección que le pidan
        routing {

            // GET http://localhost:8081/
            // Sirve para comprobar desde el navegador que el servidor está vivo
            get("/") {
                call.respondText("Servidor funcionando")
            }

            // POST http://localhost:8081/login
            // La app manda usuario y contraseña; respondemos si son correctos
            post("/login") {
                // 1. Leemos el JSON que nos llega y lo convertimos a LoginPeticion
                val peticion = call.receive<LoginPeticion>()

                // 2. Preguntamos a la base de datos.
                //    Si MySQL está caído salta una SQLException: respondemos 503
                //    ("servicio no disponible") y la app pasa a modo sin conexión.
                val usuario = try {
                    UsuarioDao.comprobarLogin(peticion.usuario, peticion.password)
                } catch (e: SQLException) {
                    println("No se puede conectar con MySQL: ${e.message}")
                    call.respond(
                        HttpStatusCode.ServiceUnavailable,
                        LoginRespuesta(ok = false, mensaje = "Base de datos no disponible")
                    )
                    return@post // salimos de esta ruta, ya hemos respondido
                }

                // 3. Respondemos a la app
                if (usuario != null) {
                    call.respond(LoginRespuesta(ok = true, nombre = usuario.nombre))
                } else {
                    // 401 = "no autorizado"
                    call.respond(
                        HttpStatusCode.Unauthorized,
                        LoginRespuesta(ok = false, mensaje = "Usuario o contraseña incorrectos")
                    )
                }
            }
        }
    }.start(wait = true) // wait = true: el programa se queda esperando peticiones
}

// Crea usuarios de prueba solo la primera vez (cuando la tabla está vacía)
fun crearUsuariosDePrueba() {
    if (UsuarioDao.contar() == 0) {
        UsuarioDao.crear("admin", "1234")
        UsuarioDao.crear("camarero1", "1234")
        UsuarioDao.crear("camarero2", "1234")
        println("Usuarios de prueba creados: admin, camarero1, camarero2 (contraseña 1234)")
    }
}
