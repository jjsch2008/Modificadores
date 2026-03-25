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
@Preview(showBackground = true, name = "Padding Individual")
fun Relleno() {
    // Caja azul de fondo
    Box(Modifier.background(Color.Blue)) {
        Text(
            text = "Top = 32dp y Start = 32dp",
            modifier = Modifier
                .padding(top = 32.dp, start = 32.dp)
                .background(Color.Yellow)
        )
    }
}

@Composable
@Preview(showBackground = true, name = "Padding Horizontal")
fun PaddingExample2() {
    Box(Modifier.background(Color.Blue)) {
        Text(
            text = "Horizontal = 32dp",
            modifier = Modifier
                .padding(horizontal = 32.dp)
                .background(Color.Yellow)
        )
    }
}

@Composable
@Preview(showBackground = true, name = "Padding Total")
fun PaddingExample3() {
    Box(Modifier.background(Color.Blue)) {
        Text(
            text = "All = 32dp",
            modifier = Modifier
                .padding(32.dp)
                .background(Color.Yellow)
        )
    }
}

@Composable
@Preview(showBackground = true, name = "Padding desde Baseline")
fun PaddingExample4() {
    Box(Modifier.background(Color.Blue)) {
        Text(
            text = "Baseline = 32dp",
            modifier = Modifier
                // paddingFromBaseline se usa específicamente para texto
                .paddingFromBaseline(top = 32.dp)
                .background(Color.Yellow)
        )
    }
}