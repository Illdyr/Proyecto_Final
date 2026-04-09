package ni.edu.uamv.ui.theme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = VioletaElectrico,
    background = NegroMate,
    surface = GrisOscuro,
    onPrimary = GrisHumo,
    onBackground = GrisHumo
)

@Composable
fun DStudioTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = DarkColorScheme,
        typography = Typography,
        content = content
    )
}