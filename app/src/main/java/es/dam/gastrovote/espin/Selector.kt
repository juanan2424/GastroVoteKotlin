package es.dam.gastrovote.espin

import androidx.annotation.ColorRes
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowLeft
import androidx.compose.material.icons.filled.ArrowRight
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedIconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MonotonicFrameClock
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringArrayResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import es.dam.gastrovote.espin.estiloTexto

@Composable
fun SelectorBares(posicion_bar: Int, cambiarPosicion: (Int) -> Unit){

    val bares = stringArrayResource(R.array.bares)

    Column(
        modifier= Modifier.padding(top = 8.dp, bottom = 8.dp)
    ) {
        Text(stringResource(R.string.subapartado1),
            style= estiloTexto()
        )

        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            Boton(Icons.Default.ArrowLeft){
                cambiarPosicion(
                    if(posicion_bar-1<0)
                        bares.lastIndex
                    else
                        posicion_bar - 1
                )
            }

            Column(
                modifier = Modifier.weight(1f),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(bares[posicion_bar],
                    fontSize = 20.sp,
                    fontWeight = FontWeight(700)
                )
                Text("Bar " + (posicion_bar+1) + " de " + bares.size,
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.outlineVariant
                    )
            }

            Boton(Icons.Default.ArrowRight){
                cambiarPosicion(
                    if(posicion_bar+1>bares.lastIndex)
                        0
                    else
                        posicion_bar + 1
                )
            }
        }
    }
}

@Composable
fun Boton(icono: ImageVector, cambiarPosicion: () -> Unit){
    IconButton(
        onClick = {
            cambiarPosicion()
        },
        colors = IconButtonDefaults.outlinedIconButtonColors(
            contentColor = MaterialTheme.colorScheme.surfaceVariant,
            containerColor = MaterialTheme.colorScheme.secondary
        )
    ) {
        Icon(
            imageVector = icono,
            contentDescription = "Boton izquierda"
        )
    }
}