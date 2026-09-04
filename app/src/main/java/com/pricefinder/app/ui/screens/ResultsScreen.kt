package com.pricefinder.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.pricefinder.app.model.Filters
import com.pricefinder.app.model.Offer
import com.pricefinder.app.model.Product
import com.pricefinder.app.model.Ranking
import com.pricefinder.app.ui.components.DiscountPill
import com.pricefinder.app.ui.components.Eyebrow
import com.pricefinder.app.ui.components.StockPill
import com.pricefinder.app.ui.components.StoreBadge
import com.pricefinder.app.ui.components.money
import com.pricefinder.app.ui.theme.MonoLarge
import com.pricefinder.app.ui.theme.MonoMedium
import com.pricefinder.app.ui.theme.PF

@Composable
fun ResultsScreen(
    product: Product,
    filters: Filters,
    ranking: Ranking,
    onBack: () -> Unit,
    onOpenFilters: () -> Unit,
    onClearFilters: () -> Unit,
    onBreakdown: () -> Unit,
    onVisitStore: (String) -> Unit
) {
    val colors = PF.colors

    Column(Modifier.fillMaxSize().background(colors.surface)) {
        TopBar(title = product.name, onBack = onBack, onAction = onOpenFilters)
        FilterChipRow(product, filters, onOpenFilters)
        SummaryLine(ranking)

        LazyColumn(Modifier.fillMaxSize()) {
            val best = ranking.best

            if (best == null) {
                item { NoMatches(product, onClearFilters) }
            } else {
                item {
                    Box(Modifier.padding(horizontal = 14.dp)) {
                        BestPriceCard(product, best, ranking, onVisitStore)
                    }
                }

                if (ranking.live.size > 1) {
                    item { RankHeader("Other stores", "low to high") }
                    items(ranking.live.drop(1)) { offer ->
                        Box(Modifier.padding(horizontal = 14.dp, vertical = 5.dp)) {
                            OfferRow(offer, best.price) { onVisitStore(offer.store) }
                        }
                    }
                }
            }

            if (ranking.unavailable.isNotEmpty()) {
                item { RankHeader("Matching but unavailable", "excluded") }
                items(ranking.unavailable) { offer ->
                    Box(Modifier.padding(horizontal = 14.dp, vertical = 5.dp)) {
                        OfferRow(offer, offer.price, dimmed = true) { onVisitStore(offer.store) }
                    }
                }
            }

            if (ranking.best != null) {
                item {
                    Box(Modifier.padding(horizontal = 14.dp, vertical = 14.dp)) {
                        GhostButton("See full price breakdown", onBreakdown)
                    }
                }
            }
            item { Spacer(Modifier.height(24.dp)) }
        }
    }
}

@Composable
fun TopBar(title: String, onBack: (() -> Unit)?, onAction: (() -> Unit)?) {
    val colors = PF.colors
    Row(
        modifier = Modifier.fillMaxWidth().padding(start = 18.dp, end = 18.dp, top = 6.dp, bottom = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        if (onBack != null) {
            IconTile(onBack) {
                Icon(
                    Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back",
                    tint = colors.ink2,
                    modifier = Modifier.size(19.dp)
                )
            }
        }
        Text(
            title,
            style = MaterialTheme.typography.titleMedium,
            color = colors.ink,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(1f)
        )
        if (onAction != null) {
            IconTile(onAction) {
                Icon(Icons.Default.Tune, contentDescription = "Filters", tint = colors.ink2, modifier = Modifier.size(19.dp))
            }
        }
    }
}

@Composable
private fun IconTile(onClick: () -> Unit, content: @Composable () -> Unit) {
    Box(
        modifier = Modifier
            .size(38.dp)
            .background(PF.colors.surface2, RoundedCornerShape(12.dp))
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) { content() }
}

@Composable
private fun FilterChipRow(product: Product, filters: Filters, onOpenFilters: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState())
            .padding(start = 18.dp, end = 18.dp, bottom = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(7.dp)
    ) {
        FilterPill(label = "Filters", selected = false, onClick = onOpenFilters, icon = true)
        FilterPill(filters.model ?: "Any model", filters.model != null, onOpenFilters)
        if (!product.isOneSize) {
            FilterPill(
                filters.size?.let { "Size $it" } ?: "Any size",
                filters.size != null,
                onOpenFilters
            )
        }
        FilterPill(filters.color ?: "Any colour", filters.color != null, onOpenFilters)
        FilterPill(product.brand, selected = true, onClick = onOpenFilters)
        Spacer(Modifier.size(2.dp))
    }
}

