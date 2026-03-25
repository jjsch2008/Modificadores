package com.example.modificadores

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
@Preview(showBackground = true)
fun ChainingExample() {
    Row(modifier = Modifier.padding(16.dp)) {
        // CAJA 1: El orden afecta el tamaño visual
        Box(
            Modifier
                .border(2.dp, Color.Red)   // El borde queda por fuera
                .background(Color.Blue)    // Fondo azul antes del padding
                .padding(16.dp)            // Espacio interno
                .background(Color.Yellow)  // Fondo amarillo después del padding
                .size(100.dp)              // Tamaño final del contenido
        )

        Spacer(Modifier.width(20.dp))

        // CAJA 2: El orden estándar
        Box(
            Modifier
                .size(100.dp)              // Primero fijamos el tamaño
                .background(Color.Yellow)  // Fondo base
                .border(2.dp, Color.Red)   // Borde sobre el tamaño fijo
                .padding(16.dp)            // Padding interno
                .background(Color.Blue)    // Fondo azul solo en el centro
        )
    }
}