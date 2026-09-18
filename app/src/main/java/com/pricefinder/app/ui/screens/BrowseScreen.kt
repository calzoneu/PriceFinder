package com.pricefinder.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.pricefinder.app.data.Catalog
import com.pricefinder.app.data.PriceRepository
import com.pricefinder.app.model.Category
import com.pricefinder.app.model.Product
import com.pricefinder.app.ui.components.CategoryChip
import com.pricefinder.app.ui.components.PfChip
import com.pricefinder.app.ui.components.ProductCard
import com.pricefinder.app.ui.components.SectionTitle
import com.pricefinder.app.ui.theme.PF

private const val BRANDS_COLLAPSED = 12

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun BrowseScreen(
    listState: LazyListState,
    query: String,
    category: Category?,
    brand: String?,
    products: List<Product>,
    focusSearch: Boolean,
    onSearchFocused: () -> Unit,
    onQueryChange: (String) -> Unit,
    onCategory: (Category?) -> Unit,
    onBrand: (String?) -> Unit,
    onReset: () -> Unit,
    onOpenProduct: (String) -> Unit
) {
    val colors = PF.colors
    val listLabel = when {
        query.isNotBlank() -> "${products.size} result${if (products.size == 1) "" else "s"}"
        category != null -> category.label
        brand != null -> brand
        else -> "All products"
    }

    LazyColumn(state = listState, modifier = Modifier.fillMaxWidth()) {
        item {
            Text(
                "Browse",
                style = MaterialTheme.typography.headlineMedium,
                color = colors.ink,
                modifier = Modifier.padding(start = 20.dp, end = 20.dp, top = 16.dp)
            )
        }

        item { SearchField(query, focusSearch, onSearchFocused, onQueryChange) }

        item {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.padding(top = 16.dp)
            ) {
                items(Category.entries) { cat ->
                    CategoryChip(cat, selected = category == cat) { onCategory(cat) }
                }
            }
        }

        if (query.isBlank() && category == null) {
            item { Spacer(Modifier.height(24.dp)) }
            item {
                SectionTitle(
                    "Brands",
                    action = if (brand != null) "Clear" else null,
                    onAction = { onBrand(null) }
                )
            }
            item { BrandChips(brand, onBrand) }
        }

        item { Spacer(Modifier.height(24.dp)) }
        item {
            SectionTitle(
                listLabel,
                action = if (query.isNotBlank() || category != null || brand != null) "Reset" else "${products.size}",
                onAction = onReset
            )
        }
        item { Spacer(Modifier.height(10.dp)) }

        if (products.isEmpty()) {
            item { EmptyState(onReset) }
        } else {
            items(products, key = { it.id }) { product ->
                val stores = PriceRepository.storeCount(product)
                Box(Modifier.padding(vertical = 4.dp)) {
                    ProductCard(
                        product = product,
                        subtitle = "${product.brand} · $stores stores",
                        price = PriceRepository.lowestPrice(product),
                        onClick = { onOpenProduct(product.id) }
                    )
                }
            }
        }

        item { Spacer(Modifier.height(24.dp)) }
    }
}

@Composable
private fun SearchField(
    query: String,
    focus: Boolean,
    onFocused: () -> Unit,
    onQueryChange: (String) -> Unit
) {
    val colors = PF.colors
    val focusRequester = remember { FocusRequester() }
    LaunchedEffect(focus) {
        if (focus) {
            focusRequester.requestFocus()
            onFocused()
        }
    }
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 20.dp, end = 20.dp, top = 14.dp)
            .clip(RoundedCornerShape(999.dp))
            .background(colors.surface)
            .border(1.dp, colors.line, RoundedCornerShape(999.dp))
            .padding(start = 18.dp, end = 8.dp)
            .height(52.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Icon(Icons.Outlined.Search, contentDescription = null, tint = colors.ink3, modifier = Modifier.size(20.dp))
        Box(Modifier.weight(1f)) {
            if (query.isEmpty()) {
                Text("Search products, brands, colours", color = colors.ink3, fontSize = 15.sp, maxLines = 1)
            }
            BasicTextField(
                value = query,
                onValueChange = onQueryChange,
                singleLine = true,
                textStyle = TextStyle(color = colors.ink, fontSize = 15.sp),
                cursorBrush = SolidColor(colors.ink),
                modifier = Modifier.fillMaxWidth().focusRequester(focusRequester)
            )
        }
        if (query.isNotEmpty()) {
            Box(
                Modifier
                    .size(36.dp)
                    .clip(RoundedCornerShape(999.dp))
                    .clickable { onQueryChange("") },
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Outlined.Close, contentDescription = "Clear search", tint = colors.ink3, modifier = Modifier.size(18.dp))
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun BrandChips(brand: String?, onBrand: (String?) -> Unit) {
    var showAll by rememberSaveable { mutableStateOf(false) }
    val all = Catalog.brands
    val shown = if (showAll) all else {

        val top = all.take(BRANDS_COLLAPSED)
        if (brand != null && brand !in top) top + brand else top
    }
    FlowRow(
        modifier = Modifier.fillMaxWidth().padding(start = 20.dp, end = 20.dp, top = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        shown.forEach { b -> PfChip(b, selected = brand == b, onClick = { onBrand(b) }) }
        if (all.size > BRANDS_COLLAPSED) {
            PfChip(
                if (showAll) "Show fewer" else "+${all.size - BRANDS_COLLAPSED} more",
                selected = false,
                onClick = { showAll = !showAll }
            )
        }
    }
}

@Composable
private fun EmptyState(onReset: () -> Unit) {
    val colors = PF.colors
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 12.dp)
            .clip(RoundedCornerShape(24.dp))
            .background(colors.surface)
            .padding(22.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("🔎", fontSize = 34.sp)
        Spacer(Modifier.height(8.dp))
        Text("No matches", color = colors.ink, fontSize = 16.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(4.dp))
        Text(
            "Try a brand like “Carhartt”, a colour like “rose gold”, or a type like “chain”.",
            color = colors.ink2,
            fontSize = 13.5.sp
        )
        Spacer(Modifier.height(14.dp))
        PfChip("Show everything", selected = true, onClick = onReset)
    }
}
