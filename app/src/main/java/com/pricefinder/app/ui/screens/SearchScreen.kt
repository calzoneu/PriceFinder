package com.pricefinder.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.pricefinder.app.data.Catalog
import com.pricefinder.app.data.PriceRepository
import com.pricefinder.app.model.Category
import com.pricefinder.app.model.Product
import com.pricefinder.app.ui.components.Eyebrow
import com.pricefinder.app.ui.components.PfChip
import com.pricefinder.app.ui.components.money
import com.pricefinder.app.ui.theme.MonoMedium
import com.pricefinder.app.ui.theme.MonoSmall
import com.pricefinder.app.ui.theme.PF

private val recentSearches = listOf(
    "Nike Air Max 90", "Gold hoops", "Levi's 501", "Nuptse jacket", "Samba OG", "Seiko 5"
)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SearchScreen(
    query: String,
    category: Category?,
    brand: String?,
    products: List<Product>,
    onQueryChange: (String) -> Unit,
    onCategory: (Category?) -> Unit,
    onBrand: (String?) -> Unit,
    onReset: () -> Unit,
    onOpenProduct: (String) -> Unit,
    onSaved: () -> Unit
) {
    val colors = PF.colors
    val browsing = category != null || brand != null
    val idle = query.isBlank() && !browsing

    val listLabel = when {
        query.isNotBlank() -> "${products.size} match${if (products.size == 1) "" else "es"} for “${query.trim()}”"
        category != null -> "${category.label} · ${products.size} products"
        brand != null -> "$brand · ${products.size} products"
        else -> "All products · ${PriceRepository.products.size}"
    }

    LazyColumn(modifier = Modifier.fillMaxSize().background(colors.surface)) {

        item {
            Row(
                modifier = Modifier.fillMaxWidth().padding(start = 18.dp, end = 18.dp, top = 6.dp, bottom = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "Price Finder",
                    style = MaterialTheme.typography.titleMedium,
                    color = colors.ink,
                    modifier = Modifier.weight(1f)
                )
                Box(
                    modifier = Modifier
                        .size(38.dp)
                        .background(colors.surface2, RoundedCornerShape(12.dp))
                        .clickable(onClick = onSaved),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.BookmarkBorder, contentDescription = "Saved", tint = colors.ink2, modifier = Modifier.size(19.dp))
                }
            }
        }

        item {
            Column(Modifier.padding(horizontal = 18.dp)) {
                Text(
                    "COMPARE BEFORE YOU BUY",
                    style = MaterialTheme.typography.labelSmall,
                    color = colors.accent
                )
                Spacer(Modifier.height(6.dp))
                Text(
                    "Which store has it cheapest right now?",
                    style = MaterialTheme.typography.headlineLarge,
                    color = colors.ink
                )
                Spacer(Modifier.height(18.dp))
            }
        }

        item { SearchField(query, onQueryChange) }

        if (idle) {
            item { SectionHeader("Recent searches") }
            item {
                FlowRow(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 18.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    recentSearches.forEach { term ->
                        PfChip(term, selected = false, onClick = { onQueryChange(term) })
                    }
                }
            }
        }

        item {
            SectionHeader(
                "Shop by category",
                actionLabel = if (category != null) "Clear" else null,
                onAction = { onCategory(null) }
            )
        }

        items(Category.entries.chunked(2)) { pair ->
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 18.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                pair.forEach { cat ->
                    CategoryTile(
                        category = cat,
                        selected = category == cat,
                        onClick = { onCategory(cat) },
                        modifier = Modifier.weight(1f)
                    )
                }
                if (pair.size == 1) Spacer(Modifier.weight(1f))
            }
        }

        item {
            SectionHeader(
                "Brands",
                actionLabel = if (brand != null) "Clear" else null,
                onAction = { onBrand(null) }
            )
        }
        item {
            FlowRow(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 18.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Catalog.brands.forEach { b ->
                    PfChip(b, selected = brand == b, onClick = { onBrand(b) })
                }
            }
        }

        item {
            SectionHeader(
                listLabel,
                actionLabel = if (browsing || query.isNotBlank()) "Reset" else null,
                onAction = onReset
            )
        }

        if (products.isEmpty()) {
            item { EmptyState(onReset) }
        } else {
            items(products, key = { it.id }) { product ->
                ProductRow(product) { onOpenProduct(product.id) }
            }
        }

        item { Spacer(Modifier.height(24.dp)) }
    }
}

