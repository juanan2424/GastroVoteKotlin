package es.dam.gastrovote.espin

import android.content.Context
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import es.dam.gastrovote.espin.ui.theme.GastroVoteTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GastroVoteTheme() {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    PantallaValoracion(Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun PantallaValoracion(modifier: Modifier = Modifier) {

    val context = LocalContext.current

    var precio_final by remember { mutableStateOf("Aqui aparecerá el precio final") }
    var nombre_bar by remember { mutableStateOf("") }
    var nombre_tapa by remember { mutableStateOf("") }
    var precio by remember { mutableStateOf("") }
    var checked_switch by remember { mutableStateOf(false) }
    var checked_box by remember { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(PaddingValues(15.dp)),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Row() {
            Text(
                stringResource(R.string.titulo),
                fontSize = 33.sp,
                color = colorResource(R.color.purple_700)
            )
        }

        Row() {
            Text(
                stringResource(R.string.valoracion),
                fontSize = 19.sp,
            )
        }

        // Lo he tenido que hacer asi pq no he conseguido poner el label en el textField
        Column(
            modifier= Modifier.padding(top = 8.dp, bottom = 8.dp)
        ) {
            Text(stringResource(R.string.label_nombre_bar))
            OutlinedTextField(
                value = nombre_bar,
                onValueChange = { nombre_bar = it},
            )
        }

        Column(
            modifier= Modifier.padding(top = 8.dp, bottom = 8.dp)
        ) {
            Text(stringResource(R.string.label_tapa_probada))
            OutlinedTextField(
                value = nombre_tapa,
                onValueChange = { nombre_tapa = it },
            )
        }

        Column(
            modifier= Modifier.padding(top = 8.dp, bottom = 8.dp)
        ) {
            Text(stringResource(R.string.label_precio))
            OutlinedTextField(
                value = precio,
                onValueChange = { precio = it },
            )
        }

        Row(
            horizontalArrangement = Arrangement.spacedBy(5.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(stringResource(R.string.me_gusta))
            Switch(
                checked = checked_switch,
                onCheckedChange = {
                    checked_switch=!checked_switch
                }
            )
            if(checked_switch)
                Text(stringResource(R.string.me_gusta_exclamacion))
            else
                Text(stringResource(R.string.me_gusta_question))
        }

        Row(
            horizontalArrangement = Arrangement.spacedBy(5.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked=checked_box,
                onCheckedChange = {
                    checked_box = !checked_box
                }
            )
            Text(stringResource(R.string.descuento))
        }

        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedButton(
                onClick = {
                    if (validar(nombre_bar, nombre_tapa, precio, context)){
                        precio_final = "Tapa: "+nombre_tapa +
                                " Bar: " + nombre_bar+
                                "Precio: " + precio



                    }
                })
            { Text(stringResource(R.string.precio_button)) }

            Button(
                onClick = {}
            ) { Text(stringResource(R.string.limpiar_button))}
        }

        Row() {
            Text(precio_final)
        }

    }

}

fun validar(nombre_bar : String, nombre_tapa : String, precio : String, context : Context) : Boolean {

    if (nombre_bar.isEmpty() or nombre_tapa.isEmpty()) {
        Toast.makeText(context, "Indica bar y tapa", Toast.LENGTH_SHORT).show()
        return false
    }


    if (precio.isEmpty()) {
        Toast.makeText(context, "precio por encima de 0", Toast.LENGTH_SHORT).show()
        return false
    }

    if (precio.toDouble() <= 0) {
        Toast.makeText(context, "precio por encima de 0", Toast.LENGTH_SHORT).show()
        return false
    }
    return true
}