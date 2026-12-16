package org.dam.project.ui.login

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.dam.project.domain.ErrorLogin
import org.dam.project.resources.Res
import org.dam.project.resources.logo_paycraft
import org.jetbrains.compose.resources.painterResource

// Colores y medidas tomados del prototipo de Figma
private val FondoPantalla = Color(0xFFDBEAFE)
private val AzulPrincipal = Color(0xFF1D4ED8)
private val BordeCampo = Color(0xFF1440BB)
private val BordeBoton = Color(0xFF0F294A)
private val TextoPlaceholder = Color(0xFFD9D9D9)
private val ColorError = Color(0xFFB91C1C)

private val AnchoFormulario = 256.dp
private val AltoFila = 50.dp
private val AnchoEtiqueta = 72.dp
private val SeparacionEtiquetaCampo = 7.dp


@Composable
fun LoginScreen(vm: LoginViewModel, onLoginOK: (String) -> Unit) {

    val estado by vm.estado.collectAsState()

    LaunchedEffect(estado.usuarioLogueado) {
        estado.usuarioLogueado?.let { onLoginOK(it) }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(FondoPantalla)
            .safeDrawingPadding(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .verticalScroll(rememberScrollState())
                .padding(vertical = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Image(
                painter = painterResource(Res.drawable.logo_paycraft),
                contentDescription = "Paycraft",
                contentScale = ContentScale.Fit,
                modifier = Modifier.size(width = 266.dp, height = 58.dp)
            )

            Spacer(Modifier.height(89.dp))

            // Fila: Usuario
            Row(
                modifier = Modifier.width(AnchoFormulario),
                verticalAlignment = Alignment.CenterVertically
            ) {
                EtiquetaCampo("Usuario")
                Spacer(Modifier.width(SeparacionEtiquetaCampo))
                CampoAzul(
                    valor = estado.usuario,
                    onCambio = vm::onUsuarioChange,
                    placeholder = "Nombre Usuario",
                    habilitado = !estado.cargando,
                    opciones = KeyboardOptions(imeAction = ImeAction.Next),
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(Modifier.height(30.dp))

            // Fila: Contraseña
            Row(
                modifier = Modifier.width(AnchoFormulario),
                verticalAlignment = Alignment.CenterVertically
            ) {
                EtiquetaCampo("Contraseña")
                Spacer(Modifier.width(SeparacionEtiquetaCampo))
                CampoAzul(
                    valor = estado.password,
                    onCambio = vm::onPasswordChange,
                    placeholder = "Contraseña",
                    habilitado = !estado.cargando,
                    esPassword = true,
                    opciones = KeyboardOptions(
                        keyboardType = KeyboardType.Password,
                        imeAction = ImeAction.Done
                    ),
                    acciones = KeyboardActions(onDone = { vm.login() }),
                    modifier = Modifier.weight(1f)
                )
            }

            // Hueco de 51 dp entre la contraseña y el botón (como en Figma).
            // Si hay un error, se muestra aquí sin mover nada del diseño.
            Box(
                modifier = Modifier.width(AnchoFormulario).height(51.dp),
                contentAlignment = Alignment.Center
            ) {
                estado.error?.let {
                    Text(
                        text = mensajeDe(it),
                        color = ColorError,
                        fontSize = 13.sp,
                        textAlign = TextAlign.Center
                    )
                }
            }

            Button(
                onClick = vm::login,
                enabled = estado.puedeEntrar,
                shape = RoundedCornerShape(3.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = AzulPrincipal,
                    contentColor = Color.White,
                    disabledContainerColor = AzulPrincipal.copy(alpha = 0.5f),
                    disabledContentColor = Color.White.copy(alpha = 0.8f)
                ),
                border = BorderStroke(2.dp, BordeBoton),
                contentPadding = PaddingValues(0.dp),
                modifier = Modifier.size(width = 108.dp, height = 48.dp)
            ) {
                if (estado.cargando) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(20.dp),
                        color = Color.White,
                        strokeWidth = 2.dp
                    )
                } else {
                    Text("Login", fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                }
            }
        }
    }
}


/** Mensaje para cada error: qué ha pasado y qué puede hacer el cajero. */
private fun mensajeDe(error: ErrorLogin): String = when (error) {
    ErrorLogin.CREDENCIALES_INCORRECTAS -> "Usuario o contraseña incorrectos. Inténtalo de nuevo."
    ErrorLogin.SERVIDOR_NO_DISPONIBLE -> "No hay conexión con el servidor. Comprueba que está encendido."
    ErrorLogin.BASE_DE_DATOS_CAIDA -> "La base de datos no responde. Avisa al encargado."
    ErrorLogin.INESPERADO -> "Ha ocurrido un error. Vuelve a intentarlo."
}


/** Caja azul con el nombre del campo ("Usuario", "Contraseña"), a la izquierda de cada campo. */
@Composable
private fun EtiquetaCampo(texto: String) {
    val forma = RoundedCornerShape(8.dp)
    Box(
        modifier = Modifier
            .size(width = AnchoEtiqueta, height = AltoFila)
            .background(AzulPrincipal, forma)
            .border(1.dp, BordeCampo, forma),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = texto,
            color = Color.White,
            fontSize = 13.sp,
            fontWeight = FontWeight.SemiBold,
            maxLines = 1,
            softWrap = false
        )
    }
}


/** Campo de texto con el estilo del Figma: relleno azul, borde fino, texto blanco y placeholder gris claro. */
@Composable
private fun CampoAzul(
    valor: String,
    onCambio: (String) -> Unit,
    placeholder: String,
    modifier: Modifier = Modifier,
    habilitado: Boolean = true,
    esPassword: Boolean = false,
    opciones: KeyboardOptions = KeyboardOptions.Default,
    acciones: KeyboardActions = KeyboardActions.Default
) {
    val forma = RoundedCornerShape(8.dp)
    BasicTextField(
        value = valor,
        onValueChange = onCambio,
        enabled = habilitado,
        singleLine = true,
        textStyle = TextStyle(color = Color.White, fontSize = 13.sp),
        cursorBrush = SolidColor(Color.White),
        visualTransformation = if (esPassword) PasswordVisualTransformation() else VisualTransformation.None,
        keyboardOptions = opciones,
        keyboardActions = acciones,
        modifier = modifier
            .height(AltoFila)
            .background(AzulPrincipal, forma)
            .border(1.dp, BordeCampo, forma),
        decorationBox = { campoInterior ->
            Box(
                modifier = Modifier.fillMaxSize().padding(horizontal = 9.dp),
                contentAlignment = Alignment.CenterStart
            ) {
                if (valor.isEmpty()) {
                    Text(placeholder, color = TextoPlaceholder, fontSize = 13.sp)
                }
                campoInterior()
            }
        }
    )
}