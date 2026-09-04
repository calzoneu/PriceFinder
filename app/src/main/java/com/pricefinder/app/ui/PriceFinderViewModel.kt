package com.pricefinder.app.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.pricefinder.app.data.Catalog
import com.pricefinder.app.data.PriceRepository
import com.pricefinder.app.model.Category
import com.pricefinder.app.model.Facets
import com.pricefinder.app.model.Filters
import com.pricefinder.app.model.Product
import com.pricefinder.app.model.Ranking

enum class Screen { Search, Results, Detail }

data class UiState(
    val screen: Screen = Screen.Results,
    val productId: String = "am90",
    val filters: Filters = Filters(),
    val inStockOnly: Boolean = true,
    val query: String = "",
    val category: Category? = null,
    val brand: String? = null
)

class PriceFinderViewModel : ViewModel() {

    var state by mutableStateOf(
        UiState(filters = Catalog.heroFilters(PriceRepository.product("am90")))
    )
        private set

    val product: Product get() = PriceRepository.product(state.productId)

    val ranking: Ranking
        get() = PriceRepository.rank(product, state.filters, state.inStockOnly)

    val facets: Facets get() = PriceRepository.facets(product)

    val visibleProducts: List<Product>
        get() = PriceRepository.search(state.query, state.category, state.brand)

    // ---- navigation ----

    fun openProduct(id: String) {
        val p = PriceRepository.product(id)
        state = state.copy(
            screen = Screen.Results,
            productId = id,
            filters = Catalog.heroFilters(p)
        )
    }

    fun goTo(screen: Screen) {
        state = state.copy(screen = screen)
    }

    // ---- browsing ----

    fun setQuery(query: String) {
        state = if (query.isBlank()) {
            state.copy(query = query)
        } else {
            // Typing is a fresh intent: drop the category and brand chips.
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

    // ---- filtering ----

    fun applyFilters(filters: Filters, inStockOnly: Boolean) {
        state = state.copy(filters = filters, inStockOnly = inStockOnly, screen = Screen.Results)
    }

    fun clearFilters() {
        state = state.copy(filters = Filters())
    }
}
