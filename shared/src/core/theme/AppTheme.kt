package core.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.material3.darkColorScheme
import androidx.compose.ui.graphics.Color

private val darkColorScheme = darkColorScheme(
    primary = Color(0xFFF5C518),
    onPrimary = Color(0xFF111111),
    background = Color(0xFF0E0E10),
    onBackground = Color(0xFFF4F4F5),
    surface = Color(0xFF151515),
    onSurface = Color(0xFFF4F4F5),
    surfaceVariant = Color(0xFF222227),
    onSurfaceVariant = Color(0xFFA1A1AA),
    outline = Color(0xFF2E2E36),
    tertiary = Color(0xFF64B5F6)
)

@Composable
fun AppTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = darkColorScheme, content = content)
}