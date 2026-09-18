package com.pricefinder.app.ui.screens

import androidx.compose.foundation.background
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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.outlined.NotificationsNone
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.pricefinder.app.model.Product
import com.pricefinder.app.model.Ranking
import com.pricefinder.app.ui.components.IconCircle
import com.pricefinder.app.ui.components.StoreRow
import com.pricefinder.app.ui.components.money
import com.pricefinder.app.ui.theme.MonoMedium
import com.pricefinder.app.ui.theme.PF

@Composable
fun DetailScreen(
    product: Product,
    ranking: Ranking,
    onBack: () -> Unit,
    onAlert: () -> Unit,
    onVisitStore: (String) -> Unit
) {
    val colors = PF.colors
    val hue = PF.hue(product.category)
    val all = ranking.live + ranking.unavailable

    Column(Modifier.fillMaxSize()) {
        Row(
            Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconCircle(Icons.AutoMirrored.Outlined.ArrowBack, "Back", onBack)
            Text(
                "Price breakdown",
                color = colors.ink,
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.weight(1f).padding(horizontal = 12.dp)
            )
            IconCircle(Icons.Outlined.NotificationsNone, "Price alert", onAlert)
        }

        if (all.isEmpty()) {
            Text("Change the options to see a breakdown.", color = colors.ink2, modifier = Modifier.padding(24.dp))
            return@Column
        }

        val low = all.minOf { it.price }
        val high = all.maxOf { it.price }
        val span = (high - low).coerceAtLeast(0.01)
        val bestPrice = ranking.best?.price ?: low
        val savedFraction = (1.0 - (bestPrice - low) / span).coerceIn(0.0, 1.0).toFloat()

        LazyColumn(Modifier.fillMaxSize()) {
            item {
                Column(
                    Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                        .clip(RoundedCornerShape(28.dp))
                        .background(hue.container)
                        .padding(20.dp)
                ) {
                    Text(product.name, color = hue.onContainer, fontSize = 17.sp, fontWeight = FontWeight.Bold, maxLines = 2, overflow = TextOverflow.Ellipsis)
                    Spacer(Modifier.height(14.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(20.dp)) {
                        SpreadStat("Lowest", money(low), hue.content, hue.onContainer)
                        SpreadStat("Highest", money(high), hue.content, hue.onContainer)
                        SpreadStat("Gap", money(high - low), hue.content, hue.onContainer)
                    }
                    Spacer(Modifier.height(16.dp))
                    SavingsBar(savedFraction)
                    Spacer(Modifier.height(8.dp))
                    Text(
                        "Green is what you avoid paying by buying at ${ranking.best?.store ?: "the cheapest store"}.",
                        color = hue.content,
                        fontSize = 12.5.sp
                    )
                }
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(start = 20.dp, end = 20.dp, top = 18.dp, bottom = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Every listing", color = colors.ink, fontSize = 16.sp, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                    Text("${all.size} listings", color = colors.ink3, fontSize = 13.sp)
                }
            }

            items(all) { offer ->
                Box(Modifier.padding(vertical = 4.dp)) {
                    StoreRow(offer = offer, referencePrice = low, dimmed = !offer.isBuyable) { onVisitStore(offer.store) }
                }
            }

            item { Spacer(Modifier.height(24.dp)) }
        }
    }
}

@Composable
private fun SpreadStat(label: String, value: String, labelColor: Color, valueColor: Color) {
    Column {
        Text(label, color = labelColor, fontSize = 12.sp)
        Text(value, style = MonoMedium, color = valueColor, fontSize = 15.sp)
    }
}

@Composable
private fun SavingsBar(fraction: Float) {
    val colors = PF.colors
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(10.dp)
            .background(colors.surface, RoundedCornerShape(999.dp))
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
