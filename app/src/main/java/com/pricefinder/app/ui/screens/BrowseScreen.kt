package com.pricefinder.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Check
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.KeyboardArrowDown
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.OutlinedTextFieldDefaults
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
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import com.pricefinder.app.data.Catalog
import com.pricefinder.app.model.Category
import com.pricefinder.app.model.Deal
import com.pricefinder.app.ui.theme.PF

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun BrowseScreen(
    listState: LazyListState,
    query: String,
    category: Category?,
    brand: String?,
    results: List<Deal>,
    sizes: List<String>,
    size: String?,
    focusSearch: Boolean,
    onSearchFocused: () -> Unit,
    onQueryChange: (String) -> Unit,
    onCategory: (Category?) -> Unit,
    onBrand: (String?) -> Unit,
    onSize: (String?) -> Unit,
    onReset: () -> Unit,
    onOpenProduct: (String) -> Unit
) {
    var activePicker by rememberSaveable { mutableStateOf<String?>(null) }
    val focusManager = LocalFocusManager.current
    val filtered = query.isNotBlank() || category != null || brand != null || size != null

    LaunchedEffect(focusSearch) {
        if (focusSearch && listState.firstVisibleItemIndex > 0) {
            listState.scrollToItem(0)
        }
    }

    LazyColumn(
        state = listState,
        modifier = Modifier.fillMaxWidth(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        item(key = "search") {
            SearchField(query, focusSearch, onSearchFocused, onQueryChange)
        }
        item(key = "filters") {
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.padding(vertical = 4.dp)
            ) {
                FilterPickerButton(
                    label = category?.let { "Category: ${it.label}" } ?: "All categories",
                    active = category != null,
                    onClick = {
                        focusManager.clearFocus()
                        activePicker = "category"
                    }
                )
                FilterPickerButton(
                    label = brand?.let { "Brand: $it" } ?: "All brands",
                    active = brand != null,
                    onClick = {
                        focusManager.clearFocus()
                        activePicker = "brand"
                    }
                )
            }
        }
        if (category != null && sizes.isNotEmpty()) {
            item(key = "sizes-${category.name}") {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = if (size == null) "Size" else "Size · $size",
                        color = PF.colors.ink,
                        style = MaterialTheme.typography.labelLarge
                    )
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        item { SizeOption("Any size", size == null) { onSize(null) } }
                        items(sizes, key = { it }) { option ->
                            SizeOption(option, size == option) { onSize(option) }
                        }
                    }
                }
            }
        }
        item(key = "summary") {
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth().heightIn(min = PF.tap),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = resultCount(results.size, "result"),
                        color = PF.colors.ink,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.weight(1f).semantics { liveRegion = LiveRegionMode.Polite }
                    )
                    if (filtered && results.isNotEmpty()) {
                        TextButton(onClick = onReset, modifier = Modifier.heightIn(min = PF.tap)) {
                            Text("Clear filters", color = PF.colors.accent)
                        }
                    }
                }
                if (results.isNotEmpty()) {
                    Text(
                        text = if (size == null) "Demo prices and stock" else "Demo prices and stock · Lowest price first",
                        color = PF.colors.ink2,
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        }
        if (results.isEmpty()) {
            item(key = "empty") {
                CatalogEmptyState(
                    title = "No matching products",
                    message = "Try a different search or clear your filters.",
                    action = "Clear filters",
                    onAction = onReset
                )
            }
        }
        items(results, key = { it.product.id }) { result ->
            CatalogOfferRow(result, fromPrice = size == null, onOpen = { onOpenProduct(result.product.id) })
        }
    }

    when (activePicker) {
        "category" -> FilterPickerDialog(
            title = "Category",
            allLabel = "All categories",
            options = Category.entries,
            selected = category,
            label = { it.label },
            onDismiss = { activePicker = null },
            onSelect = onCategory
        )
        "brand" -> FilterPickerDialog(
            title = "Brand",
            allLabel = "All brands",
            options = remember(category) {
                if (category == null) Catalog.brands else Catalog.products
                    .filter { it.category == category }
                    .map { it.brand }
                    .distinct()
                    .sorted()
            },
            selected = brand,
            label = { it },
            onDismiss = { activePicker = null },
            onSelect = onBrand,
            searchable = true
        )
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
    val focusManager = LocalFocusManager.current
    LaunchedEffect(focus) {
        if (focus) {
            focusRequester.requestFocus()
            onFocused()
        }
    }

    OutlinedTextField(
        value = query,
        onValueChange = onQueryChange,
        label = { Text("Search products") },
        leadingIcon = { Icon(Icons.Outlined.Search, contentDescription = null) },
        trailingIcon = if (query.isNotEmpty()) {
            {
                IconButton(onClick = { onQueryChange("") }, modifier = Modifier.size(48.dp)) {
                    Icon(Icons.Outlined.Close, contentDescription = "Clear search")
                }
            }
        } else null,
        singleLine = true,
        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
        keyboardActions = KeyboardActions(onSearch = { focusManager.clearFocus() }),
        shape = PF.shape,
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = colors.accent,
            unfocusedBorderColor = colors.line2
        ),
        modifier = Modifier.fillMaxWidth().focusRequester(focusRequester)
    )
}

