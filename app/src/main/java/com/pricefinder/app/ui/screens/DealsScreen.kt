package com.pricefinder.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.ui.draw.clip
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
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        item(key = "heading") {
            CatalogHeading("Deals", "Biggest markdowns in the demo catalog")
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
    val shape = PF.shape
    val (stockLabel, stockColor) = when (deal.offer.stock) {
        Stock.IN -> "In stock" to colors.good
        Stock.LOW -> "Low stock" to colors.warn
        Stock.OUT -> "Sold out" to colors.critical
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(shape)
            .background(colors.surface)
            .border(1.dp, colors.line, shape),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            modifier = Modifier
                .weight(1f)
                .heightIn(min = 72.dp)
                .clickable(role = Role.Button, onClickLabel = "Compare offers", onClick = onOpen)
                .padding(start = 8.dp, end = if (onRemove == null) 12.dp else 0.dp, top = 8.dp, bottom = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            ProductPhoto(
                product = deal.product,
                modifier = Modifier
                    .size(64.dp)
                    .clip(shape)
                    .background(colors.surface2)
                    .clearAndSetSemantics {}
            )
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    deal.product.name,
                    color = colors.ink,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    if (showDiscount) deal.product.category.label else
                        listOfNotNull(deal.offer.color, deal.offer.size.takeUnless { fromPrice || deal.product.isOneSize })
                            .joinToString(" · "),
                    color = colors.ink2,
                    style = MaterialTheme.typography.bodySmall
                )
                if (showDiscount) {
                    Text(deal.offer.store, color = colors.ink2, style = MaterialTheme.typography.bodySmall)
                }
            }
            Column(
                horizontalAlignment = Alignment.End,
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                if (fromPrice) {
                    Text("From", color = colors.ink2, style = MaterialTheme.typography.labelSmall)
                }
                Text(
                    money(deal.offer.price),
                    color = colors.accent,
                    style = MaterialTheme.typography.titleMedium.copy(fontFeatureSettings = "tnum"),
                    fontWeight = FontWeight.Bold
                )
                Text(stockLabel, color = stockColor, style = MaterialTheme.typography.bodySmall)
                if (showDiscount && deal.percent > 0) {
                    Text(
                        "−${deal.percent}%",
                        color = colors.critical,
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.SemiBold
                    )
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
            .border(1.dp, colors.line, shape)
            .background(colors.surface, shape)
            .padding(16.dp),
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
