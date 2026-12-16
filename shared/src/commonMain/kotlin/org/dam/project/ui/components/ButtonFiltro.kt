package org.dam.project.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ButtonFiltro(
    texto: String
){

    OutlinedButton(
        onClick = {},
        shape = RoundedCornerShape(50),
        border = BorderStroke(2.dp, Color(0xFF1A1A1A)),
        modifier = Modifier.height(34.dp)
    ) {
        Text(texto, fontSize = 11.sp, fontWeight = FontWeight.Bold)
    }

}

@Preview(showBackground = true)
@Composable
fun PreviewButtonFiltro(){
    ButtonFiltro("filtro")
}