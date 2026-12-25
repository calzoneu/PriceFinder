package com.pricefinder.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.pricefinder.app.model.Deal

@Composable
fun SavedScreen(
    listState: LazyListState,
    results: List<Deal>,
    onOpenProduct: (String) -> Unit,
    onRemove: (String) -> Unit,
    onBrowse: () -> Unit
) {
    LazyColumn(
        state = listState,
        modifier = Modifier.fillMaxWidth(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        item(key = "heading") {
            CatalogHeading("Saved", "Demo prices and stock")
        }
        if (results.isEmpty()) {
            item(key = "empty") {
                CatalogEmptyState(
                    title = "No saved products yet",
                    message = "Save products you want to compare again.",
                    action = "Browse products",
                    onAction = onBrowse
                )
            }
        }
        items(results, key = { it.product.id }) { deal ->
            CatalogOfferRow(
                deal,
                fromPrice = true,
                onOpen = { onOpenProduct(deal.product.id) },
                onRemove = { onRemove(deal.product.id) }
            )
        }
    }
}
