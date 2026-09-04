package com.pricefinder.app.data

import com.pricefinder.app.model.Category
import com.pricefinder.app.model.Facets
import com.pricefinder.app.model.Filters
import com.pricefinder.app.model.Offer
import com.pricefinder.app.model.Product
import com.pricefinder.app.model.Ranking
import com.pricefinder.app.model.Stock

/**
 * The single seam between the UI and where offers come from.
 *
 * Today it reads [Catalog]. To go live, make these functions suspend and back them
 * with your retailer feeds — nothing above this class needs to change shape.
 */
object PriceRepository {

    val products: List<Product> get() = Catalog.products

    fun product(id: String): Product =
        products.firstOrNull { it.id == id } ?: products.first()

    /** Free-text search across name, brand, category, model names and colours. */
    fun search(query: String, category: Category?, brand: String?): List<Product> {
        val q = query.trim().lowercase()
        return products.filter { p ->
            if (category != null && p.category != category) return@filter false
            if (brand != null && p.brand != brand) return@filter false
            if (q.isEmpty()) return@filter true
            val haystack = buildString {
                append(p.name).append(' ')
                append(p.brand).append(' ')
                append(p.category.label).append(' ')
                append(p.models.joinToString(" ")).append(' ')
                append(p.colors.joinToString(" "))
            }.lowercase()
            haystack.contains(q)
        }
    }

    /**
     * Rank a product's offers.
     *
     * An offer has to satisfy every active filter to appear at all, and has to be in
     * stock to be ranked — an unbeatable price you cannot buy is not a deal, so
     * sold-out listings are returned separately and can never be the winner.
     */
    fun rank(product: Product, filters: Filters, inStockOnly: Boolean): Ranking {
        var matching = product.offers.filter { filters.matches(it) }
        if (inStockOnly) matching = matching.filter { it.isBuyable }

        val live = matching.filter { it.isBuyable }.sortedBy { it.price }
        val gone = matching.filter { it.stock == Stock.OUT }.sortedBy { it.price }
        return Ranking(live = live, unavailable = gone)
    }

    /**
     * Which filter values are worth offering: only values some real listing uses,
     * ordered the way the product declares them (sizes ascending, not offer order).
     */
    fun facets(product: Product): Facets {
        fun ordered(values: List<String>, declared: List<String>): List<String> =
            values.distinct().sortedBy { value ->
                declared.indexOf(value).let { if (it < 0) 99 else it }
            }

        return Facets(
            models = ordered(product.offers.map { it.model }, product.models),
            colors = ordered(product.offers.map { it.color }, product.colors),
            sizes = ordered(product.offers.map { it.size }, product.sizes)
        )
    }

    /** Cheapest buyable price for a product across all variants — the "from" price. */
    fun lowestPrice(product: Product): Double {
        val buyable = product.offers.filter { it.isBuyable }
        val pool: List<Offer> = buyable.ifEmpty { product.offers }
        return pool.minOf { it.price }
    }

    /** How many distinct stores currently have this product in stock. */
    fun storeCount(product: Product): Int =
        product.offers.filter { it.isBuyable }.map { it.store }.distinct().size
}
