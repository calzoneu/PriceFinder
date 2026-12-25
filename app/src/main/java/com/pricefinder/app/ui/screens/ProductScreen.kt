package com.pricefinder.app.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.Check
import androidx.compose.material.icons.outlined.KeyboardArrowDown
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconToggleButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.pricefinder.app.model.Facets
import com.pricefinder.app.model.Filters
import com.pricefinder.app.model.Offer
import com.pricefinder.app.model.Product
import com.pricefinder.app.model.Ranking
import com.pricefinder.app.model.Stock
import com.pricefinder.app.ui.components.ProductPhoto
import com.pricefinder.app.ui.components.money
import com.pricefinder.app.ui.components.swatchFor
import com.pricefinder.app.ui.theme.PF

@Composable
fun ProductScreen(
    product: Product,
    facets: Facets,
    filters: Filters,
    ranking: Ranking,
    soldOutCount: Int,
    showingSoldOut: Boolean,
    isSaved: Boolean,
    onBack: () -> Unit,
    onSaved: () -> Unit,
    onModel: (String?) -> Unit,
    onSize: (String?) -> Unit,
    onColor: (String?) -> Unit,
    onClearFilters: () -> Unit,
    onToggleSoldOut: () -> Unit,
    onBreakdown: () -> Unit,
    onVisitStore: (Offer) -> Unit
) {
    val best = ranking.best
    val others = ranking.live.drop(1)

    Column(Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally) {
        OfferToolbar("Compare prices", isSaved, onBack, onSaved)
        LazyColumn(
            modifier = Modifier.widthIn(max = 720.dp).fillMaxWidth().weight(1f),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(0.dp)
        ) {
            item { ProductIntro(product) }
            item {
                VariantFilters(
                    product, facets, filters, onModel, onColor, onSize, onClearFilters
                )
            }
            if (best == null) {
                item { NoMatches(filters.activeCount > 0) }
            } else {
                item { BestPriceSummary(best, ranking.saving, onVisitStore) }
                if (others.isNotEmpty()) {
                    item { OfferSection("Other offers", modifier = Modifier.padding(top = 20.dp, bottom = 4.dp)) }
                    items(others) { offer ->
                        ComparedOffer(offer, best.price) { onVisitStore(offer) }
                    }
                }
            }

            if (showingSoldOut && ranking.unavailable.isNotEmpty()) {
                item { OfferSection("Sold out", modifier = Modifier.padding(top = 20.dp, bottom = 4.dp)) }
                items(ranking.unavailable) { offer ->
                    ComparedOffer(offer, referencePrice = null) { onVisitStore(offer) }
                }
            }

            if (soldOutCount > 0) {
                item {
                    TextButton(
                        onClick = onToggleSoldOut,
                        modifier = Modifier.heightIn(min = PF.tap).padding(top = 8.dp),
                        colors = ButtonDefaults.textButtonColors(contentColor = PF.colors.ink)
                    ) {
                        Text(
                            if (showingSoldOut) "Hide sold-out offers"
                            else "Show $soldOutCount sold-out ${if (soldOutCount == 1) "offer" else "offers"}"
                        )
                    }
                }
            }
        }
        if (best != null || soldOutCount > 0) {
            Surface(color = PF.colors.paper, modifier = Modifier.fillMaxWidth()) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    HorizontalDivider(color = PF.colors.line)
                    Button(
                        onClick = onBreakdown,
                        shape = PF.shape,
                        modifier = Modifier.widthIn(max = 720.dp).fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 8.dp).heightIn(min = PF.tap)
                    ) {
                        Text("See price breakdown")
                    }
                }
            }
        }
    }
}

@Composable
internal fun OfferToolbar(
    title: String,
    isSaved: Boolean,
    onBack: () -> Unit,
    onSaved: () -> Unit
) {
    val colors = PF.colors
    Row(
        modifier = Modifier.widthIn(max = 720.dp).fillMaxWidth().padding(horizontal = 8.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = onBack, modifier = Modifier.size(48.dp)) {
            Icon(Icons.AutoMirrored.Outlined.ArrowBack, "Back", tint = colors.ink)
        }
        Text(
            title,
            style = MaterialTheme.typography.titleMedium,
            color = colors.ink,
            modifier = Modifier.weight(1f).padding(horizontal = 8.dp).semantics { heading() }
        )
        IconToggleButton(
            checked = isSaved,
            onCheckedChange = { onSaved() },
            modifier = Modifier.size(48.dp)
        ) {
            Icon(
                if (isSaved) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
                contentDescription = if (isSaved) "Remove from saved products" else "Save product",
                tint = colors.ink
            )
        }
    }
}

