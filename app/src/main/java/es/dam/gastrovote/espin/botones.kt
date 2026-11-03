package es.dam.gastrovote.espin

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.scrollable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringArrayResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp

@Composable
fun botones(onLimpiar: () -> Unit, resena: Resena) {

    var mostrarCaja by remember { mutableStateOf(false) }

    Column() {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            Button(
                onClick = { onLimpiar() },
                modifier = Modifier.weight(1f),
                colors = ButtonDefaults.buttonColors(
                    containerColor = colorResource(R.color.purple_200)
                )
            ) {
                Text(stringResource(R.string.limpiar),
                    color = colorResource(R.color.purple_700)
                )
            }


            Button(
                onClick = {
                    mostrarCaja = true
                },
                modifier = Modifier.weight(1f),
                colors = ButtonDefaults.buttonColors(
                    containerColor = colorResource(R.color.marron)
                )
            ) {
                Text(stringResource(R.string.publicar))
            }
        }

        mostarResena(mostrarCaja, resena)


    }
}

@Composable
fun mostarResena(mostrarCaja: Boolean, resena: Resena){
    Row() {
        if(mostrarCaja)
            Card (
                modifier = Modifier
                    .fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = colorResource(R.color.naranja_suave)),
                shape = RoundedCornerShape(16.dp)
            ){
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(6.dp)
                ) {
                    Text( resena.nombre_tapa + " · " +resena.nombre_bar)

                    Row() {
                        Text(stringArrayResource(R.array.raciones)[resena.tamano-1])

                        Text(
                            " · " +
                                    stringResource(R.string.puntuacion) +
                                    "/5 ("
                                    + stringArrayResource(R.array.string_estrellas)[resena.numEstrellas-1] +
                                    ")"
                        )
                    }

                    Row() {
                        Text(
                            "Calidad-precio: " +
                                    resena.calidad+
                                    "/10 · Me gusta: "+
                                    if (resena.me_gusta)
                                        "Sí"
                                    else
                                        "No"
                        )
                    }
                }
            }
    }
}