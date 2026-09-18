package com.pricefinder.app.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocalOffer
import androidx.compose.material.icons.outlined.GridView
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.LocalOffer
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.lifecycle.viewmodel.compose.viewModel
import com.pricefinder.app.ui.screens.BrowseScreen
import com.pricefinder.app.ui.screens.DealsScreen
import com.pricefinder.app.ui.screens.DetailScreen
import com.pricefinder.app.ui.screens.HomeScreen
import com.pricefinder.app.ui.screens.ProductScreen
import com.pricefinder.app.ui.theme.PF
import kotlinx.coroutines.launch

private data class TabItem(val tab: Tab, val label: String, val icon: ImageVector, val selectedIcon: ImageVector)

private val tabItems = listOf(
    TabItem(Tab.Home, "Home", Icons.Outlined.Home, Icons.Filled.Home),
    TabItem(Tab.Browse, "Browse", Icons.Outlined.GridView, Icons.Filled.GridView),
    TabItem(Tab.Deals, "Deals", Icons.Outlined.LocalOffer, Icons.Filled.LocalOffer)
)

@Composable
fun PriceFinderApp(viewModel: PriceFinderViewModel = viewModel()) {
    val state = viewModel.state
    val colors = PF.colors
    val snackbar = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    val homeList = rememberLazyListState()
    val browseList = rememberLazyListState()
    val dealsList = rememberLazyListState()

    fun say(message: String) {
        scope.launch {
            snackbar.currentSnackbarData?.dismiss()
            snackbar.showSnackbar(message, duration = SnackbarDuration.Short)
        }
    }

    val onVisitStore: (String) -> Unit = { store -> say("Demo mode — this opens the $store product page.") }
    val onSaved = { say("Saved products live here in the full app.") }

    BackHandler(enabled = state.screen != Screen.Tabs || state.tab != Tab.Home) {
        viewModel.back()
    }

    Scaffold(
        containerColor = colors.paper,
        snackbarHost = { SnackbarHost(snackbar) },
        bottomBar = {
            if (state.screen == Screen.Tabs) {
                NavigationBar(containerColor = colors.surface) {
                    tabItems.forEach { item ->
                        val selected = state.tab == item.tab
                        NavigationBarItem(
                            selected = selected,
                            onClick = { viewModel.selectTab(item.tab) },
                            icon = { Icon(if (selected) item.selectedIcon else item.icon, contentDescription = null) },
                            label = { Text(item.label) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = colors.ink,
                                selectedTextColor = colors.ink,
                                indicatorColor = colors.accentSoft,
                                unselectedIconColor = colors.ink3,
                                unselectedTextColor = colors.ink3
                            )
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        Box(
            Modifier
                .fillMaxSize()
                .background(colors.paper)
                .padding(innerPadding)
        ) {
            when (state.screen) {
                Screen.Tabs -> when (state.tab) {
                    Tab.Home -> HomeScreen(
                        listState = homeList,
                        onSearch = { viewModel.openBrowse(focusSearch = true) },
                        onCategory = { viewModel.openBrowse(category = it) },
                        onAllCategories = { viewModel.openBrowse() },
                        onOpenProduct = viewModel::openProduct,
                        onMoreDeals = { viewModel.selectTab(Tab.Deals) },
                        onSaved = onSaved
                    )

                    Tab.Browse -> BrowseScreen(
                        listState = browseList,
                        query = state.query,
                        category = state.category,
                        brand = state.brand,
                        products = viewModel.visibleProducts,
                        focusSearch = state.focusSearch,
                        onSearchFocused = viewModel::searchFocused,
                        onQueryChange = viewModel::setQuery,
                        onCategory = viewModel::selectCategory,
                        onBrand = viewModel::selectBrand,
                        onReset = viewModel::resetBrowsing,
                        onOpenProduct = viewModel::openProduct
                    )

                    Tab.Deals -> DealsScreen(
                        listState = dealsList,
                        deals = viewModel.deals,
                        category = state.dealsCategory,
                        onCategory = viewModel::selectDealsCategory,
                        onOpenProduct = viewModel::openProduct
                    )
                }

                Screen.Product -> ProductScreen(
                    product = viewModel.product,
                    facets = viewModel.facets,
                    filters = state.filters,
                    ranking = viewModel.ranking,
                    soldOutCount = viewModel.soldOutCount,
                    showingSoldOut = !state.inStockOnly,
                    onBack = { viewModel.back() },
                    onSaved = onSaved,
                    onModel = viewModel::setModel,
                    onSize = viewModel::setSize,
                    onColor = viewModel::setColor,
                    onClearFilters = viewModel::clearFilters,
                    onToggleSoldOut = viewModel::toggleSoldOut,
                    onBreakdown = viewModel::openBreakdown,
                    onVisitStore = onVisitStore
                )

                Screen.Breakdown -> DetailScreen(
                    product = viewModel.product,
                    ranking = viewModel.ranking,
                    onBack = { viewModel.back() },
                    onAlert = { say("Price alerts would notify you on a drop.") },
                    onVisitStore = onVisitStore
                )
            }
        }
    }
}
