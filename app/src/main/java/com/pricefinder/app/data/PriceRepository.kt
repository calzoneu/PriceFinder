package com.pricefinder.app.data

import com.pricefinder.app.model.Category
import com.pricefinder.app.model.Deal
import com.pricefinder.app.model.Facets
import com.pricefinder.app.model.Filters
import com.pricefinder.app.model.Offer
import com.pricefinder.app.model.Product
import com.pricefinder.app.model.Ranking
import com.pricefinder.app.model.Stock

object PriceRepository {

    val products: List<Product> get() = Catalog.products

    fun product(id: String): Product =
        products.firstOrNull { it.id == id } ?: products.first()

    fun search(query: String, category: Category?, brand: String?): List<Product> {
        val words = query.lowercase().split(' ').filter { it.isNotBlank() }
        return products.filter { p ->
            if (category != null && p.category != category) return@filter false
            if (brand != null && p.brand != brand) return@filter false
            if (words.isEmpty()) return@filter true
            val haystack = buildString {
                append(p.name).append(' ')
                append(p.brand).append(' ')
                append(p.category.label).append(' ')
                append(p.models.joinToString(" ")).append(' ')
                append(p.colors.joinToString(" "))
            }.lowercase()
            words.all { haystack.contains(it) }
        }
    }

    fun rank(product: Product, filters: Filters, inStockOnly: Boolean): Ranking {
        var matching = product.offers.filter { filters.matches(it) }
        if (inStockOnly) matching = matching.filter { it.isBuyable }

        val live = matching.filter { it.isBuyable }.sortedBy { it.price }
        val gone = matching.filter { it.stock == Stock.OUT }.sortedBy { it.price }
        return Ranking(live = live, unavailable = gone)
    }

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

    fun lowestPrice(product: Product): Double {
        val buyable = product.offers.filter { it.isBuyable }
        val pool: List<Offer> = buyable.ifEmpty { product.offers }
        return pool.minOf { it.price }
    }

    fun deals(category: Category? = null): List<Deal> =
        products
            .filter { category == null || it.category == category }
            .mapNotNull { p -> p.offers.filter { it.isBuyable }.minByOrNull { it.price }?.let { Deal(p, it) } }
            .filter { it.percent > 0 }
            .sortedWith(compareByDescending<Deal> { it.percent }.thenBy { it.offer.price })

    fun storeCount(product: Product): Int =
        product.offers.filter { it.isBuyable }.map { it.store }.distinct().size
}
