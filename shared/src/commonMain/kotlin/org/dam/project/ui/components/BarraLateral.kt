package org.dam.project.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.painterResource
import java.awt.Image

@Composable
fun BarraLateral(
    modifier: Modifier = Modifier,
){

    Column(
        modifier = modifier
    ) {
        //Image(painter = painterResource())
        ButtonBarraLateral("Mesas")
        ButtonBarraLateral("Mesas")
        ButtonBarraLateral("Mesas")
        ButtonBarraLateral("Mesas")
        ButtonBarraLateral("Mesas")

        Spacer(modifier = Modifier.height(16.dp))
        HorizontalDivider(modifier = Modifier.padding(16.dp))
        Button(
            modifier = Modifier
                .width(148.dp)
                .height(35.dp)
                .background(Color(0xff1d4ed8),RoundedCornerShape(25.dp))
                .border(3.dp,Color(0xff0f294a),RoundedCornerShape(25.dp))
                .padding(start = 41.dp,top = 8.dp, end = 42.dp,bottom = 8.dp),
            onClick = {}
        ){
            Text(text = "Cerrar Sesion")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewBarraLateral() {}