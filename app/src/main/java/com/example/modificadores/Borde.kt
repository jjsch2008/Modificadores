package com.example.modificadores

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
@Preview(showBackground = true)
fun BorderExamples() {
    Column {
        // Caja 1: Borde Gris
        Box(
            Modifier
                .size(100.dp)
                .border(3.dp, Color.DarkGray)
        )

        // Caja 2: Borde Verde con esquinas cortadas
        Box(
            Modifier
                .size(100.dp)
                .border(
                    border = BorderStroke(3.dp, Color.Green),
                    shape = CutCornerShape(10.dp)
                )
        )

        // Caja 3: Borde con degradado
        Box(
            Modifier
                .size(100.dp)
                .border(
                    width = 3.dp,
                    brush = Brush.horizontalGradient(
                        listOf(Color.Yellow, Color.Blue, Color.Red)
                    ),
                    shape = RectangleShape
                )
        )
    }
}