package com.pricefinder.app.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.pricefinder.app.model.Offer
import com.pricefinder.app.model.Product
import com.pricefinder.app.model.Ranking
import com.pricefinder.app.ui.components.money
import com.pricefinder.app.ui.theme.PF

@Composable
fun DetailScreen(
    product: Product,
    ranking: Ranking,
    isSaved: Boolean,
    onBack: () -> Unit,
    onSaved: () -> Unit,
    onVisitStore: (Offer) -> Unit
) {
    val colors = PF.colors
    val best = ranking.best
    val highest = ranking.highest

    Column(Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally) {
        OfferToolbar("Price breakdown", isSaved, onBack, onSaved)
        LazyColumn(
            modifier = Modifier.widthIn(max = 720.dp).fillMaxWidth().weight(1f),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        product.name,
                        style = MaterialTheme.typography.headlineMedium,
                        color = colors.ink,
                        modifier = Modifier.semantics { heading() }
                    )
                    DemoPricing()
                }
            }
            if (best != null && highest != null) {
                item { PriceRange(best, highest, ranking.saving) }
                item {
                    OfferSection(
                        "Available offers",
                        "${ranking.live.size} ${if (ranking.live.size == 1) "offer" else "offers"} · Lowest price first"
                    )
                }
                items(ranking.live) { offer ->
                    ComparedOffer(offer, best.price, isLowest = offer.price == best.price) { onVisitStore(offer) }
                }
            } else {
                item {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = OfferShape,
                        color = colors.surface,
                        border = BorderStroke(1.dp, colors.line)
                    ) {
                        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            OfferSection("No in-stock offers")
                            Text(
                                "Go back to change your options.",
                                color = colors.ink2,
                                style = MaterialTheme.typography.bodyMedium
                            )
                            OfferOutlineButton("Back to options", onBack)
                        }
                    }
                }
            }
            if (ranking.unavailable.isNotEmpty()) {
                item {
                    OfferSection(
                        "Sold out",
                        "${ranking.unavailable.size} ${if (ranking.unavailable.size == 1) "offer" else "offers"}"
                    )
                }
                items(ranking.unavailable) { offer ->
                    ComparedOffer(offer, referencePrice = null) { onVisitStore(offer) }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun PriceRange(best: Offer, highest: Offer, saving: Double) {
    val colors = PF.colors
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = colors.accentSoft,
        shape = OfferShape,
        border = BorderStroke(1.dp, colors.line2)
    ) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text("Lowest available price", color = colors.accent, style = MaterialTheme.typography.titleSmall)
                Text(money(best.price), color = colors.ink, style = MaterialTheme.typography.headlineLarge)
                Text(best.store, color = colors.ink2, style = MaterialTheme.typography.bodyMedium)
            }
            if (saving > 0.005) {
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(24.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    PriceStat("Highest available price", money(highest.price))
                    PriceStat("Price difference", money(saving))
                }
            }
        }
    }
}

@Composable
private fun PriceStat(label: String, value: String) {
    val colors = PF.colors
    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
        Text(label, color = colors.ink2, style = MaterialTheme.typography.bodySmall)
        Text(value, color = colors.ink, style = MaterialTheme.typography.titleMedium)
    }
}