@Composable
private fun SearchField(query: String, onQueryChange: (String) -> Unit) {
    val colors = PF.colors
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 18.dp)
            .height(52.dp)
            .background(colors.surface2, RoundedCornerShape(15.dp))
            .border(1.dp, colors.line, RoundedCornerShape(15.dp))
            .padding(horizontal = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Icon(Icons.Default.Search, contentDescription = null, tint = colors.ink3, modifier = Modifier.size(18.dp))
        Box(Modifier.weight(1f), contentAlignment = Alignment.CenterStart) {
            if (query.isEmpty()) {
                Text(
                    "Search shoes, coats, rings, brands",
                    color = colors.ink3,
                    fontSize = 15.5.sp
                )
            }
            BasicTextField(
                value = query,
                onValueChange = onQueryChange,
                singleLine = true,
                textStyle = TextStyle(color = colors.ink, fontSize = 15.5.sp),
                cursorBrush = SolidColor(colors.accent),
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
private fun SectionHeader(
    title: String,
    actionLabel: String? = null,
    onAction: (() -> Unit)? = null
) {
    val colors = PF.colors
    Row(
        modifier = Modifier.fillMaxWidth().padding(start = 18.dp, end = 18.dp, top = 20.dp, bottom = 10.dp),
        verticalAlignment = Alignment.Bottom
    ) {
        Eyebrow(title, Modifier.weight(1f))
        if (actionLabel != null && onAction != null) {
            Text(
                actionLabel,
                color = colors.accent,
                fontSize = 12.5.sp,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.clickable(onClick = onAction)
            )
        }
    }
}

@Composable
private fun CategoryTile(
    category: Category,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = PF.colors
    Row(
        modifier = modifier
            .background(
                if (selected) colors.accentSoft else colors.surface2,
                RoundedCornerShape(14.dp)
            )
            .border(
                1.dp,
                if (selected) colors.accent else colors.line,
                RoundedCornerShape(14.dp)
            )
            .clickable(onClick = onClick)
            .padding(10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Box(
            modifier = Modifier
                .size(32.dp)
                .background(colors.surface, RoundedCornerShape(10.dp))
                .border(1.dp, colors.line, RoundedCornerShape(10.dp)),
            contentAlignment = Alignment.Center
        ) {
            Text(category.icon, fontSize = 16.sp)
        }
        Column(Modifier.weight(1f)) {
            Text(
                category.label,
                color = colors.ink,
                fontSize = 12.5.sp,
                fontWeight = FontWeight.SemiBold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                "${Catalog.countIn(category)} products",
                style = MonoSmall,
                color = colors.ink3
            )
        }
    }
}

@Composable
private fun ProductRow(product: Product, onClick: () -> Unit) {
    val colors = PF.colors
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 10.dp)
            .clickable(onClick = onClick)
            .padding(horizontal = 8.dp, vertical = 11.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(13.dp)
    ) {
        Box(
            modifier = Modifier
                .size(52.dp)
                .background(Color(product.tint), RoundedCornerShape(13.dp))
                .border(1.dp, colors.line, RoundedCornerShape(13.dp)),
            contentAlignment = Alignment.Center
        ) {
            Text(product.emoji, fontSize = 24.sp)
        }
        Column(Modifier.weight(1f)) {
            Text(
                product.name,
                color = colors.ink,
                fontSize = 14.5.sp,
                fontWeight = FontWeight.SemiBold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            val stores = PriceRepository.storeCount(product)
            Text(
                "${product.category.label} · $stores store${if (stores == 1) "" else "s"}",
                color = colors.ink3,
                fontSize = 12.5.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
        Column(horizontalAlignment = Alignment.End) {
            Text("FROM", style = MaterialTheme.typography.labelSmall, color = colors.ink3)
            Text(money(PriceRepository.lowestPrice(product)), style = MonoMedium, color = colors.ink)
        }
    }
}

@Composable
private fun EmptyState(onReset: () -> Unit) {
    val colors = PF.colors
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 14.dp, vertical = 24.dp)
            .border(1.dp, colors.line2, RoundedCornerShape(18.dp))
            .padding(horizontal = 20.dp, vertical = 26.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Nothing matches yet", style = MaterialTheme.typography.titleSmall, color = colors.ink)
        Spacer(Modifier.height(6.dp))
        Text(
            "Try a brand like “Ganni” or “Pandora”, a category like “Jewellery”, or a colour like “rose gold”.",
            color = colors.ink2,
            fontSize = 13.5.sp,
            style = MaterialTheme.typography.bodyMedium
        )
        Spacer(Modifier.height(14.dp))
        Text(
            "Reset browse",
            color = colors.accent,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier
                .border(1.dp, colors.line2, RoundedCornerShape(11.dp))
                .clickable(onClick = onReset)
                .padding(horizontal = 16.dp, vertical = 9.dp)
        )
    }
}
