package org.dam.project.ui.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.dam.project.domain.AuthRepository
import org.dam.project.domain.ErrorLogin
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

        _estado.update { it.copy(cargando = true, error = null) }
        viewModelScope.launch {
            val resultado = try {
                repo.login(actual.usuario, actual.password)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                // Si el repositorio falla, la pantalla no se queda cargando
                ResultadoLogin.Error(ErrorLogin.INESPERADO)
            }
            when (resultado) {
                is ResultadoLogin.Ok -> _estado.update { it.copy(cargando = false, usuarioLogueado = resultado.nombre) }
                is ResultadoLogin.Error -> _estado.update {
                    it.copy(
                        cargando = false,
                        error = resultado.tipo,
                        // Solo se borra la contraseña si estaba mal
                        password = if (resultado.tipo == ErrorLogin.CREDENCIALES_INCORRECTAS) "" else it.password
                    )
                }
            }
        }
    }



}
