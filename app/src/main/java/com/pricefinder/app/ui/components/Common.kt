package com.pricefinder.app.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.SubcomposeAsyncImage
import com.pricefinder.app.data.Stores
import com.pricefinder.app.model.Category
import com.pricefinder.app.model.Offer
import com.pricefinder.app.model.Product
import com.pricefinder.app.model.Stock
import com.pricefinder.app.ui.theme.MonoMedium
import com.pricefinder.app.ui.theme.PF
import java.util.Locale

fun money(value: Double): String = "€" + String.format(Locale.GERMANY, "%,.2f", value)

@Composable
fun StoreBadge(store: String, size: Dp = 38.dp) {
    Box(
        modifier = Modifier
            .size(size)
            .background(Color(Stores[store].badge), RoundedCornerShape(size / 3f)),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = Stores.initials(store),
            color = Color.White,
            fontWeight = FontWeight.ExtraBold,
            fontSize = (size.value * 0.34f).sp,
            letterSpacing = (-0.3).sp
        )
    }
}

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
fun SectionTitle(
    title: String,
    modifier: Modifier = Modifier,
    action: String? = null,
    onAction: () -> Unit = {}
) {
    val colors = PF.colors
    Row(
        modifier = modifier.fillMaxWidth().padding(horizontal = 20.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            title,
            color = colors.ink,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.weight(1f),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        if (action != null) {
            Text(
                action,
                color = colors.ink2,
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.clickable(onClick = onAction).padding(vertical = 4.dp)
            )
        }
    }
}

@Composable
fun IconCircle(
    icon: ImageVector,
    contentDescription: String,
    onClick: () -> Unit,
    background: Color = PF.colors.surface,
    tint: Color = PF.colors.ink
) {
    Box(
        modifier = Modifier
            .size(40.dp)
            .clip(CircleShape)
            .background(background)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Icon(icon, contentDescription = contentDescription, tint = tint, modifier = Modifier.size(20.dp))
    }
}

@Composable
fun ProductTile(product: Product, size: Dp = 52.dp) {
    Box(
        modifier = Modifier
            .size(size)
            .background(PF.hue(product.category).container, RoundedCornerShape(size / 3.2f)),
        contentAlignment = Alignment.Center
    ) {
        Text(product.emoji, fontSize = (size.value * 0.48f).sp)
    }
}

@Composable
fun ProductPhoto(product: Product, modifier: Modifier = Modifier, emojiSize: Dp = 96.dp) {
    val emoji: @Composable () -> Unit = {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text(product.emoji, fontSize = emojiSize.value.sp)
        }
    }
    val image = product.image
    Box(modifier) {
        if (image == null) {
            emoji()
        } else {
            SubcomposeAsyncImage(
                model = image.url,
                contentDescription = product.name,
                contentScale = ContentScale.Crop,
                loading = { emoji() },
                error = { emoji() },
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}

@Composable
fun CategoryChip(category: Category, selected: Boolean, onClick: () -> Unit) {
    val hue = PF.hue(category)
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(999.dp))
            .background(if (selected) hue.content else hue.container)
            .clickable(onClick = onClick)
            .padding(horizontal = 14.dp, vertical = 9.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Text(category.icon, fontSize = 14.sp)
        Text(
            category.label,
            color = if (selected) hue.container else hue.onContainer,
            fontSize = 13.sp,
            fontWeight = FontWeight.SemiBold,
            maxLines = 1
        )
    }
}

@Composable
fun PfChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = PF.colors
    Text(
        text = label,
        color = if (selected) colors.onAccent else colors.ink2,
        fontSize = 13.sp,
        fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Medium,
        maxLines = 1,
        modifier = modifier
            .clip(RoundedCornerShape(999.dp))
            .background(if (selected) colors.accent else colors.surface)
            .border(1.dp, if (selected) colors.accent else colors.line, RoundedCornerShape(999.dp))
            .clickable(onClick = onClick)
            .padding(horizontal = 14.dp, vertical = 8.dp)
    )
}

@Composable
fun ProductCard(
    product: Product,
    subtitle: String,
    price: Double,
    onClick: () -> Unit,
    was: Double? = null,
    discount: Int = 0
) {
    val colors = PF.colors
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .clip(RoundedCornerShape(20.dp))
            .background(colors.surface)
            .clickable(onClick = onClick)
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        ProductTile(product)
        Column(Modifier.weight(1f)) {
            Text(
                product.name,
                color = colors.ink,
                fontSize = 14.5.sp,
                fontWeight = FontWeight.SemiBold,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                lineHeight = 18.sp
            )
            Text(
                subtitle,
                color = colors.ink3,
                fontSize = 12.5.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
        Column(horizontalAlignment = Alignment.End) {
            Text(money(price), style = MonoMedium, color = colors.ink, fontSize = 15.sp)
            if (discount > 0) {
                DiscountPill(discount, small = true)
            } else if (was != null) {
                Text(money(was), color = colors.ink3, fontSize = 11.5.sp)
            }
        }
    }
}

@Composable
fun StoreRow(
    offer: Offer,
    referencePrice: Double,
    dimmed: Boolean = false,
    onClick: () -> Unit
) {
    val colors = PF.colors
    val delta = offer.price - referencePrice
    val (note, noteColor) = when (offer.stock) {
        Stock.OUT -> "Sold out" to colors.critical
        Stock.LOW -> offer.note.ifBlank { "Low stock" } to colors.warn
        Stock.IN -> offer.shipping to colors.ink3
    }
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .clip(RoundedCornerShape(18.dp))
            .background(colors.surface)
            .clickable(onClick = onClick)
            .padding(horizontal = 14.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        StoreBadge(offer.store)
        Column(Modifier.weight(1f)) {
            Text(
                offer.store,
                color = if (dimmed) colors.ink3 else colors.ink,
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(note, color = noteColor, fontSize = 12.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
        }
        Column(horizontalAlignment = Alignment.End) {
            Text(money(offer.price), style = MonoMedium, color = if (dimmed) colors.ink3 else colors.ink, fontSize = 15.sp)
            if (!dimmed && delta > 0.005) {
                Text("+${money(delta)}", color = colors.ink3, fontSize = 11.5.sp)
            }
        }
    }
}

@Composable
fun GhostButton(label: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    val colors = PF.colors
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(999.dp))
            .border(1.dp, colors.line2, RoundedCornerShape(999.dp))
            .clickable(onClick = onClick)
            .padding(vertical = 12.dp),
        horizontalArrangement = Arrangement.Center
    ) {
        Text(label, color = colors.ink, fontSize = 13.5.sp, fontWeight = FontWeight.SemiBold)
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
