package com.pricefinder.app.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.pricefinder.app.model.Product
import com.pricefinder.app.ui.theme.PF
import java.util.Locale

fun money(value: Double): String = "€" + String.format(Locale.GERMANY, "%,.2f", value)

@Composable
fun DiscountPill(percent: Int, small: Boolean = false) {
    if (percent <= 0) return
    val colors = PF.colors
    Text(
        text = "−$percent%",
        color = colors.critical,
        fontSize = if (small) 10.5.sp else 12.sp,
        fontWeight = FontWeight.Bold,
        modifier = Modifier
            .background(colors.criticalSoft, RoundedCornerShape(999.dp))
            .padding(horizontal = if (small) 7.dp else 9.dp, vertical = if (small) 2.dp else 3.dp)
    )
}

@Composable
fun ProductPhoto(
    product: Product,
    modifier: Modifier = Modifier,
    onFailure: () -> Unit = {}
) {
    val image = product.image
    var loaded by remember(image) { mutableStateOf(false) }
    Box(modifier) {
        if (!loaded) CategoryArt(product.category, Modifier.fillMaxSize().padding(5.dp))
        if (image != null) {
            AsyncImage(
                model = image.url, contentDescription = product.name,
                contentScale = ContentScale.Fit,
                onSuccess = { loaded = true },
                onError = { loaded = false; onFailure() },
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}

private val swatches: List<Pair<String, Color>> = listOf(
    "rose gold" to Color(0xFFD9A38F),
    "gold-plated" to Color(0xFFD9A38F),
    "yellow gold" to Color(0xFFC9A227),
    "white gold" to Color(0xFFD8DCE2),
    "white/green" to Color(0xFFDCE7DC),
    "white/grey" to Color(0xFFDFE2E6),
    "white/rose" to Color(0xFFEEDDD8),
    "white/cyan" to Color(0xFFD6E8EF),
    "white/sail" to Color(0xFFF0EBDD),
    "silver/blue" to Color(0xFFC9D6E4),
    "cream/black" to Color(0xFFE4DAC2),
    "black/frost" to Color(0xFF2A3038),
    "black/g-15" to Color(0xFF25282F),
    "black/gum" to Color(0xFF3A3530),
    "blue/gum" to Color(0xFF3F6FB5),
    "blue/red" to Color(0xFF3F5FA5),
    "tortoise" to Color(0xFF8A5A2B),
    "blue/grey" to Color(0xFF6A7C93),
    "brass/black" to Color(0xFF8A6A3A),
    "silver/chalk" to Color(0xFFD8D6CF),
    "brass/wine" to Color(0xFF7A4A45),
    "all black" to Color(0xFF22252C),
    "tnf black" to Color(0xFF22252C),
    "summit navy" to Color(0xFF22345C),
    "gardenia" to Color(0xFFF0EDE6),
    "grey melange" to Color(0xFFB0B3BC),
    "grey heather" to Color(0xFFB0B3BC),
    "dark grey" to Color(0xFF5A5E6B),
    "hamilton brown" to Color(0xFF7A4A2B),
    "stonewash" to Color(0xFF9AAAC4),
    "parchment" to Color(0xFFE6DCC6),
    "nautico" to Color(0xFF2B4A7A),
    "kentucky" to Color(0xFF2E4E9B),
    "university red" to Color(0xFFB2352C),
    "gym red" to Color(0xFFB2352C),
    "cherry" to Color(0xFF8E2A28),
    "chestnut" to Color(0xFF9A5B30),
    "wheat" to Color(0xFFC8A060),
    "bilberry" to Color(0xFF4A2E52),
    "solitude" to Color(0xFF3E5F8A),
    "forage" to Color(0xFF4A5A46),
    "eclipse" to Color(0xFF2A2F3A),
    "vanilla" to Color(0xFFEBDFC6),
    "oatmeal" to Color(0xFFE2D8C3),
    "rhodium" to Color(0xFFCDD2D8),
    "egret" to Color(0xFFF0EDE6),
    "starlight" to Color(0xFFEDE6D8),
    "midnight" to Color(0xFF232A36),
    "turquoise" to Color(0xFF3AB5B0),
    "cream" to Color(0xFFE8DEC6),
    "panda" to Color(0xFF22252C),
    "taupe" to Color(0xFFA99686),
    "mocha" to Color(0xFF6B4A38),
    "sage" to Color(0xFF9CAF88),
    "khaki" to Color(0xFFB3A57A),
    "volt" to Color(0xFFD8E533),
    "olive" to Color(0xFF5C6136),
    "indigo" to Color(0xFF39538C),
    "navy" to Color(0xFF22345C),
    "flower" to Color(0xFFB08BB0),
    "silver" to Color(0xFFC7CBD1),
    "gold" to Color(0xFFC9A227),
    "black" to Color(0xFF22252C),
    "white" to Color(0xFFF0F0F0),
    "ivory" to Color(0xFFF2EEDF),
    "blue" to Color(0xFF39538C),
    "green" to Color(0xFF2F6B45),
    "red" to Color(0xFFB2352C),
    "pink" to Color(0xFFD98BA6),
    "brown" to Color(0xFF7A4A2B),
    "yellow" to Color(0xFFE3C23A),
    "grey" to Color(0xFF9A9EAB)
)

fun swatchFor(value: String): Color {
    val v = value.lowercase()
    return swatches.firstOrNull { v.contains(it.first) }?.second ?: Color(0xFF9A9EAB)
}
