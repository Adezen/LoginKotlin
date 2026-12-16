package org.dam.project.server

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs

class AutenticacionServicioTest {
    private val rol = Rol(10, "rol_de_prueba")
    private val hash = PasswordHasher.generar("clavecorrecta")
    private val usuario = Usuario(1, "ana", hash, rol)

    private fun servicio(usuarioGuardado: Usuario? = usuario): AutenticacionServicio {
        val repositorio = object : RepositorioUsuarios {
            override fun buscarPorNombre(nombre: String): Usuario? {
                return usuarioGuardado?.takeIf { it.nombre == nombre }
            }
        }
        return AutenticacionServicio(repositorio)
    }

    @Test
    fun permiteUsuarioConClaveYRolCorrectos() {
        val resultado = servicio().iniciarSesion(" ana ", "clavecorrecta")
        val aceptado = assertIs<ResultadoAutenticacion.Aceptado>(resultado)
        assertEquals("ana", aceptado.usuario.nombre)
        assertEquals("rol_de_prueba", aceptado.usuario.rol?.nombre)
    }

    @Test
    fun rechazaContrasenaIncorrecta() {
        assertIs<ResultadoAutenticacion.Rechazado>(servicio().iniciarSesion("ana", "incorrecta"))
    }

    @Test
    fun rechazaUsuarioInexistente() {
        assertIs<ResultadoAutenticacion.Rechazado>(servicio(null).iniciarSesion("ana", "clavecorrecta"))
    }

    @Test
    fun rechazaUsuarioSinRol() {
        assertIs<ResultadoAutenticacion.Rechazado>(
            servicio(usuario.copy(rol = null)).iniciarSesion("ana", "clavecorrecta")
        )
    }

    @Test
    fun rechazaCamposVacios() {
        assertIs<ResultadoAutenticacion.Rechazado>(servicio().iniciarSesion(" ", "clavecorrecta"))
        assertIs<ResultadoAutenticacion.Rechazado>(servicio().iniciarSesion("ana", ""))
    }
}
