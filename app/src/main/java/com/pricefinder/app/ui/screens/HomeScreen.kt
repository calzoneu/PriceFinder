package com.pricefinder.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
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
import com.pricefinder.app.data.Catalog
import com.pricefinder.app.data.PriceRepository
import com.pricefinder.app.data.Stores
import com.pricefinder.app.model.Category
import com.pricefinder.app.model.Deal
import com.pricefinder.app.ui.components.IconCircle
import com.pricefinder.app.ui.components.ProductTile
import com.pricefinder.app.ui.components.SectionTitle
import com.pricefinder.app.ui.components.money
import com.pricefinder.app.ui.theme.MonoMedium
import com.pricefinder.app.ui.theme.PF

private val featured = listOf(Category.SNEAKERS, Category.CHAINS, Category.WATCHES, Category.KNITWEAR)

@Composable
fun HomeScreen(
    listState: LazyListState,
    onSearch: () -> Unit,
    onCategory: (Category) -> Unit,
    onAllCategories: () -> Unit,
    onOpenProduct: (String) -> Unit,
    onMoreDeals: () -> Unit,
    onSaved: () -> Unit
) {
    val colors = PF.colors
    val dealOfTheDay = PriceRepository.deals().firstOrNull()

    LazyColumn(state = listState, modifier = Modifier.fillMaxWidth()) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth().padding(start = 20.dp, end = 12.dp, top = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "Price Finder",
                    color = colors.ink3,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.weight(1f)
                )
                IconCircle(Icons.Outlined.BookmarkBorder, "Saved", onSaved, background = Color.Transparent)
            }
        }

        item {
            Text(
                "What are you\nshopping for?",
                style = MaterialTheme.typography.headlineLarge,
                color = colors.ink,
                modifier = Modifier.padding(start = 20.dp, end = 20.dp, top = 4.dp)
            )
        }

        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 20.dp, end = 20.dp, top = 20.dp)
                    .clip(RoundedCornerShape(999.dp))
                    .background(colors.surface)
                    .border(1.dp, colors.line, RoundedCornerShape(999.dp))
                    .clickable(onClick = onSearch)
                    .padding(horizontal = 18.dp, vertical = 15.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Icon(Icons.Outlined.Search, contentDescription = null, tint = colors.ink3, modifier = Modifier.size(20.dp))
                Text(
                    "Sneakers, chains, watches…",
                    color = colors.ink3,
                    fontSize = 15.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }

        item { Spacer(Modifier.height(28.dp)) }
        item { SectionTitle("Categories", action = "See all", onAction = onAllCategories) }
        item { Spacer(Modifier.height(12.dp)) }

        items(featured.chunked(2)) { pair ->
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 5.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                pair.forEach { category ->
                    CategoryCard(category, Modifier.weight(1f)) { onCategory(category) }
                }
            }
        }

        if (dealOfTheDay != null) {
            item { Spacer(Modifier.height(24.dp)) }
            item { SectionTitle("Deal of the day", action = "More deals", onAction = onMoreDeals) }
            item { Spacer(Modifier.height(12.dp)) }
            item { DealOfTheDay(dealOfTheDay) { onOpenProduct(dealOfTheDay.product.id) } }
        }

        item {
            Text(
                "Comparing ${Catalog.products.size} products across ${Stores.count} stores",
                color = colors.ink3,
                fontSize = 12.5.sp,
                modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 24.dp)
            )
        }
    }
}

@Composable
private fun CategoryCard(category: Category, modifier: Modifier, onClick: () -> Unit) {
    val hue = PF.hue(category)
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(24.dp))
            .background(hue.container)
            .clickable(onClick = onClick)
            .padding(16.dp)
    ) {
        Text(category.icon, fontSize = 30.sp)
        Spacer(Modifier.height(22.dp))
        Text(
            category.label,
            color = hue.onContainer,
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        Text("${Catalog.countIn(category)} products", color = hue.content, fontSize = 12.5.sp)
    }
}

@Composable
private fun DealOfTheDay(deal: Deal, onClick: () -> Unit) {
    val colors = PF.colors
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
            .clip(RoundedCornerShape(24.dp))
            .background(colors.accent)
            .clickable(onClick = onClick)
            .padding(18.dp)
    ) {
        Row(verticalAlignment = Alignment.Top) {
            ProductTile(deal.product, size = 56.dp)
            Spacer(Modifier.weight(1f))
            Box(
                Modifier
                    .clip(RoundedCornerShape(999.dp))
                    .background(colors.criticalSoft)
                    .padding(horizontal = 10.dp, vertical = 4.dp)
            ) {
                Text("−${deal.percent}%", color = colors.critical, fontSize = 13.sp, fontWeight = FontWeight.Bold)
            }
        }
        Spacer(Modifier.height(16.dp))
        Text(
            deal.product.name,
            color = colors.onAccent,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )
        Spacer(Modifier.height(6.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(money(deal.offer.price), style = MonoMedium, color = colors.onAccent, fontSize = 20.sp)
            Spacer(Modifier.size(10.dp))
            Text(
                "at ${deal.offer.store}",
                color = colors.onAccent.copy(alpha = 0.7f),
                fontSize = 13.sp,
                modifier = Modifier.weight(1f),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                "${PriceRepository.storeCount(deal.product)} stores",
                color = colors.onAccent.copy(alpha = 0.7f),
                fontSize = 13.sp
            )
        }
    }
}
