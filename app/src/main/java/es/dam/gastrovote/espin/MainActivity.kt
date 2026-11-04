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
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.traceEventEnd
import androidx.compose.ui.res.integerArrayResource
import androidx.compose.ui.res.stringArrayResource
import java.util.Locale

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
        nombre_tapa = bares[posicion_bar].tapa,
        precio_tapa = bares[posicion_bar].precio
    )) }

    val listaResenas = remember {mutableStateListOf<Resena>()}

    val contexto = LocalContext.current
    val puntua_tapa = stringResource(R.string.toast_puntua)
    val resena_publicada = stringResource(R.string.toast_resena)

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
                    nombre_tapa = bares[posicion_bar].tapa,
                    precio_tapa = bares[posicion_bar].precio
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
                onPublicarResena = {
                    if(resena.numEstrellas==0)
                        Toast.makeText(
                            contexto,
                            puntua_tapa,
                            Toast.LENGTH_SHORT
                        ).show()
                    else{
                        val posicionListaResena = listaResenas.indexOfFirst {
                            it.nombre_bar == resena.nombre_bar
                        }

                        if(posicionListaResena == -1)
                            listaResenas.add(resena.copy())
                        else
                            listaResenas[posicionListaResena] = resena.copy()

                        Toast.makeText(
                            contexto,
                            resena_publicada,
                            Toast.LENGTH_SHORT
                        ).show()
                    }

                },
            )

            val resenaGuardada = listaResenas.find { it.nombre_bar == bares[posicion_bar].nombre }

            if ((resenaGuardada != null)){
                mostarResena(true, resenaGuardada)
            }

            barraProgreso(listaResenas.size)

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
            color = MaterialTheme.colorScheme.primary,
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

@Composable
fun barraProgreso(visitados: Int){
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(5.dp)
    ) {
        Text(stringResource(R.string.progreso_rutas) + visitados + stringResource(R.string.progreso_bares))

        LinearProgressIndicator(
            progress = {
                visitados / 8f
            }
        )
    }
}


@Composable
fun mostarResena(mostrarCaja: Boolean, resena: Resena){
    Row() {
        if(mostrarCaja)
            Card (
                modifier = Modifier
                    .fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiary),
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
                            resena.numEstrellas +
                            "/5 (" +
                            stringArrayResource(R.array.string_estrellas)[resena.numEstrellas-1] +
                            ")"
                        )
                    }

                    Row() {
                        Text(
                            stringResource(R.string.resumen_calidad) +
                            resena.calidad+
                            stringResource(R.string.resumen_me_gusta)+
                                if (resena.me_gusta)
                                    stringResource(R.string.resumen_si)
                                else
                                    stringResource(R.string.resumen_no)
                        )
                    }

                    Row() {
                        Text(
                            "Precio: "+
                            formatearDouble(resena.precio_tapa) +
                            " € x " +
                            resena.tamano +
                            " = " +
                            calcularPrecio(resena) +
                            " €"
                        )
                    }

                    Row() {
                        Text(
                            stringResource(R.string.resumen_descuento) +
                            formatearDouble(calculaDescuento(resena)) +
                            " €"
                        )
                    }

                    Row() {
                        Text(
                             stringResource(R.string.resumen_precio_final)+
                             calculaPrecioFinal(resena) +
                             " €"
                        )
                    }
                }
            }
    }
}

fun calcularPrecio(resena: Resena): String{
    return formatearDouble(resena.precio_tapa * resena.tamano)
}
fun calculaDescuento(resena: Resena): Double{
    if(resena.descuento_estudiante){
        return (resena.precio_tapa * resena.tamano) * 0.1
    }
    else
        return 0.0
}

fun calculaPrecioFinal(resena: Resena): String{
    return formatearDouble((resena.precio_tapa * resena.tamano) - calculaDescuento(resena))
}

fun formatearDouble(valor: Double): String {
    return "%.2f".format(Locale("es", "ES"), valor)
}