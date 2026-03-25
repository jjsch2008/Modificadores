package com.example.modificadores

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
@Preview(showBackground = true)
fun AnchoYAlto() {
    // El Box principal de 300dp que contiene a los demás
    Box(Modifier.size(300.dp)) {

        // Ocupa todo el espacio del padre (300dp x 300dp)
        Box(
            Modifier
                .fillMaxSize()
                .background(Color.Yellow)
        )

        // Caja azul pequeña abajo al centro
        Box(
            Modifier
                .size(50.dp)
                .align(Alignment.BottomCenter)
                .background(Color.Blue)
        )

        // Rectángulo rojo (50dp ancho, 100dp alto) arriba a la izquierda (por defecto)
        Box(
            Modifier
                .size(width = 50.dp, height = 100.dp)
                .background(Color.Red)
        )

        // Caja verde a la derecha al centro
        Box(
            Modifier
                .requiredSize(100.dp)
                .align(Alignment.CenterEnd)
                .background(Color.Green)
        )
    }
}