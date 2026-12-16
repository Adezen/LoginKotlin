package org.dam.project.ui.productos

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.Row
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
import androidx.compose.ui.Modifier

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
        Column(){

        }
    }
}

@Preview(showBackground = true)
@Composable
fun ProductosScreenPreview() {
    ProductosScreen(productos = listOf<Producto>(Producto(1),Producto(2)))
}