package com.pricefinder.app.ui

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.viewModelScope
import com.pricefinder.app.data.PriceRepository
import com.pricefinder.app.model.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

enum class Tab { Home, Browse, Deals, Saved }
enum class Screen { Tabs, Product, Breakdown }

data class UiState(
    val tab: Tab = Tab.Home,
    val screen: Screen = Screen.Tabs,
    val productId: String = "",
    val filters: Filters = Filters(),
    val inStockOnly: Boolean = true,
    val query: String = "",
    val category: Category? = null,
    val brand: String? = null,
    val dealsCategory: Category? = null,
    val focusSearch: Boolean = false,
    val saved: Set<String> = emptySet(),
    val sizes: Map<Category, String> = emptyMap(),
    val ready: Boolean = false
) {
    val browseSize get() = sizes[category]
}

class PriceFinderViewModel(
    application: Application,
    private val handle: SavedStateHandle
) : AndroidViewModel(application) {
    private val preferences by lazy { application.getSharedPreferences("shopping", 0) }
    private var current by mutableStateOf(UiState())
    var state: UiState
        get() = current
        private set(value) {
            current = value
            handle["tab"] = value.tab.name
            handle["screen"] = value.screen.name
            handle["id"] = value.productId
            handle["model"] = value.filters.model
            handle["color"] = value.filters.color
            handle["size"] = value.filters.size
            handle["stock"] = value.inStockOnly
            handle["query"] = value.query
            handle["category"] = value.category?.name
            handle["brand"] = value.brand
            handle["deals"] = value.dealsCategory?.name
        }

    init {
        viewModelScope.launch {
            val (saved, sizes) = withContext(Dispatchers.IO) {
                PriceRepository.deals() // Warm the generated catalogue away from the UI thread.
                val ids = preferences.getStringSet("saved", null).orEmpty()
                    .filterTo(mutableSetOf()) { PriceRepository.findProduct(it) != null }
                val sizes = Category.entries.mapNotNull { category ->
                    preferences.getString(category.name, null)
                        ?.takeIf { it in PriceRepository.sizes(category) }
                        ?.let { category to it }
                }.toMap()
                ids to sizes
            }
            val id = handle.get<String>("id").orEmpty()
            state = UiState(
                tab = Tab.entries.find { it.name == handle.get<String>("tab") } ?: Tab.Home,
                screen = Screen.entries.find { it.name == handle.get<String>("screen") }
                    ?.takeIf { PriceRepository.findProduct(id) != null } ?: Screen.Tabs,
                productId = id,
                filters = Filters(handle["model"], handle["color"], handle["size"]),
                inStockOnly = handle["stock"] ?: true,
                query = handle["query"] ?: "",
                category = Category.entries.find { it.name == handle.get<String>("category") },
                brand = handle["brand"],
                dealsCategory = Category.entries.find { it.name == handle.get<String>("deals") },
                saved = saved, sizes = sizes, ready = true
            )
        }
    }

    fun setSaved(id: String, saved: Boolean) {
        if (PriceRepository.findProduct(id) == null) return
        val ids = if (saved) state.saved + id else state.saved - id
        preferences.edit().putStringSet("saved", ids).apply()
        state = state.copy(saved = ids)
    }

    fun selectTab(tab: Tab) {
        state = state.copy(tab = tab, screen = Screen.Tabs, focusSearch = false)
    }

    fun openProduct(id: String) {
        val product = PriceRepository.findProduct(id) ?: return
        val size = if (state.tab == Tab.Browse) state.browseSize else null
        // Open exactly the variant advertised by the tapped row, including Deals.
        val offer = PriceRepository.rank(product, Filters(size = size), true).best ?: return
        state = state.copy(
            screen = Screen.Product, productId = id, focusSearch = false,
            filters = Filters(offer.model, offer.color, offer.size), inStockOnly = true
        )
    }

    fun openBreakdown() { state = state.copy(screen = Screen.Breakdown) }

    fun openBrowse(category: Category? = null, focusSearch: Boolean = false) {
        state = state.copy(
            tab = Tab.Browse, screen = Screen.Tabs, category = category,
            brand = null, query = "", focusSearch = focusSearch
        )
    }

    fun searchFocused() { state = state.copy(focusSearch = false) }

    fun back(): Boolean {
        state = when {
            state.screen == Screen.Breakdown -> state.copy(screen = Screen.Product)
            state.screen == Screen.Product -> state.copy(screen = Screen.Tabs)
            state.tab != Tab.Home -> state.copy(tab = Tab.Home, focusSearch = false)
            else -> return false
        }
        return true
    }

    fun setQuery(query: String) { state = state.copy(query = query.take(150)) }
    fun selectCategory(category: Category?) {
        state = state.copy(category = category?.takeUnless { it == state.category }, brand = null)
    }
    fun selectBrand(brand: String?) {
        state = state.copy(brand = brand?.takeUnless { it == state.brand })
    }
    fun resetBrowsing() { state = state.copy(query = "", category = null, brand = null) }
    fun selectDealsCategory(category: Category?) { state = state.copy(dealsCategory = category) }

    private fun rememberSize(category: Category, size: String?) {
        if (size != null && size !in PriceRepository.sizes(category)) return
        preferences.edit().putString(category.name, size).apply()
        state = state.copy(sizes = if (size == null) state.sizes - category else state.sizes + (category to size))
    }

    fun setBrowseSize(size: String?) { state.category?.let { rememberSize(it, size) } }
    fun setModel(model: String?) { state = state.copy(filters = state.filters.copy(model = model)) }
    fun setColor(color: String?) { state = state.copy(filters = state.filters.copy(color = color)) }
    fun setSize(size: String?) {
        PriceRepository.findProduct(state.productId)?.let { rememberSize(it.category, size) }
        state = state.copy(filters = state.filters.copy(size = size))
    }
    fun clearFilters() { state = state.copy(filters = Filters()) }
    fun toggleSoldOut() { state = state.copy(inStockOnly = !state.inStockOnly) }
}
