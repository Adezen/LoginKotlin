package org.dam.project.ui.login

data class LoginUiState(
    val usuario: String = "",
    val password: String = "",
    val cargando: Boolean = false,
    val error: String? = null,
    val usuarioLogueado: String? = null
){
    val puedeEntrar: Boolean
        get() = usuario.isNotBlank() && password.isNotBlank() && !cargando
}
