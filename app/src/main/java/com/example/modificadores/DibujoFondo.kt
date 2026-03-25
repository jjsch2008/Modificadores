package com.example.modificadores

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// Definición del degradado fuera del Composable
val brush = Brush.horizontalGradient(
    listOf(Color.Green, Color.Red)
)

@Composable
@Preview(showBackground = true)
fun BackgroundExample() {
    Column {
        // 1. Caja con color sólido amarillo
        Box(
            Modifier
                .size(100.dp)
                .background(Color.Yellow)
        )

        // 2. Caja con el degradado definido arriba (Verde a Rojo)
        Box(
            Modifier
                .size(100.dp)
                .background(brush = brush)
        )
    }
}