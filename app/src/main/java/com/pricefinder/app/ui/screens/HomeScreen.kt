package com.pricefinder.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.KeyboardArrowRight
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
        contentPadding = PaddingValues(horizontal = PF.gutter, vertical = 24.dp)
    ) {
        item {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(9.dp)) {
                Text("Price Finder", style = MaterialTheme.typography.headlineLarge, color = colors.ink,
                    modifier = Modifier.weight(1f).semantics { heading() })
                Text("Demo catalogue", color = colors.ink3, style = MaterialTheme.typography.bodySmall)
            }
        }
        item {
            Row(
                Modifier.fillMaxWidth().padding(top = 22.dp).clip(PF.shape).background(colors.surface2)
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
        items(featured, key = { it.name }) { category ->
            Row(
                Modifier.fillMaxWidth().clickable(role = Role.Button) { onCategory(category) }
                    .heightIn(min = 56.dp).padding(vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(category.label, Modifier.weight(1f), style = MaterialTheme.typography.bodyLarge, color = colors.ink)
                sizes[category]?.let {
                    Text("Size $it", color = colors.accent, style = MaterialTheme.typography.bodySmall)
                } ?: Text(Catalog.countIn(category).toString(), color = colors.ink3,
                    style = MaterialTheme.typography.bodyMedium)
                Icon(Icons.AutoMirrored.Outlined.KeyboardArrowRight, null, tint = colors.ink3, modifier = Modifier.size(18.dp))
            }
            HorizontalDivider(color = colors.line)
        }
        item { Section("Top deals", "All deals", onMoreDeals) }
        items(PriceRepository.deals().take(2), key = { it.product.id }) { deal ->
            CatalogOfferRow(deal, { onOpenProduct(deal.product.id) }, showDiscount = true)
        }
        item { Text("Sample prices exclude shipping", Modifier.padding(top = 16.dp), style = MaterialTheme.typography.bodySmall, color = colors.ink3) }
    }
}

@Composable
private fun Section(label: String, action: String, onClick: () -> Unit) {
    Row(Modifier.fillMaxWidth().padding(top = 22.dp), verticalAlignment = Alignment.CenterVertically) {
        Text(label, Modifier.weight(1f).semantics { heading() }, style = MaterialTheme.typography.titleMedium, color = PF.colors.ink)
        TextButton(onClick, contentPadding = PaddingValues(horizontal = 4.dp)) { Text(action) }
    }
}
