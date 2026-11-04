package es.dam.gastrovote.espin

import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StarBorder
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.IconToggleButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedIconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun TarjetaBar(bar: Bar, cambiarLike: (Boolean) -> Unit){

    val contexto = LocalContext.current
    val mensajeFavorito = stringResource(R.string.toast_bar_favorito)
    val mensajeNoFavorito = stringResource(R.string.toast_bar_no_favorito)

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiary),
        border = BorderStroke(2.dp, MaterialTheme.colorScheme.primary),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier.padding(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ){
                Text(bar.tapa,
                    fontSize = 17.sp,
                    fontWeight = FontWeight(700),
                    color = MaterialTheme.colorScheme.primary
                    )

                IconToggleButton(
                    checked = bar.meGusta,
                    onCheckedChange = { nuevoLike ->
                        cambiarLike(nuevoLike)

                        Toast.makeText(
                            contexto,
                            if (nuevoLike)
                                mensajeFavorito
                            else
                                mensajeNoFavorito,
                            Toast.LENGTH_SHORT
                        ).show()
                    },
                    colors = IconButtonDefaults.iconToggleButtonColors(
                        contentColor = MaterialTheme.colorScheme.primary,
                        checkedContentColor = MaterialTheme.colorScheme.primary
                    )
                ) {
                    Icon(
                        imageVector = if (bar.meGusta)
                            Icons.Default.Favorite
                        else
                            Icons.Default.FavoriteBorder,
                        contentDescription = null
                    )
                }
            }

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(bar.descripcion,
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.outlineVariant
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,

            ) {
                Text(bar.precio.toString() + " €",
                    fontSize = 16.sp,
                    fontWeight = FontWeight(800)
                )

                Row(modifier = Modifier.padding(start = 25.dp)) {
                    for (i in 1..5){
                        Icon(
                            imageVector = if(i <= bar.estrellas)
                                Icons.Default.Star
                            else
                            Icons.Default.StarBorder,
                            contentDescription = null,
                            tint = colorResource(R.color.amarillo_estrella)


                        )
                }
                }
            }

        }
    }

}