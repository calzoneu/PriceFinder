package com.pricefinder.app.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

@Immutable
data class PriceFinderColors(
    val paper: Color,
    val surface: Color,
    val surface2: Color,
    val surface3: Color,
    val ink: Color,
    val ink2: Color,
    val ink3: Color,
    val line: Color,
    val line2: Color,
    val accent: Color,
    val accentSoft: Color,
    val onAccent: Color,
    val good: Color,
    val goodSoft: Color,
    val goodLine: Color,
    val warn: Color,
    val warnSoft: Color,
    val critical: Color,
    val criticalSoft: Color
)

private val LightColors = PriceFinderColors(
    paper = Color(0xFFFFFFFF),
    surface = Color(0xFFFFFFFF),
    surface2 = Color(0xFFF2F4F7),
    surface3 = Color(0xFFE8EEFF),
    ink = Color(0xFF191A21),
    ink2 = Color(0xFF4C4E5B),
    ink3 = Color(0xFF555C68),
    line = Color(0xFFE3E5E9),
    line2 = Color(0xFFD3D2DE),
    accent = Color(0xFF214EDA),
    accentSoft = Color(0xFFE8EEFF),
    onAccent = Color(0xFFFFFFFF),
    good = Color(0xFF166B45),
    goodSoft = Color(0xFFDDF0E6),
    goodLine = Color(0xFFA9DBC2),
    warn = Color(0xFF8F5A14),
    warnSoft = Color(0xFFF6EBD9),
    critical = Color(0xFF9A3830),
    criticalSoft = Color(0xFFF6E3E1)
)

private val DarkColors = PriceFinderColors(
    paper = Color(0xFF141518),
    surface = Color(0xFF181A1E),
    surface2 = Color(0xFF24272D),
    surface3 = Color(0xFF282A36),
    ink = Color(0xFFF1F1F6),
    ink2 = Color(0xFFB6B9C6),
    ink3 = Color(0xFFBCC1CB),
    line = Color(0xFF2B2D39),
    line2 = Color(0xFF373A48),
    accent = Color(0xFFA9BEFF),
    accentSoft = Color(0xFF203361),
    onAccent = Color(0xFF191A21),
    good = Color(0xFF54D493),
    goodSoft = Color(0xFF12301F),
    goodLine = Color(0xFF255F41),
    warn = Color(0xFFE0A85B),
    warnSoft = Color(0xFF33270F),
    critical = Color(0xFFEC8377),
    criticalSoft = Color(0xFF3A1E1B)
)

val LocalPriceFinderColors = staticCompositionLocalOf { LightColors }


object PF {
    val gutter = 20.dp
    val gap = 12.dp
    val shape = RoundedCornerShape(4.dp)
    val tap = 48.dp
    const val fadeMillis = 140
    val colors: PriceFinderColors
        @Composable get() = LocalPriceFinderColors.current
}

@Composable
fun PriceFinderTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val palette = if (darkTheme) DarkColors else LightColors

    val defaults = if (darkTheme) darkColorScheme() else lightColorScheme()
    val scheme = defaults.copy(
        primary = palette.accent,
        onPrimary = palette.onAccent,
        primaryContainer = palette.accentSoft,
        onPrimaryContainer = palette.accent,
        secondary = palette.accent,
        secondaryContainer = palette.accentSoft,
        onSecondaryContainer = palette.accent,
        surfaceTint = palette.surface,
        surfaceContainer = palette.surface,
        surfaceContainerHigh = palette.surface2,
        background = palette.paper,
        onBackground = palette.ink,
        surface = palette.surface,
        onSurface = palette.ink,
        surfaceVariant = palette.surface2,
        onSurfaceVariant = palette.ink2,
        outline = palette.line2,
        error = palette.critical
    )

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    androidx.compose.runtime.CompositionLocalProvider(
        LocalPriceFinderColors provides palette
    ) {
        MaterialTheme(
            colorScheme = scheme,
            typography = PriceFinderTypography,
            shapes = Shapes(extraSmall = PF.shape, small = PF.shape, medium = PF.shape, large = PF.shape, extraLarge = PF.shape),
            content = content
        )
    }
}
