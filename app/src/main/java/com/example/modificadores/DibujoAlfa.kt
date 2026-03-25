package com.example.modificadores

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
@Preview(showBackground = true)
fun AlphaExample() {
    // Caja contenedor de 150dp x 100dp
    Box(Modifier.size(150.dp, 100.dp)) {

        // Círculo Azul con 50% de transparencia (al fondo)
        Box(
            Modifier
                .size(100.dp)
                .alpha(0.5f) // Transparencia
                .background(Color.Blue, CircleShape)
                .border(2.dp, Color.Blue, CircleShape)
        )

        // Círculo Rojo con 50% de transparencia (encima y a la derecha)
        Box(
            Modifier
                .size(100.dp)
                .align(Alignment.CenterEnd) // Alineación a la derecha
                .alpha(0.5f) // Transparencia
                .background(Color.Red, CircleShape)
                .border(2.dp, Color.Red, CircleShape)
        )
    }
}

@Composable
@Preview(showBackground = true, name = "Fondo con Degradado")
fun BackgroundGradientExample() {
    // Ejemplo de fondo con degradado (Brush) como mencionaba tu nota
    Box(
        modifier = Modifier
            .size(100.dp)
            .background(
                brush = Brush.horizontalGradient(listOf(Color.Green, Color.Red)),
                shape = CircleShape,
                alpha = 0.8f
            )
    )
}

