package es.dam.gastrovote.espin

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StarBorder
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconToggleButton
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringArrayResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun FormularioResena( resena: Resena,
    onLimpiarDisponible : (() -> Unit) -> Unit
){

    var tamano by remember { mutableIntStateOf(1) }

    var numEstrellas by remember { mutableIntStateOf(1) }

    var calidad by remember { mutableIntStateOf(5) }

    var vegetariana by remember { mutableStateOf(false) }
    var sin_gluten by remember { mutableStateOf(false) }
    var picante by remember { mutableStateOf(false) }

    var me_gusta by remember { mutableStateOf(false) }

    var descuento_estudiante by remember { mutableStateOf(false) }

    var comentario by remember { mutableStateOf("") }

    val limpiarFormulario = {
        tamano = 1
        numEstrellas = 1
        calidad = 5
        vegetariana = false
        sin_gluten = false
        picante = false
        me_gusta = false
        descuento_estudiante = false
        comentario = ""
    }

    onLimpiarDisponible(limpiarFormulario)

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 7.dp)
    ) {
        Text(stringResource(R.string.subapartado2),
            fontSize = 15.sp,
            color = colorResource(R.color.marron),
            fontWeight = FontWeight(680)
        )

        radioButtons(tamano){
            tamano = it
            resena.tamano = it
        }

        estrellas( numEstrellas){
            numEstrellas = it
            resena.numEstrellas = it
        }

        calidadPrecio(calidad){
            calidad = it
            resena.calidad = it
        }

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            checkBox(vegetariana){
                vegetariana = it
                resena.vegetariana = it
            }
            Text(stringResource(R.string.vegetariana),
                fontSize = 14.sp
            )


            checkBox(sin_gluten){
                sin_gluten = it
                resena.sin_gluten = it
            }
            Text(stringResource(R.string.sin_gluten),
                fontSize = 14.sp
            )


            checkBox(picante){
                picante = it
                resena.picante = it
            }
            Text(stringResource(R.string.picante),
                fontSize = 14.sp
            )
        }

        meGusta(me_gusta){
            me_gusta=it
            resena.me_gusta = it
        }

        descuentoEstudiante(descuento_estudiante){
            descuento_estudiante=it
            resena.descuento_estudiante = it
        }

        comentario(comentario){
            comentario = it
            resena.comentario = it
        }

    }

}

@Composable
fun radioButtons(tamano : Int, cambiarTamano: (Int) -> Unit ){
    Row(
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(stringResource(R.string.tamano),
            fontSize = 15.sp,
            fontWeight = FontWeight(550)
        )

        for (valor in 1..3){
            RadioButton(
                selected = tamano==valor,
                onClick = {
                    cambiarTamano(valor)
                }
            )
            Text(stringArrayResource(R.array.raciones)[valor-1],
                fontSize = 13.sp
            )
        }

    }
}


@Composable
fun estrellas(numEstrellas: Int, onChangeEstrellas: (Int) -> Unit){
    Column() {
        Text(stringResource(R.string.puntuacion),
            fontSize = 15.sp,
            fontWeight = FontWeight(550)
        )

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            for(valor in 1..5){

                IconToggleButton(
                    checked =
                        if (numEstrellas >= valor)
                            true
                        else
                            false,
                    onCheckedChange = { onChangeEstrellas(valor) }
                ) {
                    Icon(
                        imageVector = if(numEstrellas >= valor)
                            Icons.Default.Star
                        else
                            Icons.Default.StarBorder,
                        contentDescription = null,
                        tint = colorResource(R.color.amarillo_estrella),
                        modifier = Modifier.size(35.dp)
                    )
                }
            }

            Text(stringArrayResource(R.array.string_estrellas)[numEstrellas-1])




        }

    }
}


@Composable
@OptIn(ExperimentalMaterial3Api::class)
fun calidadPrecio(calidad: Int, onCalidadChange: (Int) -> Unit ) {
    Column() {
        Text(
            stringResource(R.string.calidad),
            fontSize = 15.sp,
            fontWeight = FontWeight(550)
        )

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {

            Slider(
                modifier = Modifier.weight(1f),
                value = calidad.toFloat(),
                onValueChange = { onCalidadChange(it.toInt()) },
                valueRange = 1f..10f,
                colors = SliderDefaults.colors(
                    activeTrackColor = colorResource(R.color.marron),
                    inactiveTrackColor = colorResource(R.color.gris)
                ),
                thumb = {
                    Box(
                        modifier = Modifier
                            .size(20.dp) // Ajusta el tamaño de la bola aquí
                            .background(colorResource(R.color.marron), shape = CircleShape)
                    )
                }

            )

            Text(
                (calidad.toString() + "/10"),
                modifier = Modifier.width(45.dp),
                fontSize = 15.sp,
                fontWeight = FontWeight(550)
            )

        }

    }
}

@Composable
fun checkBox(marcado: Boolean, onCheckboxChange: (Boolean) -> Unit){
    Checkbox(
        checked= marcado,
        onCheckedChange={ onCheckboxChange(!marcado) }
    )
}

@Composable
fun meGusta(me_gusta: Boolean, onMeGustaChange: (Boolean) -> Unit ){
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceAround,
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(stringResource(R.string.me_gusta),
            fontSize = 15.sp,
            fontWeight = FontWeight(550)
        )

        Switch(
            checked = me_gusta,
            onCheckedChange = { onMeGustaChange(!me_gusta) }
        )

        Text(
            if(me_gusta)
                stringResource(R.string.te_gusta)
            else
                stringResource(R.string.no_te_gusta),
            fontSize = 15.sp,
        )
    }
}

@Composable
fun descuentoEstudiante(descuento_estudiante: Boolean, onDescuentoChange: (Boolean) -> Unit){
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(7.dp)
    ) {
        Checkbox(
            checked = descuento_estudiante,
            onCheckedChange = { onDescuentoChange(!descuento_estudiante) }
        )

        Text(
            stringResource(R.string.descuento_estudiante),
            fontSize = 14.sp
        )
    }
}

@Composable
fun comentario(comentario: String, onComentarioChange: (String) -> Unit){
    Row(
        modifier = Modifier.fillMaxWidth()
    ) {
        TextField(
            value = comentario,
            onValueChange =  { onComentarioChange(it) },
            label = { Text(stringResource(R.string.comentario)) }
        )
    }
}