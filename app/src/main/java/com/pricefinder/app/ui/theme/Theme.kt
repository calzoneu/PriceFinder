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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import com.pricefinder.app.model.Category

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
    paper = Color(0xFFF7F6FB),
    surface = Color(0xFFFFFFFF),
    surface2 = Color(0xFFF5F4F9),
    surface3 = Color(0xFFEDECF3),
    ink = Color(0xFF191A21),
    ink2 = Color(0xFF4C4E5B),
    ink3 = Color(0xFF7E8190),
    line = Color(0xFFE1E0E9),
    line2 = Color(0xFFD3D2DE),
    accent = Color(0xFF191A21),
    accentSoft = Color(0xFFEDECF3),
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
    paper = Color(0xFF0E0F14),
    surface = Color(0xFF191B23),
    surface2 = Color(0xFF21232D),
    surface3 = Color(0xFF282A36),
    ink = Color(0xFFF1F1F6),
    ink2 = Color(0xFFB6B9C6),
    ink3 = Color(0xFF828699),
    line = Color(0xFF2B2D39),
    line2 = Color(0xFF373A48),
    accent = Color(0xFFF1F1F6),
    accentSoft = Color(0xFF2B2D39),
    onAccent = Color(0xFF191A21),
    good = Color(0xFF54D493),
    goodSoft = Color(0xFF12301F),
    goodLine = Color(0xFF255F41),
    warn = Color(0xFFE0A85B),
    warnSoft = Color(0xFF33270F),
    critical = Color(0xFFEC8377),
    criticalSoft = Color(0xFF3A1E1B)
)

@Immutable
data class CategoryHue(val container: Color, val content: Color, val onContainer: Color)

private enum class Ramp(val light: CategoryHue, val dark: CategoryHue) {
    BLUE(
        CategoryHue(Color(0xFFE6F1FB), Color(0xFF185FA5), Color(0xFF0C447C)),
        CategoryHue(Color(0xFF0E2D4D), Color(0xFF85B7EB), Color(0xFFB5D4F4))
    ),
    TEAL(
        CategoryHue(Color(0xFFE1F5EE), Color(0xFF0F6E56), Color(0xFF085041)),
        CategoryHue(Color(0xFF0B3A31), Color(0xFF5DCAA5), Color(0xFF9FE1CB))
    ),
    PURPLE(
        CategoryHue(Color(0xFFEEEDFE), Color(0xFF534AB7), Color(0xFF3C3489)),
        CategoryHue(Color(0xFF2A2560), Color(0xFFAFA9EC), Color(0xFFCECBF6))
    ),
    CORAL(
        CategoryHue(Color(0xFFFAECE7), Color(0xFF993C1D), Color(0xFF712B13)),
        CategoryHue(Color(0xFF4A2112), Color(0xFFF0997B), Color(0xFFF5C4B3))
    ),
    PINK(
        CategoryHue(Color(0xFFFBEAF0), Color(0xFF993556), Color(0xFF72243E)),
        CategoryHue(Color(0xFF4B1A2E), Color(0xFFED93B1), Color(0xFFF4C0D1))
    ),
    AMBER(
        CategoryHue(Color(0xFFFAEEDA), Color(0xFF854F0B), Color(0xFF633806)),
        CategoryHue(Color(0xFF442A08), Color(0xFFEF9F27), Color(0xFFFAC775))
    )
}

private fun Category.ramp(): Ramp = when (this) {
    Category.SNEAKERS, Category.JEANS, Category.ACCESSORIES -> Ramp.BLUE
    Category.OUTERWEAR, Category.SPORTSWEAR -> Ramp.TEAL
    Category.TOPS, Category.WATCHES -> Ramp.PURPLE
    Category.KNITWEAR, Category.HATS -> Ramp.CORAL
    Category.DRESSES, Category.JEWELLERY -> Ramp.PINK
    Category.BOOTS, Category.BAGS, Category.CHAINS -> Ramp.AMBER
}

val LocalPriceFinderColors = staticCompositionLocalOf { LightColors }
private val LocalDarkTheme = staticCompositionLocalOf { false }

object PF {
    val colors: PriceFinderColors
        @Composable get() = LocalPriceFinderColors.current

    @Composable
    fun hue(category: Category): CategoryHue =
        category.ramp().let { if (LocalDarkTheme.current) it.dark else it.light }
}

@Composable
fun PriceFinderTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val palette = if (darkTheme) DarkColors else LightColors

    val scheme = if (darkTheme) {
        darkColorScheme(
            primary = palette.accent,
            onPrimary = palette.onAccent,
            background = palette.paper,
            onBackground = palette.ink,
            surface = palette.surface,
            onSurface = palette.ink,
            surfaceVariant = palette.surface2,
            onSurfaceVariant = palette.ink2,
            outline = palette.line2,
            error = palette.critical
        )
    } else {
        lightColorScheme(
            primary = palette.accent,
            onPrimary = palette.onAccent,
            background = palette.paper,
            onBackground = palette.ink,
            surface = palette.surface,
            onSurface = palette.ink,
            surfaceVariant = palette.surface2,
            onSurfaceVariant = palette.ink2,
            outline = palette.line2,
            error = palette.critical
        )
    }

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    androidx.compose.runtime.CompositionLocalProvider(
        LocalPriceFinderColors provides palette,
        LocalDarkTheme provides darkTheme
    ) {
        MaterialTheme(
            colorScheme = scheme,
            typography = PriceFinderTypography,
            content = content
        )
    }
}
