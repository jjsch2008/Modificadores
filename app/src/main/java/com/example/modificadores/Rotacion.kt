package com.example.modificadores

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
@Preview(showBackground = true)
fun RotateExample() {
    // Usamos Arrangement.spacedBy para que los círculos no estén pegados
    Row(
        modifier = Modifier.padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        RotableCircle(0f)
        RotableCircle(45f)
        RotableCircle(90f)
        RotableCircle(135f)
    }
}

@Composable
fun RotableCircle(degrees: Float) {
    // El Box principal rota según los grados recibidos
    Box(
        Modifier
            .rotate(degrees) // Aplicamos la rotación
            .size(50.dp)
            .background(Color.Yellow, CircleShape)
    ) {
        // Este círculo azul sirve como indicador de dirección
        Box(
            Modifier
                .size(15.dp)
                .background(Color.Blue, CircleShape)
                .align(Alignment.TopCenter) // Siempre arriba antes de rotar
        )
    }
}