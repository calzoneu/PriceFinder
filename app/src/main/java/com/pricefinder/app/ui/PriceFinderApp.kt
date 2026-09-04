package com.pricefinder.app.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.pricefinder.app.ui.screens.DetailScreen
import com.pricefinder.app.ui.screens.ResultsScreen
import com.pricefinder.app.ui.screens.SearchScreen
import com.pricefinder.app.ui.theme.PF
import kotlinx.coroutines.launch

@Composable
fun PriceFinderApp(viewModel: PriceFinderViewModel = viewModel()) {
    val state = viewModel.state
    val colors = PF.colors
    val snackbar = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    var showFilters by remember { mutableStateOf(false) }

    fun say(message: String) {
        scope.launch {
            snackbar.currentSnackbarData?.dismiss()
            snackbar.showSnackbar(message, duration = SnackbarDuration.Short)
        }
    }

    Scaffold(
        containerColor = colors.surface,
        snackbarHost = { SnackbarHost(snackbar) }
    ) { innerPadding ->
        Box(
            Modifier
                .fillMaxSize()
                .background(colors.surface)
                .padding(innerPadding)
        ) {
            when (state.screen) {
                Screen.Search -> SearchScreen(
                    query = state.query,
                    category = state.category,
                    brand = state.brand,
                    products = viewModel.visibleProducts,
                    onQueryChange = viewModel::setQuery,
                    onCategory = viewModel::selectCategory,
                    onBrand = viewModel::selectBrand,
                    onReset = viewModel::resetBrowsing,
                    onOpenProduct = viewModel::openProduct,
                    onSaved = { say("Saved products live here in the full app.") }
                )

                Screen.Results -> ResultsScreen(
                    product = viewModel.product,
                    filters = state.filters,
                    ranking = viewModel.ranking,
                    onBack = { viewModel.goTo(Screen.Search) },
                    onOpenFilters = { showFilters = true },
                    onClearFilters = viewModel::clearFilters,
                    onBreakdown = { viewModel.goTo(Screen.Detail) },
                    onVisitStore = { store -> say("Demo mode — this opens the $store product page.") }
                )

                Screen.Detail -> DetailScreen(
                    product = viewModel.product,
                    ranking = viewModel.ranking,
                    onBack = { viewModel.goTo(Screen.Results) },
                    onAlert = { say("Price alerts would notify you on a drop.") },
                    onVisitStore = { store -> say("Demo mode — this opens the $store product page.") }
                )
            }
        }
    }

    if (showFilters) {
        FilterSheet(
            product = viewModel.product,
            facets = viewModel.facets,
            filters = state.filters,
            inStockOnly = state.inStockOnly,
            onDismiss = { showFilters = false },
            onApply = { filters, inStockOnly ->
                viewModel.applyFilters(filters, inStockOnly)
                showFilters = false
            }
        )
    }
}
