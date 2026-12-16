package com.paycraft.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.paycraft.datos.AuthRepository
import com.paycraft.modelo.CredencialesIncorrectasException
import com.paycraft.sesion.SesionUsuario
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

enum class LoginError { CREDENCIALES_INCORRECTAS, SERVIDOR_NO_DISPONIBLE }

data class LoginUiState(
    val usuario: String = "",
    val contrasena: String = "",
    val cargando: Boolean = false,
    val error: LoginError? = null
) {
    val puedeEnviar: Boolean
        get() = usuario.isNotBlank() && contrasena.isNotBlank() && !cargando
}

class LoginViewModel(
    private val repositorio: AuthRepository,
    private val sesion: SesionUsuario
) : ViewModel() {

    private val _estado = MutableStateFlow(LoginUiState())
    val estado: StateFlow<LoginUiState> = _estado.asStateFlow()

    fun onUsuarioCambiado(valor: String) {
        _estado.update { it.copy(usuario = valor, error = null) }
    }

    fun onContrasenaCambiada(valor: String) {
        _estado.update { it.copy(contrasena = valor, error = null) }
    }

    fun onEntrarPulsado() {
        val actual = _estado.value
        if (!actual.puedeEnviar) return

        _estado.update { it.copy(cargando = true, error = null) }
        viewModelScope.launch {
            repositorio.login(actual.usuario.trim(), actual.contrasena)
                .onSuccess { usuario ->
                    _estado.update { it.copy(cargando = false, contrasena = "") }
                    sesion.iniciar(usuario)
                }
                .onFailure { fallo ->
                    val error = if (fallo is CredencialesIncorrectasException) {
                        LoginError.CREDENCIALES_INCORRECTAS
                    } else {
                        LoginError.SERVIDOR_NO_DISPONIBLE
                    }
                    _estado.update { it.copy(cargando = false, error = error) }
                }
        }
    }
}