@Composable
internal fun FilterPickerButton(label: String, active: Boolean, onClick: () -> Unit) {
    val colors = PF.colors
    val shape = PF.shape
    Row(
        modifier = Modifier
            .heightIn(min = PF.tap)
            .clip(shape)
            .background(if (active) colors.accentSoft else colors.surface)
            .border(1.dp, if (active) colors.accent else colors.line, shape)
            .clickable(role = Role.Button, onClick = onClick)
            .padding(horizontal = 12.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            color = if (active) colors.accent else colors.ink,
            style = MaterialTheme.typography.labelLarge
        )
        Icon(
            Icons.Outlined.KeyboardArrowDown,
            contentDescription = null,
            tint = if (active) colors.accent else colors.ink2,
            modifier = Modifier.size(20.dp)
        )
    }
}

@Composable
private fun SizeOption(label: String, selected: Boolean, onClick: () -> Unit) {
    val colors = PF.colors
    val shape = PF.shape
    Row(
        modifier = Modifier
            .defaultMinSize(minWidth = 48.dp, minHeight = 48.dp)
            .clip(shape)
            .background(if (selected) colors.accent else colors.surface)
            .border(1.dp, if (selected) colors.accent else colors.line, shape)
            .selectable(selected = selected, role = Role.RadioButton, onClick = onClick)
            .padding(horizontal = 14.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(6.dp, Alignment.CenterHorizontally),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (selected) {
            Icon(
                Icons.Outlined.Check,
                contentDescription = null,
                tint = colors.onAccent,
                modifier = Modifier.size(16.dp)
            )
        }
        Text(
            text = label,
            color = if (selected) colors.onAccent else colors.ink,
            style = MaterialTheme.typography.labelLarge
        )
    }
}

@Composable
internal fun <T : Any> FilterPickerDialog(
    title: String,
    allLabel: String,
    options: List<T>,
    selected: T?,
    label: (T) -> String,
    onDismiss: () -> Unit,
    onSelect: (T?) -> Unit,
    searchable: Boolean = false
) {
    val colors = PF.colors
    var search by rememberSaveable { mutableStateOf("") }
    val visibleOptions = options.filter { label(it).contains(search.trim(), ignoreCase = true) }

    AlertDialog(
        onDismissRequest = onDismiss,
        shape = PF.shape,
        containerColor = colors.surface,
        titleContentColor = colors.ink,
        title = { Text(title) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                if (searchable) {
                    OutlinedTextField(
                        value = search,
                        onValueChange = { search = it },
                        label = { Text("Find a brand") },
                        singleLine = true,
                        shape = PF.shape,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
                LazyColumn(Modifier.heightIn(max = 320.dp)) {
                    if (search.isBlank()) {
                        item {
                            FilterChoice(allLabel, selected == null) {
                                if (selected != null) onSelect(null)
                                onDismiss()
                            }
                        }
                    }
                    items(visibleOptions) { option ->
                        FilterChoice(label(option), selected == option) {
                            if (selected != option) onSelect(option)
                            onDismiss()
                        }
                    }
                    if (visibleOptions.isEmpty()) {
                        item { Text("No matching options", color = colors.ink2, modifier = Modifier.padding(12.dp)) }
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss, modifier = Modifier.heightIn(min = PF.tap)) {
                Text("Cancel", color = colors.accent)
            }
        }
    )
}

@Composable
private fun FilterChoice(label: String, selected: Boolean, onClick: () -> Unit) {
    val colors = PF.colors
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = PF.tap)
            .clip(PF.shape)
            .background(if (selected) colors.accentSoft else colors.surface)
            .selectable(selected = selected, role = Role.RadioButton, onClick = onClick)
            .padding(horizontal = 12.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            label,
            modifier = Modifier.weight(1f),
            color = colors.ink,
            style = MaterialTheme.typography.bodyMedium
        )
        if (selected) {
            Icon(Icons.Outlined.Check, contentDescription = null, tint = colors.accent)
        }
    }
}
