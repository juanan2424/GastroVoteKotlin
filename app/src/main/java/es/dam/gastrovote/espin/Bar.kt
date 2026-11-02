package es.dam.gastrovote.espin

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

data class Bar(
    val nombre: String,
    val tapa: String,
    val descripcion: String,
    var estrellas: Int,
    val precio: Double,
){
    var meGusta by mutableStateOf(false)
}