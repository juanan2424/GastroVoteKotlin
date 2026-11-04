package es.dam.gastrovote.espin.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// MODO OSCURO
private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFFD9A066),       // Marrón claro
    secondary = Color(0xFFA984D6),     // Lila oscuro
    tertiary = Color(0xFFFFBD75),      // Naranja claro
    surfaceVariant = Color(0xFFD0B5FF), // Morado claro
    background = Color(0xFF121212),    // Fondo oscuro
    surface = Color(0xFF242124),       // Fondos de componentes
    outlineVariant = Color(0xFF303030),
    onPrimary = Color(0xFF24170A),
    onSecondary = Color(0xFF21152D),
    onTertiary = Color(0xFF281707),

    onBackground = Color(0xFFF5F0EA),
    onSurface = Color(0xFFF5F0EA),

    outline = Color(0xFFB98A5A)
)

// MODO CLARO
private val LightColorScheme = lightColorScheme(
    primary = Color(0xFF894A00),       // Marrón
    secondary = Color(0xFFD5B7FB),     // Lila
    tertiary = Color(0xFFFFF0E4),      // Naranja
    surfaceVariant = Color(0xFF3700B3),
    background = Color.White,          // Fondo blanco
    surface = Color.White,             // Superficie blanca
    outlineVariant = Color(0xFF4B4B4B),
    onPrimary = Color.White,
    onSecondary = Color(0xFF29202F),
    onTertiary = Color(0xFF30200D),

    onBackground = Color(0xFF29231F),
    onSurface = Color(0xFF29231F),

    outline = Color(0xFF894A00)
)

@Composable
fun GastroVoteTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) {
        DarkColorScheme
    } else {
        LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}