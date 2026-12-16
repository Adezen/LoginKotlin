package org.dam.project.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun BarraLateral(
    //seleccionado: String,
    //onNavegar: (String) -> Unit,
    //onCerrarSesion: () -> Unit
) {
    Column(
        modifier = Modifier
            .width(130.dp)
            .fillMaxHeight()
            .background(Color(0xFF1B1B3A))
            .padding(vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        //Image(
            //painter = painterResource(),
            //contentDescription =
        //)
        Spacer(Modifier.height(24.dp))

        ButtonBarraLateral("Mesas")
        ButtonBarraLateral("Pago")
        ButtonBarraLateral("Productos")
        ButtonBarraLateral("Estadisticas")
        ButtonBarraLateral("Configuracion")

        Spacer(Modifier.weight(1f))
        HorizontalDivider(modifier = Modifier.padding(16.dp))

        Button(
            onClick = {},//onCerrarSesion,
            //colors = ButtonDefaults.buttonColors(containerColor = ),
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier.padding(horizontal = 8.dp)
        ) {
            Text("Cerrar Sesión", fontSize = 9.sp, maxLines = 1)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewBarraLateral() {
    BarraLateral()
}