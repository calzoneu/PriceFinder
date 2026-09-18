package com.pricefinder.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.automirrored.outlined.ArrowForward
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.Check
import androidx.compose.material.icons.outlined.KeyboardArrowDown
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.pricefinder.app.model.Facets
import com.pricefinder.app.model.Filters
import com.pricefinder.app.model.Offer
import com.pricefinder.app.model.Product
import com.pricefinder.app.model.Ranking
import com.pricefinder.app.model.Stock
import com.pricefinder.app.ui.components.DiscountPill
import com.pricefinder.app.ui.components.GhostButton
import com.pricefinder.app.ui.components.IconCircle
import com.pricefinder.app.ui.components.ProductPhoto
import com.pricefinder.app.ui.components.StoreBadge
import com.pricefinder.app.ui.components.StoreRow
import com.pricefinder.app.ui.components.money
import com.pricefinder.app.ui.components.swatchFor
import com.pricefinder.app.ui.theme.MonoLarge
import com.pricefinder.app.ui.theme.MonoMedium
import com.pricefinder.app.ui.theme.PF

@Composable
fun ProductScreen(
    product: Product,
    facets: Facets,
    filters: Filters,
    ranking: Ranking,
    soldOutCount: Int,
    showingSoldOut: Boolean,
    onBack: () -> Unit,
    onSaved: () -> Unit,
    onModel: (String?) -> Unit,
    onSize: (String?) -> Unit,
    onColor: (String?) -> Unit,
    onClearFilters: () -> Unit,
    onToggleSoldOut: () -> Unit,
    onBreakdown: () -> Unit,
    onVisitStore: (String) -> Unit
) {
    val colors = PF.colors
    val best = ranking.best

    Column(Modifier.fillMaxSize()) {
        LazyColumn(Modifier.weight(1f)) {
            item { Header(product, onBack, onSaved) }

            item {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.padding(top = 16.dp)
                ) {
                    if (!product.isOneSize) {
                        item { VariantPicker(filters.size?.let { "Size $it" }, "Any size", facets.sizes, false, filters.size, onSize) }
                    }
                    item { VariantPicker(filters.color, "Any colour", facets.colors, true, filters.color, onColor) }
                    item { VariantPicker(filters.model, "Any model", facets.models, false, filters.model, onModel) }
                }
            }

            if (best == null) {
                item { NoMatches(product, onClearFilters) }
            } else {
                item { BestPriceCard(best, ranking) }

                val others = ranking.live.drop(1)
                if (others.isNotEmpty()) {
                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(start = 20.dp, end = 20.dp, top = 24.dp, bottom = 10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                "${others.size} other store${if (others.size == 1) "" else "s"}",
                                color = colors.ink,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.weight(1f)
                            )
                            Text("Cheapest first", color = colors.ink3, fontSize = 13.sp)
                        }
                    }
                    items(others) { offer ->
                        Box(Modifier.padding(vertical = 4.dp)) {
                            StoreRow(offer, best.price) { onVisitStore(offer.store) }
                        }
                    }
                }
            }

            if (showingSoldOut && ranking.unavailable.isNotEmpty()) {
                item {
                    Text(
                        "Sold out",
                        color = colors.ink,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(start = 20.dp, end = 20.dp, top = 20.dp, bottom = 10.dp)
                    )
                }
                items(ranking.unavailable) { offer ->
                    Box(Modifier.padding(vertical = 4.dp)) {
                        StoreRow(offer, offer.price, dimmed = true) { onVisitStore(offer.store) }
                    }
                }
            }

            if (soldOutCount > 0) {
                item {
                    Text(
                        if (showingSoldOut) "Hide sold-out stores"
                        else "Show $soldOutCount sold-out store${if (soldOutCount == 1) "" else "s"}",
                        color = colors.ink2,
                        fontSize = 13.5.sp,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(onClick = onToggleSoldOut)
                            .padding(vertical = 16.dp),
                        textAlign = TextAlign.Center
                    )
                }
            }

            if (best != null) {
                item { GhostButton("See price breakdown", onBreakdown, Modifier.padding(horizontal = 20.dp, vertical = 8.dp)) }
            }
            item { Spacer(Modifier.height(20.dp)) }
        }

        if (best != null) BottomBar(best, onVisitStore)
    }
}

@Composable
private fun Header(product: Product, onBack: () -> Unit, onSaved: () -> Unit) {
    val hue = PF.hue(product.category)
    val colors = PF.colors
    val uriHandler = LocalUriHandler.current
    val image = product.image

    Column(
        Modifier
            .fillMaxWidth()
            .background(hue.container, RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp))
            .padding(bottom = 20.dp)
    ) {
        Row(Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 8.dp)) {
            IconCircle(Icons.AutoMirrored.Outlined.ArrowBack, "Back", onBack, background = colors.surface.copy(alpha = 0.6f), tint = hue.onContainer)
            Spacer(Modifier.weight(1f))
            IconCircle(Icons.Outlined.BookmarkBorder, "Save", onSaved, background = colors.surface.copy(alpha = 0.6f), tint = hue.onContainer)
        }

        ProductPhoto(
            product = product,
            modifier = Modifier
                .padding(horizontal = 20.dp)
                .fillMaxWidth()
                .aspectRatio(if (image != null) 4f / 3f else 2.2f)
                .clip(RoundedCornerShape(24.dp))
                .background(if (image != null) colors.surface else Color.Transparent)
        )
        if (image != null) {
            Text(
                "Photo: ${image.credit}",
                color = hue.content,
                fontSize = 11.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier
                    .padding(horizontal = 20.dp)
                    .clickable { uriHandler.openUri(image.source) }
                    .padding(top = 6.dp)
            )
        }

        Text(
            "${product.brand} · ${product.category.label}",
            color = hue.content,
            fontSize = 13.sp,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(start = 20.dp, end = 20.dp, top = 14.dp)
        )
        Text(
            product.name,
            style = MaterialTheme.typography.headlineMedium,
            color = hue.onContainer,
            modifier = Modifier.padding(horizontal = 20.dp)
        )
    }
}

