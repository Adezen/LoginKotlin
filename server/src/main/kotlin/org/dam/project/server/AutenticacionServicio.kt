package org.dam.project.server

sealed interface ResultadoAutenticacion {
    data class Aceptado(val usuario: Usuario) : ResultadoAutenticacion
    data object Rechazado : ResultadoAutenticacion
}

class AutenticacionServicio(
    private val repositorio: RepositorioUsuarios = UsuarioDao,
    private val verificarPassword: (String, String) -> Boolean = PasswordHasher::verificar
) {
    fun iniciarSesion(nombre: String, password: String): ResultadoAutenticacion {
        val nombreLimpio = nombre.trim()
        if (nombreLimpio.isEmpty() || nombreLimpio.length > 100) return ResultadoAutenticacion.Rechazado
        if (password.isEmpty() || password.length > 1024) return ResultadoAutenticacion.Rechazado

        val usuario = repositorio.buscarPorNombre(nombreLimpio) ?: return ResultadoAutenticacion.Rechazado
        if (usuario.rol == null) return ResultadoAutenticacion.Rechazado

        return if (verificarPassword(password, usuario.passwordHash)) {
            ResultadoAutenticacion.Aceptado(usuario)
        } else {
            ResultadoAutenticacion.Rechazado
        }
    }
}
