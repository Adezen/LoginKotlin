package org.dam.project.ui.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.dam.project.domain.AuthRepository
import org.dam.project.domain.ResultadoLogin

class LoginViewModel(private val repo: AuthRepository) : ViewModel() {

    private val _estado = MutableStateFlow(LoginUiState())
    val estado: StateFlow<LoginUiState> = _estado.asStateFlow()

    //Cuando el usuario escribe un campo, tenemos que actualizar UiState
    fun onUsuarioChange(texto: String){
        _estado.update{ it.copy(usuario = texto, error = null) }
    }

    fun onPasswordChange(texto: String){
        _estado.update{ it.copy(password = texto, error = null) }
    }

    fun login() {
        val actual = _estado.value
        if(!actual.puedeEntrar) return

        _estado.update { it.copy(cargando = true) }
        viewModelScope.launch {
            val resultado = repo.login(actual.usuario, actual.password)
            when (resultado) {
                is ResultadoLogin.Ok -> _estado.update { it.copy(cargando = false, usuarioLogueado = resultado.nombre) }
                is ResultadoLogin.Error -> _estado.update { it.copy(cargando = false, error = resultado.mensaje) }
            }
        }
    }



}
