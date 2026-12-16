package org.dam.project.ui.login

import org.dam.project.domain.ErrorLogin

data class LoginUiState(
    val usuario: String = "",
    val password: String = "",
    val cargando: Boolean = false,
    val error: ErrorLogin? = null,
    val usuarioLogueado: String? = null
){
    val puedeEntrar: Boolean
        get() = usuario.isNotBlank() && password.isNotBlank() && !cargando
}
