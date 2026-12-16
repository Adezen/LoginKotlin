package org.dam.project.domain

// Tipos de fallo que puede devolver un login.
// El repositorio dice QUÉ ha pasado; el texto que se muestra lo decide la pantalla.
enum class ErrorLogin {
    CREDENCIALES_INCORRECTAS, // el servidor responde 401
    SERVIDOR_NO_DISPONIBLE,   // apagado, sin red o tiempo de espera agotado
    BASE_DE_DATOS_CAIDA,      // el servidor responde 503
    INESPERADO                // cualquier otra cosa
}

sealed interface ResultadoLogin {
    data class Ok(val nombre: String) : ResultadoLogin
    data class Error(val tipo: ErrorLogin) : ResultadoLogin
}
