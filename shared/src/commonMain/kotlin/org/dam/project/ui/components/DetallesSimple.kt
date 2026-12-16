package org.dam.project.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.dam.project.data.Producto

@Composable
fun DetallesSimple(
    producto: Producto,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .border(2.dp, Color(0xFF1A1A1A), RoundedCornerShape(16.dp))
            .background(Color(0xFFDFD3E8), RoundedCornerShape(16.dp))
            .padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        if (producto == null) {
            Text("Selecciona un producto", fontSize = 12.sp)
        } else {
            Text(producto.nombre, fontWeight = FontWeight.Bold, fontSize = 14.sp)
            Text(text = "id Producto: "+producto.id, fontSize = 11.sp)
            //Text("Tipo: ${producto.tipo}", fontSize = 11.sp)
            //Text("Precio: ${formatearPrecio(producto.precio)}€", fontSize = 11.sp)
            //Text("Cantidad: ${producto.cantidad}", fontSize = 11.sp)
            //Text("Descripcion: ${producto.descripcion}", fontSize = 11.sp)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewDetallesSimple() {
    DetallesSimple(Producto(1,"nombre"))
}