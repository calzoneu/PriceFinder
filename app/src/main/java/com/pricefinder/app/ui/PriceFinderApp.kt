package com.pricefinder.app.ui

import androidx.activity.compose.BackHandler
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveableStateHolder
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.pricefinder.app.data.PriceRepository
import com.pricefinder.app.model.Category
import com.pricefinder.app.model.Offer
import com.pricefinder.app.model.Stock
import com.pricefinder.app.ui.components.money
import com.pricefinder.app.ui.screens.*
import com.pricefinder.app.ui.theme.PF
import kotlinx.coroutines.launch

private data class TabItem(val tab: Tab, val icon: ImageVector, val selectedIcon: ImageVector)
private val tabItems = listOf(
    TabItem(Tab.Home, Icons.Outlined.Home, Icons.Filled.Home),
    TabItem(Tab.Browse, Icons.Outlined.GridView, Icons.Filled.GridView),
    TabItem(Tab.Deals, Icons.Outlined.LocalOffer, Icons.Filled.LocalOffer),
    TabItem(Tab.Saved, Icons.Outlined.BookmarkBorder, Icons.Filled.Bookmark)
)

@Composable
fun PriceFinderApp(viewModel: PriceFinderViewModel = viewModel()) {
    val state = viewModel.state
    val colors = PF.colors
    val snackbar = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    val haptic = LocalHapticFeedback.current
    val home = rememberLazyListState()
    val browse = rememberLazyListState()
    val deals = rememberLazyListState()
    val saved = rememberLazyListState()
    val pages = rememberSaveableStateHolder()
    var offer by remember { mutableStateOf<Offer?>(null) }

    if (!state.ready) {
        Surface(Modifier.fillMaxSize(), color = colors.paper) {
            Box(contentAlignment = Alignment.Center) { CircularProgressIndicator() }
        }
        return
    }

    fun toggle(id: String) {
        val remove = id in viewModel.state.saved
        viewModel.setSaved(id, !remove)
        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
        scope.launch {
            snackbar.currentSnackbarData?.dismiss()
            val result = snackbar.showSnackbar(
                if (remove) "Removed from Saved" else "Saved on this device",
                actionLabel = if (remove) "Undo" else null, duration = SnackbarDuration.Short
            )
            if (result == SnackbarResult.ActionPerformed) viewModel.setSaved(id, true)
        }
    }

    fun openBrowse(category: Category? = null, focus: Boolean = false) {
        browse.requestScrollToItem(0)
        viewModel.openBrowse(category, focus)
    }

    fun goBack() {
        if (state.screen != Screen.Tabs) pages.removeState(state.screen.name)
        viewModel.back()
    }
    BackHandler(enabled = state.screen != Screen.Tabs || state.tab != Tab.Home) { goBack() }
    Scaffold(
        containerColor = colors.paper,
        snackbarHost = { SnackbarHost(snackbar) },
        bottomBar = {
            if (state.screen == Screen.Tabs) {
                NavigationBar(
                    containerColor = colors.paper, tonalElevation = 0.dp,
                    modifier = Modifier.drawBehind {
                        drawLine(colors.line, Offset.Zero, Offset(size.width, 0f), 1.dp.toPx())
                    }
                ) {
                    tabItems.forEach { item ->
                        val selected = state.tab == item.tab
                        NavigationBarItem(
                            selected = selected,
                            onClick = {
                                if (selected) scope.launch {
                                    when (item.tab) {
                                        Tab.Home -> home
                                        Tab.Browse -> browse
                                        Tab.Deals -> deals
                                        Tab.Saved -> saved
                                    }.animateScrollToItem(0)
                                } else viewModel.selectTab(item.tab)
                            },
                            icon = { Icon(if (selected) item.selectedIcon else item.icon, null) },
                            label = { Text(item.tab.name) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = colors.accent, selectedTextColor = colors.accent,
                                indicatorColor = Color.Transparent, unselectedIconColor = colors.ink3,
                                unselectedTextColor = colors.ink3
                            )
                        )
                    }
                }
            }
        }
    ) { padding ->
        val destination = if (state.screen == Screen.Tabs) state.tab.name else state.screen.name
        val opacity = remember(destination) { Animatable(0.8f) }
        LaunchedEffect(destination) { opacity.animateTo(1f, tween(PF.fadeMillis)) }
        Box(Modifier.fillMaxSize().padding(padding).consumeWindowInsets(padding).imePadding(),
            contentAlignment = Alignment.TopCenter) {
            Box(Modifier.widthIn(max = 720.dp).fillMaxSize().graphicsLayer { alpha = opacity.value }) {
                pages.SaveableStateProvider(destination) {
                    if (state.screen == Screen.Tabs) {
                        when (state.tab) {
                            Tab.Home -> HomeScreen(home, { openBrowse(focus = true) }, { openBrowse(it) },
                                { openBrowse() }, viewModel::openProduct, { viewModel.selectTab(Tab.Deals) },
                                state.sizes)
                            Tab.Browse -> BrowseScreen(
                                listState = browse, query = state.query, category = state.category,
                                brand = state.brand, size = state.browseSize,
                                sizes = PriceRepository.sizes(state.category),
                                results = remember(state.query, state.category, state.brand, state.browseSize) {
                                    PriceRepository.results(state.query, state.category, state.brand, state.browseSize)
                                },
                                focusSearch = state.focusSearch, onSearchFocused = viewModel::searchFocused,
                                onQueryChange = viewModel::setQuery, onCategory = viewModel::selectCategory,
                                onBrand = viewModel::selectBrand, onSize = viewModel::setBrowseSize,
                                onReset = viewModel::resetBrowsing, onOpenProduct = viewModel::openProduct
                            )
                            Tab.Deals -> DealsScreen(
                                listState = deals, deals = remember(state.dealsCategory) {
                                    PriceRepository.deals(state.dealsCategory)
                                }, category = state.dealsCategory, onCategory = viewModel::selectDealsCategory,
                                onOpenProduct = viewModel::openProduct
                            )
                            Tab.Saved -> SavedScreen(saved, remember(state.saved) {
                                PriceRepository.results("", null, null, null).filter { it.product.id in state.saved }
                            }, viewModel::openProduct, ::toggle, { openBrowse() })
                        }
                    } else {
                        val product = requireNotNull(PriceRepository.findProduct(state.productId))
                        val ranking = remember(product.id, state.filters) {
                            PriceRepository.rank(product, state.filters, false)
                        }
                        val isSaved = product.id in state.saved
                        val onBack = ::goBack
                        if (state.screen == Screen.Product) {
                            ProductScreen(
                                product, PriceRepository.facets(product), state.filters, ranking,
                                ranking.unavailable.size, !state.inStockOnly, isSaved, onBack,
                                { toggle(product.id) }, viewModel::setModel, viewModel::setSize,
                                viewModel::setColor, viewModel::clearFilters, viewModel::toggleSoldOut,
                                viewModel::openBreakdown, { offer = it }
                            )
                        } else {
                            DetailScreen(product, ranking, isSaved, onBack, { toggle(product.id) }, { offer = it })
                        }
                    }
                }
            }
        }
    }

    offer?.let { selected ->
        AlertDialog(
            onDismissRequest = { offer = null },
            title = { Text(selected.store) },
            text = {
                Column(Modifier.verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(PF.gap)) {
                    Text(money(selected.price), style = MaterialTheme.typography.headlineLarge, color = colors.accent)
                    Text(listOf(selected.model, selected.color, selected.size).joinToString(" · "))
                    Text(when (selected.stock) {
                        Stock.IN -> "In stock"
                        Stock.LOW -> selected.note.ifBlank { "Low stock" }
                        Stock.OUT -> "Sold out"
                    })
                    Text(selected.shipping)
                    Text("Demo offer. Prices and stock are simulated. Purchases are unavailable.",
                        style = MaterialTheme.typography.bodyMedium)
                }
            },
            confirmButton = { TextButton(onClick = { offer = null }) { Text("Done") } }
        )
    }
}
