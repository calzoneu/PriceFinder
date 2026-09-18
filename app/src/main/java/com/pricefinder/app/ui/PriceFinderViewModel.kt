package com.pricefinder.app.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.pricefinder.app.data.Catalog
import com.pricefinder.app.data.PriceRepository
import com.pricefinder.app.model.Category
import com.pricefinder.app.model.Deal
import com.pricefinder.app.model.Facets
import com.pricefinder.app.model.Filters
import com.pricefinder.app.model.Product
import com.pricefinder.app.model.Ranking

enum class Tab { Home, Browse, Deals }

enum class Screen { Tabs, Product, Breakdown }

data class UiState(
    val tab: Tab = Tab.Home,
    val screen: Screen = Screen.Tabs,
    val productId: String = "am90",
    val filters: Filters = Filters(),
    val inStockOnly: Boolean = true,
    val query: String = "",
    val category: Category? = null,
    val brand: String? = null,
    val dealsCategory: Category? = null,

    val focusSearch: Boolean = false
)

class PriceFinderViewModel : ViewModel() {

    var state by mutableStateOf(UiState())
        private set

    val product: Product get() = PriceRepository.product(state.productId)

    val ranking: Ranking
        get() = PriceRepository.rank(product, state.filters, state.inStockOnly)

    val soldOutCount: Int
        get() = PriceRepository.rank(product, state.filters, inStockOnly = false).unavailable.size

    val facets: Facets get() = PriceRepository.facets(product)

    val visibleProducts: List<Product>
        get() = PriceRepository.search(state.query, state.category, state.brand)

    val deals: List<Deal> get() = PriceRepository.deals(state.dealsCategory)

    fun selectTab(tab: Tab) {
        state = state.copy(tab = tab, screen = Screen.Tabs, focusSearch = false)
    }

    fun openProduct(id: String) {
        val p = PriceRepository.product(id)
        state = state.copy(
            screen = Screen.Product,
            productId = id,
            filters = Catalog.heroFilters(p),
            inStockOnly = true
        )
    }

    fun openBreakdown() {
        state = state.copy(screen = Screen.Breakdown)
    }

    fun openBrowse(category: Category? = null, focusSearch: Boolean = false) {
        state = state.copy(
            tab = Tab.Browse,
            screen = Screen.Tabs,
            category = category,
            brand = null,
            query = if (category != null) "" else state.query,
            focusSearch = focusSearch
        )
    }

    fun searchFocused() {
        state = state.copy(focusSearch = false)
    }

    fun back(): Boolean {
        state = when {
            state.screen == Screen.Breakdown -> state.copy(screen = Screen.Product)
            state.screen == Screen.Product -> state.copy(screen = Screen.Tabs)
            state.tab != Tab.Home -> state.copy(tab = Tab.Home)
            else -> return false
        }
        return true
    }

    fun setQuery(query: String) {
        state = if (query.isBlank()) {
            state.copy(query = query)
        } else {

            state.copy(query = query, category = null, brand = null)
        }
    }

    fun selectCategory(category: Category?) {
        state = state.copy(
            category = if (state.category == category) null else category,
            brand = if (category != null) null else state.brand
        )
    }

    fun selectBrand(brand: String?) {
        state = state.copy(brand = if (state.brand == brand) null else brand)
    }

    fun resetBrowsing() {
        state = state.copy(query = "", category = null, brand = null)
    }

    fun selectDealsCategory(category: Category?) {
        state = state.copy(dealsCategory = category)
    }

    fun setModel(model: String?) {
        state = state.copy(filters = state.filters.copy(model = model))
    }

    fun setSize(size: String?) {
        state = state.copy(filters = state.filters.copy(size = size))
    }

    fun setColor(color: String?) {
        state = state.copy(filters = state.filters.copy(color = color))
    }

    fun clearFilters() {
        state = state.copy(filters = Filters())
    }

    fun toggleSoldOut() {
        state = state.copy(inStockOnly = !state.inStockOnly)
    }
}
