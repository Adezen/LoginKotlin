package org.dam.project.ui.productos

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import org.dam.project.data.Producto
import org.dam.project.ui.components.BarraBusqueda
import org.dam.project.ui.components.BarraFiltros
import org.dam.project.ui.components.BarraLateral
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import org.dam.project.ui.components.DetallesSimple

@Composable
fun ProductosScreen(
    productos: List<Producto>,
    modifier: Modifier = Modifier
) {

    Row(){
        BarraLateral()
        Column(){
            Row(){
                Text(text = "Productos")
                BarraBusqueda()
            }
            BarraFiltros()

            LazyVerticalGrid(
                columns = GridCells.Fixed(4),
                modifier = modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .border(2.dp, Color(0xFF1A1A1A), RoundedCornerShape(16.dp))
                    .padding(12.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(items = productos, key = { producto -> producto.id }) { producto ->
                    ProductoCard(
                        producto = producto,
                        onClick = {}
                    )
                }
            }
        }
        Column(
            modifier = Modifier
                .width(190.dp)
                .fillMaxHeight()
                .padding(top = 16.dp, end = 16.dp, bottom = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            DetallesSimple(
                producto = Producto(1,"nombre"),
                modifier = Modifier.weight(1f)
            )
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(90.dp)
                    .border(2.dp, Color(0xFF1A1A1A), RoundedCornerShape(16.dp)),
                contentAlignment = Alignment.Center
            ) {
                Button(
                    onClick = { },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF3949C6)),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(
                        "Añadir nuevo producto",
                        fontSize = 10.sp,
                        textAlign = TextAlign.Center,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ProductosScreenPreview() {
    ProductosScreen(productos = listOf<Producto>(Producto(1,"nombre"),Producto(2,"nombre")))
}