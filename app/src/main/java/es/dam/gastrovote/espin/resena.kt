package es.dam.gastrovote.espin

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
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
fun resena(){

    var valorSeleccionado by remember { mutableIntStateOf(1) }

    Column(
        modifier = Modifier.fillMaxWidth()
            .padding(top = 7.dp)
    ) {
        Text(stringResource(R.string.subapartado2),
            fontSize = 15.sp,
            color = colorResource(R.color.marron),
            fontWeight = FontWeight(680)
        )

        radioButtons(valorSeleccionado){
            valorSeleccionado = it
        }

    }

}

@Composable
fun radioButtons(valorSeleccionado : Int, cambiarSeleccion: (Int) -> Unit ){
    Row(
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(stringResource(R.string.tamano),
            fontSize = 13.sp,
            fontWeight = FontWeight(550)
        )

        for (valor in 1..3){
            RadioButton(
                selected = valorSeleccionado==valor,
                onClick = {
                    cambiarSeleccion(valor)
                }
            )
            Text(stringArrayResource(R.array.raciones)[valor-1],
                fontSize = 13.sp
            )
        }

    }
}