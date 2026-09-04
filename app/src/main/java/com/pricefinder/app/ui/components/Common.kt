package com.pricefinder.app.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.pricefinder.app.data.Stores
import com.pricefinder.app.model.Offer
import com.pricefinder.app.model.Stock
import com.pricefinder.app.ui.theme.EyebrowStyle
import com.pricefinder.app.ui.theme.PF
import java.util.Locale

/** Prices are shown the way European retailers write them: €129,99 */
fun money(value: Double): String = "€" + String.format(Locale.GERMANY, "%,.2f", value)

/** The round store badge: brand colour plus one or two initials. */
@Composable
fun StoreBadge(store: String, size: Dp = 34.dp) {
    Box(
        modifier = Modifier
            .size(size)
            .background(Color(Stores[store].badge), RoundedCornerShape(size / 3.2f)),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = Stores.initials(store),
            color = Color.White,
            fontWeight = FontWeight.ExtraBold,
            fontSize = (size.value * 0.38f).sp,
            letterSpacing = (-0.3).sp
        )
    }
}

/** Availability, encoded in colour as well as words. */
@Composable
fun StockPill(offer: Offer) {
    val colors = PF.colors
    val (tint, label) = when (offer.stock) {
        Stock.IN -> colors.good to "In stock"
        Stock.LOW -> colors.warn to offer.note.ifBlank { "Low stock" }
        Stock.OUT -> colors.critical to "Out of stock"
    }
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
        Box(Modifier.size(7.dp).background(tint, CircleShape))
        Text(label, color = tint, fontSize = 12.5.sp, fontWeight = FontWeight.SemiBold, maxLines = 1)
    }
}

/** −24% — saved for real markdowns, never decoration. */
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
            .background(colors.criticalSoft, RoundedCornerShape(if (small) 6.dp else 7.dp))
            .padding(horizontal = if (small) 6.dp else 8.dp, vertical = if (small) 2.dp else 3.dp)
    )
}

/** Uppercase section label used down the left of every screen. */
@Composable
fun Eyebrow(text: String, modifier: Modifier = Modifier) {
    Text(
        text = text.uppercase(),
        style = EyebrowStyle,
        color = PF.colors.ink3,
        modifier = modifier
    )
}

/** Small pill used for brands, recent searches and variant chips. */
@Composable
fun PfChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    leading: @Composable (() -> Unit)? = null
) {
    val colors = PF.colors
    Row(
        modifier = modifier
            .background(
                if (selected) colors.accent else colors.surface,
                RoundedCornerShape(999.dp)
            )
            .border(
                1.dp,
                if (selected) colors.accent else colors.line2,
                RoundedCornerShape(999.dp)
            )
            .clickable(onClick = onClick)
            .padding(horizontal = 13.dp, vertical = 7.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        leading?.invoke()
        Text(
            text = label,
            color = if (selected) colors.onAccent else colors.ink2,
            fontSize = 13.sp,
            fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Medium,
            maxLines = 1
        )
    }
}

/**
 * A rough colour for a variant name, so the filter sheet can show a swatch.
 * Matched longest-first: "Rose Gold" must beat "Gold".
 */
private val swatches: List<Pair<String, Color>> = listOf(
    "rose gold" to Color(0xFFD9A38F),
    "gold-plated" to Color(0xFFD9A38F),
    "white/green" to Color(0xFFDCE7DC),
    "white/grey" to Color(0xFFDFE2E6),
    "white/rose" to Color(0xFFEEDDD8),
    "white/cyan" to Color(0xFFD6E8EF),
    "silver/blue" to Color(0xFFC9D6E4),
    "cream/black" to Color(0xFFE4DAC2),
    "black/frost" to Color(0xFF2A3038),
    "black/g-15" to Color(0xFF25282F),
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
    "cherry" to Color(0xFF8E2A28),
    "bilberry" to Color(0xFF4A2E52),
    "solitude" to Color(0xFF3E5F8A),
    "forage" to Color(0xFF4A5A46),
    "eclipse" to Color(0xFF2A2F3A),
    "vanilla" to Color(0xFFEBDFC6),
    "oatmeal" to Color(0xFFE2D8C3),
    "rhodium" to Color(0xFFCDD2D8),
    "egret" to Color(0xFFF0EDE6),
    "cream" to Color(0xFFE8DEC6),
    "panda" to Color(0xFF22252C),
    "taupe" to Color(0xFFA99686),
    "mocha" to Color(0xFF6B4A38),
    "volt" to Color(0xFFD8E533),
    "olive" to Color(0xFF5C6136),
    "indigo" to Color(0xFF39538C),
    "navy" to Color(0xFF22345C),
    "flower" to Color(0xFFB08BB0),
    "silver" to Color(0xFFC7CBD1),
    "gold" to Color(0xFFC9A227),
    "black" to Color(0xFF22252C),
    "white" to Color(0xFFF0F0F0),
    "blue" to Color(0xFF39538C),
    "green" to Color(0xFF2F6B45),
    "red" to Color(0xFFB2352C),
    "pink" to Color(0xFFD98BA6),
    "grey" to Color(0xFF9A9EAB)
)

fun swatchFor(value: String): Color {
    val v = value.lowercase()
    return swatches.firstOrNull { v.contains(it.first) }?.second ?: Color(0xFF9A9EAB)
}