@Composable
private fun FilterPill(label: String, selected: Boolean, onClick: () -> Unit, icon: Boolean = false) {
    val colors = PF.colors
    Row(
        modifier = Modifier
            .background(if (selected) colors.accent else colors.surface, RoundedCornerShape(999.dp))
            .border(1.dp, if (selected) colors.accent else colors.line2, RoundedCornerShape(999.dp))
            .clickable(onClick = onClick)
            .padding(horizontal = 12.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        if (icon) {
            Icon(Icons.Default.Tune, contentDescription = null, tint = colors.ink3, modifier = Modifier.size(13.dp))
        }
        Text(
            label,
            color = if (selected) colors.onAccent else colors.ink2,
            fontSize = 12.5.sp,
            fontWeight = FontWeight.SemiBold,
            maxLines = 1
        )
    }
}

@Composable
private fun SummaryLine(ranking: Ranking) {
    val colors = PF.colors
    val text = if (ranking.best == null) {
        "No matching offers in stock"
    } else {
        val n = ranking.live.size
        val tail = if (ranking.unavailable.isNotEmpty()) " · ${ranking.unavailable.size} unavailable" else ""
        "$n matching offer${if (n == 1) "" else "s"} in stock$tail"
    }
    Text(
        text,
        color = colors.ink3,
        fontSize = 12.5.sp,
        modifier = Modifier.padding(start = 18.dp, end = 18.dp, bottom = 12.dp)
    )
}

@Composable
private fun RankHeader(title: String, note: String) {
    val colors = PF.colors
    Row(
        modifier = Modifier.fillMaxWidth().padding(start = 18.dp, end = 18.dp, top = 14.dp, bottom = 6.dp),
        verticalAlignment = Alignment.Bottom
    ) {
        Eyebrow(title, Modifier.weight(1f))
        Text(note, color = colors.ink3, fontSize = 12.sp)
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun BestPriceCard(
    product: Product,
    best: Offer,
    ranking: Ranking,
    onVisitStore: (String) -> Unit
) {
    val colors = PF.colors
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(colors.surface, RoundedCornerShape(20.dp))
            .border(1.5.dp, colors.goodLine, RoundedCornerShape(20.dp))
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier
                .background(colors.goodSoft, RoundedCornerShape(8.dp))
                .padding(horizontal = 10.dp, vertical = 5.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Icon(Icons.Default.Check, contentDescription = null, tint = colors.good, modifier = Modifier.size(12.dp))
            Text(
                "BEST PRICE · ${best.store.uppercase()}",
                style = MaterialTheme.typography.labelSmall,
                color = colors.good
            )
        }

        Spacer(Modifier.height(12.dp))

        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            StoreBadge(best.store)
            Column(Modifier.weight(1f)) {
                Text(best.store, color = colors.ink, fontSize = 15.sp, fontWeight = FontWeight.Bold, maxLines = 1)
                Text(best.shipping, color = colors.ink3, fontSize = 12.sp, maxLines = 1)
            }
            StockPill(best)
        }

        Spacer(Modifier.height(12.dp))

        Row(verticalAlignment = Alignment.Bottom, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(money(best.price), style = MonoLarge, color = colors.ink)
            best.was?.let {
                Text(
                    money(it),
                    style = MonoMedium.copy(textDecoration = TextDecoration.LineThrough),
                    color = colors.ink3,
                    fontSize = 14.sp,
                    modifier = Modifier.padding(bottom = 2.dp)
                )
            }
            Box(Modifier.padding(bottom = 2.dp)) { DiscountPill(best.discountPercent) }
        }

        Spacer(Modifier.height(12.dp))

        FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            SpecChip("Model", best.model)
            SpecChip("Size", best.size)
            SpecChip("Colour", best.color)
            SpecChip("Brand", product.brand)
        }

        if (ranking.saving > 0.0) {
            Spacer(Modifier.height(10.dp))
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                Icon(Icons.Default.KeyboardArrowUp, contentDescription = null, tint = colors.good, modifier = Modifier.size(13.dp))
                Text(
                    "You save ${money(ranking.saving)} against the priciest matching store",
                    color = colors.good,
                    fontSize = 12.5.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }

        Spacer(Modifier.height(12.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .background(colors.accent, RoundedCornerShape(14.dp))
                .clickable { onVisitStore(best.store) },
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Text("Go to ${best.store}", color = colors.onAccent, fontSize = 15.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.size(8.dp))
            Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, tint = colors.onAccent, modifier = Modifier.size(15.dp))
        }
    }
}

@Composable
private fun SpecChip(label: String, value: String) {
    val colors = PF.colors
    Row(
        modifier = Modifier
            .background(colors.surface2, RoundedCornerShape(8.dp))
            .border(1.dp, colors.line, RoundedCornerShape(8.dp))
            .padding(horizontal = 9.dp, vertical = 4.dp),
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Text(label, color = colors.ink2, fontSize = 11.5.sp)
        Text(value, color = colors.ink, fontSize = 11.5.sp, fontWeight = FontWeight.SemiBold)
    }
}

@Composable
fun OfferRow(
    offer: Offer,
    referencePrice: Double,
    dimmed: Boolean = false,
    onClick: () -> Unit
) {
    val colors = PF.colors
    val delta = offer.price - referencePrice
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(colors.surface2, RoundedCornerShape(16.dp))
            .border(1.dp, colors.line, RoundedCornerShape(16.dp))
            .clickable(onClick = onClick)
            .padding(horizontal = 14.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        StoreBadge(offer.store)
        Column(Modifier.weight(1f)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    offer.store,
                    color = if (dimmed) colors.ink2 else colors.ink,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                DiscountPill(offer.discountPercent, small = true)
            }
            Text(
                "${offer.size} · ${offer.color} · ${offer.shipping}",
                color = colors.ink3,
                fontSize = 11.5.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
        Column(horizontalAlignment = Alignment.End) {
            Text(money(offer.price), style = MonoMedium, color = if (dimmed) colors.ink2 else colors.ink)
            Text(
                when {
                    !offer.isBuyable -> "Unavailable"
                    delta > 0.0 -> "+${money(delta)}"
                    else -> "cheapest"
                },
                color = colors.ink3,
                fontSize = 11.5.sp
            )
        }
    }
}

@Composable
fun GhostButton(label: String, onClick: () -> Unit) {
    val colors = PF.colors
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, colors.line2, RoundedCornerShape(11.dp))
            .clickable(onClick = onClick)
            .padding(vertical = 11.dp),
        horizontalArrangement = Arrangement.Center
    ) {
        Text(label, color = colors.ink, fontSize = 13.5.sp, fontWeight = FontWeight.SemiBold)
    }
}

@Composable
private fun NoMatches(product: Product, onClearFilters: () -> Unit) {
    val colors = PF.colors
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 14.dp, vertical = 24.dp)
            .border(1.dp, colors.line2, RoundedCornerShape(18.dp))
            .padding(horizontal = 20.dp, vertical = 26.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Nothing available with these filters", style = MaterialTheme.typography.titleSmall, color = colors.ink)
        Spacer(Modifier.height(6.dp))
        Text(
            "No store has ${product.name} in this exact combination right now. Loosen one filter to see what is in stock.",
            color = colors.ink2,
            fontSize = 13.5.sp
        )
        Spacer(Modifier.height(14.dp))
        GhostButton("Clear filters", onClearFilters)
    }
}
