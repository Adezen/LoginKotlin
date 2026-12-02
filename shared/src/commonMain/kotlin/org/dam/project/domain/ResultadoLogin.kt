package org.dam.project.domain

sealed interface ResultadoLogin {
    data class Ok(val nombre: String) : ResultadoLogin
    data class Error(val mensaje: String): ResultadoLogin
}
