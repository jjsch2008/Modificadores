package com.example.modificadores

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
@Preview(showBackground = true)
fun ScaleExample() {
    val size = 100.dp
    // Una fila de 400dp de ancho para que quepan las transformaciones
    Row(
        Modifier.size(400.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceEvenly // Distribuye las cajas
    ) {
        // 1. Escala al 50% (se ve la mitad de pequeña)
        Box(
            Modifier
                .scale(0.5f)
                .size(size)
                .background(Color.Yellow)
        )

        // 2. Escala al 100% (tamaño original)
        Box(
            Modifier
                .scale(1f)
                .size(size)
                .background(Color.Blue)
        )

        // 3. Escala al 200% (se ve el doble de grande)
        Box(
            Modifier
                .scale(2f)
                .size(size)
                .background(Color.Red)
        )
    }
}