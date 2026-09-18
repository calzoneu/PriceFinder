package com.pricefinder.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.pricefinder.app.data.PriceRepository
import com.pricefinder.app.model.Category
import com.pricefinder.app.model.Deal
import com.pricefinder.app.ui.components.CategoryChip
import com.pricefinder.app.ui.components.PfChip
import com.pricefinder.app.ui.components.ProductCard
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
    val colors = PF.colors

    LazyColumn(state = listState, modifier = Modifier.fillMaxWidth()) {
        item {
            Text(
                "Deals",
                style = MaterialTheme.typography.headlineMedium,
                color = colors.ink,
                modifier = Modifier.padding(start = 20.dp, end = 20.dp, top = 16.dp)
            )
        }
        item {
            Text(
                "The biggest markdowns right now",
                color = colors.ink3,
                fontSize = 14.sp,
                modifier = Modifier.padding(start = 20.dp, end = 20.dp, top = 2.dp)
            )
        }

        item {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.padding(top = 16.dp, bottom = 14.dp)
            ) {
                item { PfChip("All", selected = category == null, onClick = { onCategory(null) }) }
                items(categoriesWithDeals) { cat ->
                    CategoryChip(cat, selected = category == cat) { onCategory(if (category == cat) null else cat) }
                }
            }
        }

        items(deals, key = { it.product.id }) { deal ->
            Box(Modifier.padding(vertical = 4.dp)) {
                ProductCard(
                    product = deal.product,
                    subtitle = "at ${deal.offer.store}",
                    price = deal.offer.price,
                    discount = deal.percent,
                    onClick = { onOpenProduct(deal.product.id) }
                )
            }
        }

        item { Spacer(Modifier.height(24.dp)) }
    }
}
