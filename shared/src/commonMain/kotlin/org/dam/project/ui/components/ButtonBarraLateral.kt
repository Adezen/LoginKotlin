package org.dam.project.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ButtonBarraLateral(
    texto: String,
){
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .clickable {}
            //.padding(horizontal = 12.dp, vertical = 14.dp)
            .height(30.dp)
    ) {
        Text(
            texto,
            color = Color.White,
            fontSize = 12.sp,
        )
    }
}

@Preview(showBackground = false)
@Composable
fun previewButtonBarraLateral() {
    ButtonBarraLateral("mesas")
}