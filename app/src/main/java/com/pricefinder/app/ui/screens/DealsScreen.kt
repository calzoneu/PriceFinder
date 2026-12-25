package com.pricefinder.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.material3.HorizontalDivider
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.pricefinder.app.data.PriceRepository
import com.pricefinder.app.model.Category
import com.pricefinder.app.model.Deal
import com.pricefinder.app.model.Stock
import com.pricefinder.app.ui.components.ProductPhoto
import com.pricefinder.app.ui.components.money
import com.pricefinder.app.ui.theme.PF

private val categoriesWithDeals: List<Category> by lazy {
    Category.entries.filter { PriceRepository.deals(it).isNotEmpty() }
}

@Composable
fun DealsScreen(
    listState: LazyListState,
    deals: List<Deal>,
    category: Category?,
    onCategory: (Category?) -> Unit,
    onOpenProduct: (String) -> Unit
) {
    var choosingCategory by rememberSaveable { mutableStateOf(false) }

    LazyColumn(
        state = listState,
        modifier = Modifier.fillMaxWidth(),
        contentPadding = PaddingValues(horizontal = PF.gutter, vertical = 24.dp),
        verticalArrangement = Arrangement.Top
    ) {
        item(key = "heading") {
            CatalogHeading("Deals", "Demo prices · Largest discounts first")
        }
        item(key = "category") {
            FilterPickerButton(
                label = category?.let { "Category: ${it.label}" } ?: "All categories",
                active = category != null,
                onClick = { choosingCategory = true }
            )
        }
        if (deals.isEmpty()) {
            item(key = "empty") {
                CatalogEmptyState(
                    title = "No deals in this category",
                    message = "Look across all categories for more deals.",
                    action = "Show all deals",
                    onAction = { onCategory(null) }
                )
            }
        }
        items(deals, key = { it.product.id }) { deal ->
            CatalogOfferRow(
                deal,
                showDiscount = true,
                onOpen = { onOpenProduct(deal.product.id) }
            )
        }
    }

    if (choosingCategory) {
        FilterPickerDialog(
            title = "Category",
            allLabel = "All categories",
            options = categoriesWithDeals,
            selected = category,
            label = { it.label },
            onDismiss = { choosingCategory = false },
            onSelect = onCategory
        )
    }
}

internal fun resultCount(count: Int, singular: String): String =
    "$count $singular${if (count == 1) "" else "s"}"

@Composable
internal fun CatalogHeading(title: String, subtitle: String) {
    val colors = PF.colors
    Column(
        modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Text(
            title,
            color = colors.ink,
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.semantics { heading() }
        )
        Text(subtitle, color = colors.ink2, style = MaterialTheme.typography.bodyMedium)
    }
}

@Composable
internal fun CatalogOfferRow(
    deal: Deal,
    onOpen: () -> Unit,
    fromPrice: Boolean = false,
    showDiscount: Boolean = false,
    onRemove: (() -> Unit)? = null
) {
    val colors = PF.colors
    val largeType = LocalDensity.current.fontScale > 1.25f
    val offer = deal.offer
    val description = when {
        showDiscount -> offer.store
        fromPrice || deal.product.isOneSize -> offer.color
        else -> "${offer.color} · ${offer.size}"
    }
    val secondary = when {
        showDiscount -> "−${deal.percent}%"
        offer.stock == Stock.LOW -> "Low stock"
        else -> null
    }
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Row(
            Modifier.weight(1f)
                .clickable(role = Role.Button, onClickLabel = "Compare offers", onClick = onOpen)
                .padding(vertical = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            ProductPhoto(
                deal.product, Modifier.size(58.dp).background(colors.surface2).clearAndSetSemantics {}
            )
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(deal.product.name, color = colors.ink,
                    style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
                Text(description, color = colors.ink3, style = MaterialTheme.typography.bodySmall)
                if (largeType) {
                    Text(money(offer.price), color = colors.ink, style = MaterialTheme.typography.titleMedium)
                    if (secondary != null) Text(secondary, color = colors.ink2, style = MaterialTheme.typography.bodySmall)
                }
            }
            if (!largeType) {
                Column(horizontalAlignment = Alignment.End, verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(money(offer.price), color = colors.ink,
                        style = MaterialTheme.typography.titleMedium.copy(fontFeatureSettings = "tnum"))
                    if (secondary != null) {
                        Text(secondary, color = if (showDiscount) colors.accent else colors.warn,
                            style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }
        if (onRemove != null) {
            IconButton(onClick = onRemove, modifier = Modifier.size(48.dp)) {
                Icon(
                    Icons.Filled.Bookmark,
                    contentDescription = "Remove ${deal.product.name} from saved",
                    tint = colors.accent
                )
            }
        }
    }
    HorizontalDivider(color = colors.line)
}

@Composable
internal fun CatalogEmptyState(
    title: String,
    message: String,
    action: String,
    onAction: () -> Unit
) {
    val colors = PF.colors
    val shape = PF.shape
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 36.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            title,
            color = colors.ink,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold
        )
        Text(message, color = colors.ink2, style = MaterialTheme.typography.bodyMedium)
        Button(
            onClick = onAction,
            modifier = Modifier.heightIn(min = PF.tap),
            shape = shape,
            colors = ButtonDefaults.buttonColors(containerColor = colors.accent, contentColor = colors.onAccent)
        ) {
            Text(action)
        }
    }
}
