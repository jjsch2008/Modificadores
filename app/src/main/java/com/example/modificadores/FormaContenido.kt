package com.example.modificadores

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
@Preview(showBackground = true)
fun ClipExample() {
    Row(Modifier.padding(16.dp)) {
        // Primera Columna: Bordes Redondeados
        Column {
            // Círculo perfecto
            Box(
                Modifier
                    .size(100.dp)
                    .clip(CircleShape)
                    .background(Color.Blue)
            )
            // Forma de píldora (usando 50% de redondeo)
            Box(
                Modifier
                    .padding(vertical = 20.dp)
                    .size(100.dp, 50.dp)
                    .clip(RoundedCornerShape(50))
                    .background(Color.Blue)
            )
            // Solo una esquina redondeada (arriba a la izquierda)
            Box(
                Modifier
                    .size(100.dp)
                    .clip(RoundedCornerShape(topStart = 50.dp))
                    .background(Color.Blue)
            )
        }

        // Espaciador entre columnas
        Spacer(Modifier.width(16.dp))

        // Segunda Columna: Bordes Rectos y Cortes
        Column {
            // Rectángulo estándar
            Box(
                Modifier
                    .size(100.dp)
                    .clip(RectangleShape)
                    .background(Color.Blue)
            )
            // Esquinas cortadas al 50% (crea un rombo)
            Box(
                Modifier
                    .padding(vertical = 4.dp)
                    .size(100.dp)
                    .clip(CutCornerShape(50))
                    .background(Color.Blue)
            )
            // Solo una esquina cortada (arriba a la derecha)
            Box(
                Modifier
                    .size(100.dp)
                    .clip(CutCornerShape(topEnd = 25.dp))
                    .background(Color.Blue)
            )
        }
    }
}