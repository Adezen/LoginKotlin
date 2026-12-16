package org.dam.project.server

import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.statement.bodyAsText
import io.ktor.http.ContentType
import io.ktor.http.HttpStatusCode
import io.ktor.http.contentType
import io.ktor.server.testing.testApplication
import kotlin.test.Test
import kotlin.test.assertContains
import kotlin.test.assertEquals

class LoginRutasTest {
    private val usuario = Usuario(5, "ana", "hash-test", Rol(2, "rol_de_prueba"))
    private val repositorio = object : RepositorioUsuarios {
        override fun buscarPorNombre(nombre: String): Usuario? = usuario.takeIf { it.nombre == nombre }
    }
    private val autenticacion = AutenticacionServicio(repositorio) { password, _ -> password == "clavecorrecta" }

    @Test
    fun endpointRespondeRolEnLoginCorrecto() = testApplication {
        application { configurarRutas(autenticacion) }
        val respuesta = client.post("/api/login") {
            contentType(ContentType.Application.Json)
            setBody("""{"usuario":"ana","password":"clavecorrecta"}""")
        }
        assertEquals(HttpStatusCode.OK, respuesta.status)
        assertContains(respuesta.bodyAsText(), "\"rol_de_prueba\"")
        assertContains(respuesta.bodyAsText(), "\"usuarioId\":5")
    }

    @Test
    fun endpointRechazaContrasenaIncorrecta() = testApplication {
        application { configurarRutas(autenticacion) }
        val respuesta = client.post("/api/login") {
            contentType(ContentType.Application.Json)
            setBody("""{"usuario":"ana","password":"otra"}""")
        }
        assertEquals(HttpStatusCode.Unauthorized, respuesta.status)
    }

    @Test
    fun endpointRechazaJsonInvalido() = testApplication {
        application { configurarRutas(autenticacion) }
        val respuesta = client.post("/api/login") {
            contentType(ContentType.Application.Json)
            setBody("no es json")
        }
        assertEquals(HttpStatusCode.BadRequest, respuesta.status)
    }
}
