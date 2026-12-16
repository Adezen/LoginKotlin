package org.dam.project.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun BarraFiltros(
    //seleccionada: Categoria,
    //onSeleccion: (Categoria) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFFDFD3E8))
            .border(2.dp, Color(0xFF1A1A1A), RoundedCornerShape(16.dp))
            .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        ButtonFiltro("Todos")
        ButtonFiltro("Comida")
        ButtonFiltro("Bebidas")
        ButtonFiltro("Postres")
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewBarraFiltros() {
    BarraFiltros()
}