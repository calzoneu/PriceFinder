package com.pricefinder.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocalOffer
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.pricefinder.app.data.Catalog
import com.pricefinder.app.data.PriceRepository
import com.pricefinder.app.model.Category
import com.pricefinder.app.ui.components.CategoryArt
import com.pricefinder.app.ui.theme.PF

private val featured = listOf(Category.SNEAKERS, Category.WATCHES, Category.CHAINS, Category.KNITWEAR)

@Composable
fun HomeScreen(
    listState: LazyListState,
    onSearch: () -> Unit,
    onCategory: (Category) -> Unit,
    onAllCategories: () -> Unit,
    onOpenProduct: (String) -> Unit,
    onMoreDeals: () -> Unit,
    sizes: Map<Category, String>
) {
    val colors = PF.colors
    LazyColumn(
        state = listState, modifier = Modifier.fillMaxWidth(),
        contentPadding = PaddingValues(horizontal = PF.gutter, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(PF.gap)
    ) {
        item {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(9.dp)) {
                Icon(Icons.Filled.LocalOffer, null, tint = colors.accent, modifier = Modifier.size(26.dp))
                Text("Price Finder", style = MaterialTheme.typography.headlineLarge, color = colors.ink,
                    modifier = Modifier.weight(1f).semantics { heading() })
                Text("Demo", color = colors.accent, style = MaterialTheme.typography.labelLarge,
                    modifier = Modifier.background(colors.accentSoft, PF.chip).padding(horizontal = 10.dp, vertical = 5.dp))
            }
        }
        item {
            Row(
                Modifier.fillMaxWidth().clip(PF.shape).background(colors.surface2)
                    .clickable(role = Role.Button, onClick = onSearch)
                    .padding(horizontal = 16.dp, vertical = 15.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(PF.gap)
            ) {
                Icon(Icons.Outlined.Search, null, tint = colors.ink2)
                Text("Search products or brands", color = colors.ink2, style = MaterialTheme.typography.bodyLarge)
            }
        }
        item { Section("Shop by category", "See all", onAllCategories) }
        items(featured.chunked(2)) { pair ->
            Row(Modifier.height(IntrinsicSize.Min), horizontalArrangement = Arrangement.spacedBy(PF.gap)) {
                pair.forEach { category ->
                    Column(
                        Modifier.weight(1f).fillMaxHeight().clip(PF.shape).background(colors.surface2)
                            .clickable(role = Role.Button) { onCategory(category) }
                            .padding(horizontal = 12.dp, vertical = 10.dp)
                    ) {
                        CategoryArt(category, Modifier.fillMaxWidth().height(66.dp))
                        val label = when (category) {
                            Category.KNITWEAR -> "Knitwear"
                            Category.CHAINS -> "Chains"
                            else -> category.label
                        }
                        Text(label, style = MaterialTheme.typography.titleSmall, color = colors.ink)
                        Text(sizes[category]?.let { "Your size · $it" } ?: resultCount(Catalog.countIn(category), "product"),
                            color = if (category in sizes) colors.accent else colors.ink3, style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }
        item { Section("Top deals", "All deals", onMoreDeals) }
        items(PriceRepository.deals().take(3), key = { it.product.id }) { deal ->
            CatalogOfferRow(deal, { onOpenProduct(deal.product.id) }, showDiscount = true)
        }
        item { Text("Demo prices and stock · Offers exclude shipping", style = MaterialTheme.typography.bodySmall, color = colors.ink3) }
    }
}

@Composable
private fun Section(label: String, action: String, onClick: () -> Unit) {
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Text(label, Modifier.weight(1f).semantics { heading() }, style = MaterialTheme.typography.titleMedium, color = PF.colors.ink)
        TextButton(onClick, contentPadding = PaddingValues(horizontal = 4.dp)) { Text(action) }
    }
}