@Composable
private fun ProductIntro(product: Product) {
    val colors = PF.colors
    val uriHandler = LocalUriHandler.current

    Column(Modifier.padding(bottom = 12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(
            "${product.brand} · ${product.category.label}",
            style = MaterialTheme.typography.labelLarge,
            color = colors.ink2
        )
        Text(
            product.name,
            color = colors.ink,
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.semantics { heading() }
        )
        product.image?.let { image ->
            var linkError by remember { mutableStateOf(false) }
            var failed by remember(image) { mutableStateOf(false) }
            var attempt by remember(image) { mutableIntStateOf(0) }
            key(attempt) {
                ProductPhoto(
                    product = product,
                    modifier = Modifier
                        .padding(top = 4.dp)
                        .fillMaxWidth()
                        .height(120.dp)
                        .clip(PF.shape)
                        .background(colors.surface2),
                    onFailure = { failed = true }
                )
            }
            if (failed) {
                TextButton(
                    onClick = {
                        failed = false
                        attempt++
                    },
                    modifier = Modifier.heightIn(min = PF.tap),
                    colors = ButtonDefaults.textButtonColors(contentColor = colors.ink2)
                ) {
                    Text("Photo unavailable · Retry")
                }
            } else TextButton(
                onClick = {
                    try {
                        uriHandler.openUri(image.source)
                    } catch (_: IllegalArgumentException) {
                        linkError = true
                    }
                },
                modifier = Modifier.heightIn(min = PF.tap),
                contentPadding = PaddingValues(horizontal = 0.dp, vertical = 8.dp),
                colors = ButtonDefaults.textButtonColors(contentColor = colors.ink2)
            ) {
                Text("Example photo · ${image.credit}", style = MaterialTheme.typography.bodySmall)
            }
            if (linkError) Text("No browser available to open photo credits.", color = colors.critical)
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun VariantFilters(
    product: Product,
    facets: Facets,
    filters: Filters,
    onModel: (String?) -> Unit,
    onColor: (String?) -> Unit,
    onSize: (String?) -> Unit,
    onClear: () -> Unit
) {
    Column {
        HorizontalDivider(color = PF.colors.line)
        FlowRow(
            modifier = Modifier.padding(vertical = 4.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            VariantPicker("Model", facets.models, filters.model, onPick = onModel)
            VariantPicker("Colour", facets.colors, filters.color, swatches = true, onPick = onColor)
            if (!product.isOneSize) {
                VariantPicker("Size", facets.sizes, filters.size, onPick = onSize)
            }
            if (filters.activeCount > 0) {
                TextButton(
                    onClick = onClear,
                    modifier = Modifier.heightIn(min = PF.tap),
                    colors = ButtonDefaults.textButtonColors(contentColor = PF.colors.ink2)
                ) {
                    Text("Clear options", style = MaterialTheme.typography.bodySmall)
                }
            }
        }
        HorizontalDivider(color = PF.colors.line)
    }
}

@Composable
private fun VariantPicker(
    name: String,
    options: List<String>,
    selected: String?,
    swatches: Boolean = false,
    onPick: (String?) -> Unit
) {
    val colors = PF.colors
    var open by remember { mutableStateOf(false) }
    Box {
        TextButton(
            onClick = { open = true },
            modifier = Modifier.heightIn(min = PF.tap).semantics {
                stateDescription = if (open) "Expanded" else "Collapsed"
            },
            shape = PF.shape,
            colors = ButtonDefaults.textButtonColors(contentColor = colors.ink),
            contentPadding = PaddingValues(horizontal = 4.dp, vertical = 8.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    if (selected != null) "$name: $selected" else "Any ${name.lowercase()}",
                    modifier = Modifier.weight(1f, fill = false),
                    fontWeight = if (selected != null) FontWeight.SemiBold else FontWeight.Normal
                )
                Icon(Icons.Outlined.KeyboardArrowDown, null, modifier = Modifier.size(20.dp))
            }
        }
        DropdownMenu(expanded = open, onDismissRequest = { open = false }, containerColor = colors.surface) {
            PickerItem("Any ${name.lowercase()}", selected == null) {
                open = false
                onPick(null)
            }
            options.forEach { value ->
                PickerItem(value, selected == value, if (swatches) swatchFor(value) else null) {
                    open = false
                    onPick(value)
                }
            }
        }
    }
}

@Composable
private fun PickerItem(text: String, checked: Boolean, swatch: Color? = null, onClick: () -> Unit) {
    val colors = PF.colors
    DropdownMenuItem(
        text = { Text(text, color = colors.ink) },
        onClick = onClick,
        modifier = Modifier.semantics { stateDescription = if (checked) "Selected" else "Not selected" },
        leadingIcon = swatch?.let { colour ->
            { Surface(modifier = Modifier.size(16.dp), shape = CircleShape, color = colour, border = BorderStroke(1.dp, colors.line2)) {} }
        },
        trailingIcon = if (checked) {
            { Icon(Icons.Outlined.Check, null, tint = colors.ink) }
        } else null
    )
}

@Composable
private fun BestPriceSummary(best: Offer, saving: Double, onVisitStore: (Offer) -> Unit) {
    val colors = PF.colors
    Column(
        Modifier.fillMaxWidth().padding(top = 24.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        OfferSection("Lowest available price")
        Text(
            money(best.price),
            color = colors.ink,
            style = MaterialTheme.typography.headlineLarge,
            modifier = Modifier.semantics { liveRegion = LiveRegionMode.Polite }
        )
        best.was?.takeIf { it > best.price }?.let { previous ->
            Text(
                "Previously ${money(previous)}",
                color = colors.ink2,
                style = MaterialTheme.typography.bodySmall
            )
        }
        DemoPricing()
        Text(best.store, style = MaterialTheme.typography.titleMedium, color = colors.ink, modifier = Modifier.padding(top = 8.dp))
        Text(best.variantLabel(), style = MaterialTheme.typography.bodyMedium, color = colors.ink2)
        Text(best.shipping, style = MaterialTheme.typography.bodySmall, color = colors.ink2)
        if (best.stock == Stock.LOW) {
            Text(best.note.ifBlank { "Low stock" }, style = MaterialTheme.typography.bodySmall, color = colors.warn)
        }
        if (saving > 0.005) {
            Text(
                "${money(saving)} below the highest available price",
                style = MaterialTheme.typography.bodySmall,
                color = colors.ink2
            )
        }
        OfferTextAction("Offer details") { onVisitStore(best) }
    }
}

@Composable
internal fun ComparedOffer(
    offer: Offer,
    referencePrice: Double?,
    isLowest: Boolean = false,
    onClick: () -> Unit
) {
    val colors = PF.colors
    Column(Modifier.fillMaxWidth()) {
        HorizontalDivider(color = colors.line)
        BoxWithConstraints(
            Modifier.clickable(role = Role.Button, onClickLabel = "View offer details", onClick = onClick)
                .padding(vertical = 14.dp)
        ) {
            val stack = maxWidth / LocalDensity.current.fontScale < 220.dp
            val listing: @Composable () -> Unit = {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(offer.store, style = MaterialTheme.typography.titleSmall, color = colors.ink)
                    Text(offer.variantLabel(), style = MaterialTheme.typography.bodyMedium, color = colors.ink2)
                    when (offer.stock) {
                        Stock.IN -> Text(offer.shipping, style = MaterialTheme.typography.bodySmall, color = colors.ink2)
                        Stock.LOW -> Text(offer.note.ifBlank { "Low stock" }, style = MaterialTheme.typography.bodySmall, color = colors.warn)
                        Stock.OUT -> Text("Sold out", style = MaterialTheme.typography.bodySmall, color = colors.critical)
                    }
                }
            }
            val amount: @Composable () -> Unit = {
                Column(
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                    horizontalAlignment = if (stack) Alignment.Start else Alignment.End
                ) {
                    Text(money(offer.price), style = MaterialTheme.typography.titleMedium, color = colors.ink)
                    val difference = referencePrice?.let { offer.price - it }
                    if (isLowest || difference != null && difference > 0.005) {
                        Text(
                            if (isLowest) "Lowest price" else "+${money(requireNotNull(difference))}",
                            style = MaterialTheme.typography.bodySmall,
                            color = colors.ink2
                        )
                    }
                }
            }
            if (stack) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    listing()
                    amount()
                }
            } else {
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Box(Modifier.weight(1f)) { listing() }
                    amount()
                }
            }
        }
    }
}

private fun Offer.variantLabel(): String = "$model · $color · ${if (size == "One size") size else "Size $size"}"

@Composable
internal fun OfferSection(title: String, modifier: Modifier = Modifier) {
    val colors = PF.colors
    Text(
        title,
        color = colors.ink,
        style = MaterialTheme.typography.titleMedium,
        modifier = modifier.semantics { heading() }
    )
}

@Composable
internal fun DemoPricing() {
    Text(
        "Demo pricing and stock",
        style = MaterialTheme.typography.bodySmall,
        color = PF.colors.ink2
    )
}

@Composable
internal fun OfferTextAction(label: String, onClick: () -> Unit) {
    TextButton(
        onClick = onClick,
        modifier = Modifier.heightIn(min = PF.tap),
        shape = PF.shape,
        contentPadding = PaddingValues(horizontal = 0.dp, vertical = 8.dp),
        colors = ButtonDefaults.textButtonColors(contentColor = PF.colors.ink)
    ) {
        Text(label, textDecoration = TextDecoration.Underline)
    }
}

@Composable
private fun NoMatches(hasFilters: Boolean) {
    Column(
        Modifier.fillMaxWidth().padding(top = 24.dp).semantics { liveRegion = LiveRegionMode.Polite },
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        OfferSection("No in-stock offers")
        Text(
            if (hasFilters) "Change an option or select Clear options to see other offers."
            else "There are currently no available offers for this product.",
            style = MaterialTheme.typography.bodyMedium,
            color = PF.colors.ink2
        )
        DemoPricing()
    }
}
