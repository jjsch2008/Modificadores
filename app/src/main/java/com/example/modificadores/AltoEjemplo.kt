package com.example.modificadores

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
@Preview(showBackground = true)
fun AltoEjemplo() {
    // Una Row organiza los elementos de forma horizontal
    Row(
        modifier = Modifier.height(300.dp).background(Color.LightGray)
    ) {
        Text(
            text = "100dp",
            modifier = Modifier
                .weight(1.0f)
                .height(100.dp)
                .background(Color.Yellow) // Cambiado a Color.Yellow
        )
        Text(
            text = "MAX",
            modifier = Modifier
                .weight(1.0f)
                .fillMaxHeight()
                .background(Color.Blue) // Cambiado a Color.Blue
        )
        Text(
            text = "MAX/2",
            modifier = Modifier
                .weight(1.0f)
                .fillMaxHeight(0.5f)
                .background(Color.Red) // Cambiado a Color.Red
        )
        Text(
            text = "400dp",
            modifier = Modifier
                .weight(1.0f)
                .requiredHeight(400.dp)
                .background(Color.Green) // Cambiado a Color.Green
        )
    }
}