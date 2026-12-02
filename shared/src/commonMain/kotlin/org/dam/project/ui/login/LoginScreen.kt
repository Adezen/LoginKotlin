package org.dam.project.ui.login


import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import org.dam.project.ui.login.LoginViewModel


@Composable
fun LoginScreen(vm: LoginViewModel, onLoginOK: (String) -> Unit){

    val estado by vm.estado.collectAsState()

    LaunchedEffect(estado.usuarioLogueado) {
        estado.usuarioLogueado?.let{ onLoginOK(it) }
    }

    //Elementos que vamos a pintar en la pantalla
    Column(
        modifier = Modifier.fillMaxSize().padding(32.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Text("Iniciar sesión", style = MaterialTheme.typography.headlineMedium)

        OutlinedTextField(
            value = estado.usuario,
            onValueChange = vm::onUsuarioChange,
            label = { Text("Usuario: ") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = estado.password,
            onValueChange = vm::onPasswordChange,
            label = { Text("Contraseña: ") },
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth()
        )

        estado.error?.let { Text(it, color = MaterialTheme.colorScheme.error) }

        Button(
            onClick = vm::login,
            enabled = estado.puedeEntrar,
            modifier = Modifier.fillMaxWidth()
        ){
            if ( estado.cargando ) CircularProgressIndicator() else Text("Entrar")
        }


    }



}