@Composable
private fun VariantPicker(
    label: String?,
    anyLabel: String,
    options: List<String>,
    swatches: Boolean,
    selected: String?,
    onPick: (String?) -> Unit
) {
    val colors = PF.colors
    var open by remember { mutableStateOf(false) }
    Box {
        Row(
            modifier = Modifier
                .clip(RoundedCornerShape(999.dp))
                .background(colors.surface)
                .border(1.dp, if (selected != null) colors.ink3 else colors.line, RoundedCornerShape(999.dp))
                .clickable { open = true }
                .padding(start = 14.dp, end = 10.dp, top = 9.dp, bottom = 9.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            if (swatches && selected != null) {
                Box(Modifier.size(12.dp).background(swatchFor(selected), CircleShape).border(1.dp, colors.line2, CircleShape))
            }
            Text(label ?: anyLabel, color = colors.ink, fontSize = 13.5.sp, fontWeight = FontWeight.SemiBold, maxLines = 1)
            Icon(Icons.Outlined.KeyboardArrowDown, contentDescription = null, tint = colors.ink3, modifier = Modifier.size(18.dp))
        }
        DropdownMenu(
            expanded = open,
            onDismissRequest = { open = false },
            containerColor = colors.surface
        ) {
            PickerItem(anyLabel, selected == null, null) { onPick(null); open = false }
            options.forEach { value ->
                PickerItem(value, selected == value, if (swatches) swatchFor(value) else null) {
                    onPick(value); open = false
                }
            }
        }
    }
}

@Composable
private fun PickerItem(text: String, checked: Boolean, swatch: Color?, onClick: () -> Unit) {
    val colors = PF.colors
    DropdownMenuItem(
        text = { Text(text, color = colors.ink, fontWeight = if (checked) FontWeight.Bold else FontWeight.Normal) },
        onClick = onClick,
        leadingIcon = swatch?.let {
            { Box(Modifier.size(16.dp).background(it, CircleShape).border(1.dp, colors.line2, CircleShape)) }
        },
        trailingIcon = if (checked) {
            { Icon(Icons.Outlined.Check, contentDescription = null, tint = colors.good) }
        } else null
    )
}

@Composable
private fun BestPriceCard(best: Offer, ranking: Ranking) {
    val colors = PF.colors
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 16.dp, end = 16.dp, top = 16.dp)
            .clip(RoundedCornerShape(28.dp))
            .background(colors.goodSoft)
            .padding(18.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                "Best price",
                color = colors.surface,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .clip(RoundedCornerShape(999.dp))
                    .background(colors.good)
                    .padding(horizontal = 10.dp, vertical = 4.dp)
            )
            Spacer(Modifier.weight(1f))
            if (ranking.saving > 0.005) {
                Text("Save ${money(ranking.saving)} vs highest", color = colors.good, fontSize = 12.5.sp, fontWeight = FontWeight.SemiBold)
            }
        }
        Spacer(Modifier.height(14.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(money(best.price), style = MonoLarge, color = colors.ink)
                Text(
                    "${best.store} · ${best.shipping}",
                    color = colors.good,
                    fontSize = 13.5.sp,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            StoreBadge(best.store, size = 48.dp)
        }
        if (best.was != null || best.stock == Stock.LOW) {
            Spacer(Modifier.height(10.dp))
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                best.was?.let {
                    Text(
                        money(it),
                        style = MonoMedium.copy(textDecoration = TextDecoration.LineThrough),
                        color = colors.ink3,
                        fontSize = 13.sp
                    )
                    DiscountPill(best.discountPercent, small = true)
                }
                if (best.stock == Stock.LOW) {
                    Text(best.note.ifBlank { "Low stock" }, color = colors.warn, fontSize = 12.5.sp, fontWeight = FontWeight.SemiBold)
                }
            }
        }
    }
}

@Composable
private fun BottomBar(best: Offer, onVisitStore: (String) -> Unit) {
    val colors = PF.colors
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(colors.surface)
            .padding(horizontal = 20.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(Modifier.weight(1f)) {
            Text("Lowest price", color = colors.ink3, fontSize = 12.sp)
            Text(money(best.price), style = MonoMedium, color = colors.ink)
        }
        Row(
            modifier = Modifier
                .widthIn(max = 230.dp)
                .clip(RoundedCornerShape(999.dp))
                .background(colors.accent)
                .clickable { onVisitStore(best.store) }
                .padding(horizontal = 20.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                "Go to ${best.store}",
                color = colors.onAccent,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f, fill = false)
            )
            Icon(Icons.AutoMirrored.Outlined.ArrowForward, contentDescription = null, tint = colors.onAccent, modifier = Modifier.size(18.dp))
        }
    }
}

@Composable
private fun NoMatches(product: Product, onClearFilters: () -> Unit) {
    val colors = PF.colors
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .clip(RoundedCornerShape(24.dp))
            .background(colors.surface)
            .padding(22.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Not in stock in this combination", color = colors.ink, fontSize = 16.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(6.dp))
        Text(
            "No store has ${product.name} with these options right now. Change one to see what's available.",
            color = colors.ink2,
            fontSize = 13.5.sp
        )
        Spacer(Modifier.height(14.dp))
        GhostButton("Clear options", onClearFilters)
    }
}
