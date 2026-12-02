package org.dam.project

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import org.dam.project.data.AuthRepositoryFalso
import org.dam.project.ui.login.LoginViewModel
import org.dam.project.ui.login.LoginScreen

@Composable
fun App() {
    // Aplica el tema de Material 3 (colores, tipografía y formas) a todo lo que hay dentro
    MaterialTheme {

        // Variable de estado que guarda quién ha entrado:
        //  - null al principio (nadie ha iniciado sesión)
        //  - mutableStateOf: cuando cambia, Compose redibuja esta pantalla
        //  - remember: conserva el valor entre redibujados (sin él volvería a null)
        //  - by: permite escribir "usuarioLogueado" en vez de "usuarioLogueado.value"
        var usuarioLogueado by remember { mutableStateOf<String?>(null) }

        // Si todavía no ha entrado nadie, se muestra el login
        if (usuarioLogueado == null) {

            // Crea el ViewModel UNA sola vez y le pasa el repositorio de prueba
            // (admin / 1234). remember evita que se cree uno nuevo en cada redibujado.
            val viewModel = remember { LoginViewModel(AuthRepositoryFalso()) }

            // Muestra la pantalla de login.
            // La lambda final es onLoginOk: cuando el login va bien, LoginScreen la llama
            // con el nombre del usuario ("it") y lo guardamos en usuarioLogueado.
            // Al cambiar el estado, App se redibuja y entra en el else.
            LoginScreen(viewModel) { usuarioLogueado = it }

        } else {
            // Ya ha entrado alguien: se muestra la bienvenida con su nombre.
            // $usuarioLogueado mete el valor de la variable dentro del texto.
            Text("¡Bienvenido, $usuarioLogueado!")
        }
    }
}
