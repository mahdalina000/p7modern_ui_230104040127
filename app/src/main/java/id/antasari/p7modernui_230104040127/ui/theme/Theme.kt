package id.antasari.p7modernui_230104040127.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

// Konfigurasi Mode Terang (Light Mode) [cite: 27]
private val LightColorScheme = lightColorScheme(
    primary = BrownPrimary,
    onPrimary = TextOnPrimary,
    primaryContainer = BrownLight,
    onPrimaryContainer = BrownDark,
    secondary = CoffeeAccent,
    onSecondary = Color.White,
    tertiary = CreamTertiary,
    error = RedError,
    background = SoftGrayBackground,
    onBackground = TextPrimary,
    surface = SurfaceCream,
    onSurface = TextPrimary,
    outline = BorderSoft
)

// Konfigurasi Mode Gelap (Dark Mode) [cite: 28]
private val DarkColorScheme = darkColorScheme(
    primary = BrownPrimaryDark,
    onPrimary = BrownDark,
    primaryContainer = BrownDark,
    onPrimaryContainer = BrownPrimaryDark,
    background = BackgroundDark,
    onBackground = Color.White,
    surface = SurfaceDark,
    onSurface = Color.White
)

@Composable
fun P7ModernUiTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color tersedia di Android 12+
    dynamicColor: Boolean = false, // Set false agar warna coklat kita tetap konsisten
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    // Mengatur warna status bar agar senada dengan background
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.background.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = AppTypography, // Pastikan file Type.kt sudah kamu buat
        shapes = AppShapes,         // Pastikan file Shape.kt sudah kamu buat
        content = content
    )
}