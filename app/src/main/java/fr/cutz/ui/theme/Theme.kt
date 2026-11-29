package fr.cutz.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

// Charte Handle (commune aux applis 0x80070006) : neutres encre, accent corail Cutz.
private val Light = lightColorScheme(
    primary = Color(0xFFD23A26), onPrimary = Color.White,
    primaryContainer = Color(0xFFFFE1DC), onPrimaryContainer = Color(0xFF121620),
    secondary = Color(0xFF5B6478), onSecondary = Color.White,
    secondaryContainer = Color(0xFFE9ECF2), onSecondaryContainer = Color(0xFF121620),
    tertiary = Color(0xFF0E7490), onTertiary = Color.White,
    background = Color(0xFFF4F6F9), onBackground = Color(0xFF121620),
    surface = Color(0xFFF4F6F9), onSurface = Color(0xFF121620),
    surfaceVariant = Color(0xFFE9ECF2), onSurfaceVariant = Color(0xFF5B6478),
    surfaceContainerLowest = Color.White, surfaceContainerLow = Color.White,
    surfaceContainer = Color.White, surfaceContainerHigh = Color(0xFFEFF1F5),
    surfaceContainerHighest = Color(0xFFE9ECF2),
    outline = Color(0xFF7D879B), outlineVariant = Color(0xFFD9DEE7),
    error = Color(0xFFDC2626),
)
private val Dark = darkColorScheme(
    primary = Color(0xFFFF8A7A), onPrimary = Color(0xFF0B0E14),
    primaryContainer = Color(0xFF4A231E), onPrimaryContainer = Color(0xFFE6E9EF),
    secondary = Color(0xFFA0A8B8), onSecondary = Color(0xFF0B0E14),
    secondaryContainer = Color(0xFF1B2130), onSecondaryContainer = Color(0xFFE6E9EF),
    tertiary = Color(0xFF22D3EE), onTertiary = Color(0xFF0B0E14),
    background = Color(0xFF0B0E14), onBackground = Color(0xFFE6E9EF),
    surface = Color(0xFF0B0E14), onSurface = Color(0xFFE6E9EF),
    surfaceVariant = Color(0xFF1B2130), onSurfaceVariant = Color(0xFFA0A8B8),
    surfaceContainerLowest = Color(0xFF080A0F), surfaceContainerLow = Color(0xFF121620),
    surfaceContainer = Color(0xFF121620), surfaceContainerHigh = Color(0xFF1B2130),
    surfaceContainerHighest = Color(0xFF232A3A),
    outline = Color(0xFF7D879B), outlineVariant = Color(0xFF2A3243),
    error = Color(0xFFF87171),
)

private val HandleShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(12.dp),
    large = RoundedCornerShape(20.dp),
    extraLarge = RoundedCornerShape(28.dp),
)

/** Palette fixe de la charte Handle (pas de couleurs Material You, pour garder l'identité). */
@Composable
fun CutzTheme(dark: Boolean = isSystemInDarkTheme(), content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = if (dark) Dark else Light, shapes = HandleShapes, content = content)
}
