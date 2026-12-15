package org.dam.project.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ButtonBarraLateral(
    texto: String,
    //modifier: Modifier = Modifier

){
    Button(
        modifier = Modifier
            .width(237.dp)
            .height(84.dp)
            .background(Color(0xff0f294a)),
        onClick = {}
    ){
        Text(
            modifier = Modifier
                .width(75.dp)
                .height(30.dp),
            style = TextStyle(fontWeight = FontWeight(700), fontSize = 24.sp),
            text = texto
        )
    }
}

@Preview(showBackground = false)
@Composable
fun previewButtonBarraLateral() {
    ButtonBarraLateral("mesas")
}