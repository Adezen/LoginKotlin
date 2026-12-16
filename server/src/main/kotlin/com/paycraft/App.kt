package com.paycraft

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.paycraft.datos.ApiAuthRepository
import com.paycraft.datos.AuthRepository
import com.paycraft.datos.FakeAuthRepository
import com.paycraft.login.LoginScreen
import com.paycraft.login.LoginViewModel
import com.paycraft.sesion.SesionUsuario

// Ponlo a false cuando el servidor real esté levantado.
const val USAR_REPOSITORIO_FALSO = true

// En el emulador de Android el PC es 10.0.2.2; en escritorio, localhost.
const val URL_SERVIDOR = "http://localhost:8080"

@Composable
fun App() {
    val repositorio: AuthRepository = remember {
        if (USAR_REPOSITORIO_FALSO) FakeAuthRepository() else ApiAuthRepository(URL_SERVIDOR)
    }
    val sesion = remember { SesionUsuario() }
    val usuario by sesion.usuario.collectAsState()

    MaterialTheme {
        val actual = usuario
        if (actual == null) {
            val loginViewModel = viewModel { LoginViewModel(repositorio, sesion) }
            LoginScreen(loginViewModel)
        } else {
            // Pantalla provisional hasta que exista la principal del TPV.
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("Bienvenido, ${actual.nombre} (${actual.rol})")
            }
        }
    }
}