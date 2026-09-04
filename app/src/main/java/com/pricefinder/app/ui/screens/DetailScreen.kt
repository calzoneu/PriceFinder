package com.pricefinder.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.pricefinder.app.model.Product
import com.pricefinder.app.model.Ranking
import com.pricefinder.app.ui.components.Eyebrow
import com.pricefinder.app.ui.components.money
import com.pricefinder.app.ui.theme.MonoSmall
import com.pricefinder.app.ui.theme.PF

/**
 * The full spread for the current filter combination: how far apart the stores are,
 * and how much of that gap the winner saves you.
 */
@Composable
fun DetailScreen(
    product: Product,
    ranking: Ranking,
    onBack: () -> Unit,
    onAlert: () -> Unit,
    onVisitStore: (String) -> Unit
) {
    val colors = PF.colors
    val all = ranking.live + ranking.unavailable

    Column(Modifier.fillMaxSize().background(colors.surface)) {
        TopBar(title = "Price breakdown", onBack = onBack, onAction = onAlert)

        if (all.isEmpty()) {
            Text(
                "Adjust your filters to see a breakdown.",
                color = colors.ink2,
                modifier = Modifier.padding(24.dp)
            )
            return@Column
        }

        val low = all.minOf { it.price }
        val high = all.maxOf { it.price }
        val span = (high - low).coerceAtLeast(0.01)
        val bestPrice = ranking.best?.price ?: low
        val savedFraction = (1.0 - (bestPrice - low) / span).coerceIn(0.0, 1.0).toFloat()

        LazyColumn(Modifier.fillMaxSize()) {
            item {
                Box(
                    modifier = Modifier
                        .padding(horizontal = 14.dp)
                        .fillMaxWidth()
                        .height(172.dp)
                        .background(Color(product.tint), RoundedCornerShape(20.dp))
                        .border(1.dp, colors.line, RoundedCornerShape(20.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(product.emoji, fontSize = 74.sp)
                }
            }

            item {
                Column(Modifier.padding(start = 18.dp, end = 18.dp, top = 14.dp)) {
                    Eyebrow("${product.brand} · ${product.category.label}")
                    Spacer(Modifier.height(5.dp))
                    Text(
                        product.name,
                        style = MaterialTheme.typography.headlineMedium,
                        color = colors.ink
                    )
                }
            }

            item {
                Row(
                    modifier = Modifier.padding(start = 18.dp, end = 18.dp, top = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    SpreadStat("Lowest", money(low))
                    SpreadStat("Highest", money(high))
                    SpreadStat("Spread", money(high - low))
                }
            }

            item {
                Column(Modifier.padding(horizontal = 18.dp)) {
                    Spacer(Modifier.height(12.dp))
                    SavingsBar(savedFraction)
                    Spacer(Modifier.height(6.dp))
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text(money(low), style = MonoSmall, color = colors.ink3)
                        Text(money(high), style = MonoSmall, color = colors.ink3)
                    }
                    Spacer(Modifier.height(8.dp))
                    Text(
                        "Green marks what you avoid paying by buying at ${ranking.best?.store ?: "the cheapest store"}.",
                        color = colors.ink3,
                        fontSize = 12.sp
                    )
                }
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(start = 18.dp, end = 18.dp, top = 18.dp, bottom = 6.dp),
                    verticalAlignment = Alignment.Bottom
                ) {
                    Eyebrow("Every matching offer", Modifier.weight(1f))
                    Text("${all.size} listings", color = colors.ink3, fontSize = 12.sp)
                }
            }

            items(all) { offer ->
                Box(Modifier.padding(horizontal = 14.dp, vertical = 5.dp)) {
                    OfferRow(
                        offer = offer,
                        referencePrice = low,
                        dimmed = !offer.isBuyable
                    ) { onVisitStore(offer.store) }
                }
            }

            item { Spacer(Modifier.height(24.dp)) }
        }
    }
}

@Composable
private fun SpreadStat(label: String, value: String) {
    val colors = PF.colors
    Row(horizontalArrangement = Arrangement.spacedBy(5.dp), verticalAlignment = Alignment.CenterVertically) {
        Text(label, color = colors.ink3, fontSize = 12.5.sp)
        Text(value, style = MonoSmall, color = colors.ink, fontSize = 13.sp)
    }
}

/**
 * Track showing the whole price range, with the portion you avoid paying filled in.
 * The fill sits against the right edge: it runs from the winning price up to the
 * priciest matching store.
 */
@Composable
private fun SavingsBar(fraction: Float) {
    val colors = PF.colors
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(8.dp)
            .background(colors.surface3, RoundedCornerShape(999.dp))
    ) {
        Box(
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .fillMaxWidth(fraction.coerceIn(0.02f, 1f))
                .fillMaxHeight()
                .background(colors.good, RoundedCornerShape(999.dp))
        )
    }
}
