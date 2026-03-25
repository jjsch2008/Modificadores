package com.example.modificadores

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
@Preview(showBackground = true)
fun OffsetExample() {
    // Caja que se mueve 10dp a la derecha y 15dp hacia abajo
    Box(
        Modifier
            .size(100.dp)
            .offset(x = 10.dp, y = 15.dp) // Desplazamiento visual
            .background(Color.Blue)
    )
}