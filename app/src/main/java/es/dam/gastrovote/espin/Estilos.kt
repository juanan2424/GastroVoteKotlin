package es.dam.gastrovote.espin

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

@Composable
fun estiloTexto(): TextStyle {
    return TextStyle(
        fontSize = 15.sp,
        color = MaterialTheme.colorScheme.primary,
        fontWeight = FontWeight(680)
    )
}

@Composable
fun estiloTextoSecundario(): TextStyle {
    return TextStyle(
        fontSize = 15.sp,
        fontWeight = FontWeight(550)
    )
}