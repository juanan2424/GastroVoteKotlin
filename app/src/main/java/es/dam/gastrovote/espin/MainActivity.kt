package es.dam.gastrovote.espin

import android.content.Context
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedIconButton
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import es.dam.gastrovote.espin.ui.theme.GastroVoteTheme
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowLeft
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.ui.res.integerArrayResource
import androidx.compose.ui.res.stringArrayResource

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

    var posicion_bar by remember { mutableStateOf(0) }

    val nombres = stringArrayResource(R.array.bares)
    val tapas = stringArrayResource(R.array.tapas)
    val descripcion = stringArrayResource(R.array.descripciones)
    val estrellas = integerArrayResource(R.array.estrellas)
    val precio = stringArrayResource(R.array.precios)
    var contador =0
    val bares = remember {
        mutableStateListOf<Bar>().apply {
            for (nombre in nombres) {
                add(Bar(
                    nombre,
                    tapas[contador],
                    descripcion[contador],
                    estrellas[contador].toInt(),
                    precio[contador].toDouble() )
                )

                contador++
            }
        }
    }

    var limpiarFormulario: () -> Unit = {}

    var resena by remember { mutableStateOf(Resena(
        nombre_bar = bares[posicion_bar].nombre,
        nombre_tapa = bares[posicion_bar].tapa
    )) }


    Column(
        modifier = Modifier
            .statusBarsPadding()
            .verticalScroll(rememberScrollState())
            .navigationBarsPadding()
    ) {
        banner()

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 15.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {

            tituloYSubtitulo()

            SelectorBares(posicion_bar) {
                posicion_bar = it

                resena = Resena(
                    nombre_bar = bares[posicion_bar].nombre,
                    nombre_tapa = bares[posicion_bar].tapa
                )

                limpiarFormulario()
            }

            TarjetaBar(bares[posicion_bar]){
                bares[posicion_bar].meGusta = it
            }

            FormularioResena(resena) {
                limpiarFormulario = it
            }

            botones(
                onLimpiar = { limpiarFormulario()},
                resena
            )

        }
    }
}

@Composable
fun banner(){
    Image(
        painter = painterResource(id = R.drawable.banner_tapas),
        contentDescription = "Banner",
        modifier = Modifier
            .fillMaxWidth()
    )
}

@Composable
fun tituloYSubtitulo(){
    Row() {
        Text(
            stringResource(R.string.titulo),
            fontSize = 30.sp,
            color = colorResource(R.color.marron),
            fontWeight = FontWeight(500)
        )
    }

    Row() {
        Text(
            stringResource(R.string.subtitulo),
            fontSize = 14.sp,
        )
    }
}