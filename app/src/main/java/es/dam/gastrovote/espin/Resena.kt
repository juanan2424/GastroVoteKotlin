package es.dam.gastrovote.espin

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

data class Resena(
    val nombre_bar: String,
    val nombre_tapa: String,
    val precio_tapa: Double,
    var tamano: Int = 1,
    var numEstrellas: Int = 1,
    var calidad: Int = 5,
    var vegetariana: Boolean = false,
    var sin_gluten: Boolean = false,
    var picante: Boolean = false,
    var me_gusta: Boolean = false,
    var descuento_estudiante: Boolean = false,
    var comentario: String = "",
)