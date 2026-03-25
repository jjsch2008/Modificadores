package com.example.modificadores

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

val padding = 16.dp
val textSize = 12.sp

@Composable
@Preview(showBackground = true)
fun Anchojemplo() {
    // La Columna envuelve los elementos verticalmente
    Column(
        modifier = Modifier.width(300.dp).background(Color.LightGray)
    ) {
        Text(
            text = "width() -> 100dp",
            modifier = Modifier
                .width(100.dp)
                .height(100.dp)
                .background(Color.Yellow)
        )

        Text(
            text = "fillMaxWidth() -> 300dp",
            modifier = Modifier
                .fillMaxWidth()
                .height(100.dp)
                .background(Color.Blue)
        )

        // Este es el bloque que mencionabas que supera al padre
        Text(
            text = "requiredWidth() -> 400dp",
            modifier = Modifier
                .requiredWidth(400.dp)
                .height(100.dp)
                .background(Color.Red)
        )
    }
}