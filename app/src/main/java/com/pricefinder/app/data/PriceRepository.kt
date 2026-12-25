package com.pricefinder.app.data

import com.pricefinder.app.model.Category
import com.pricefinder.app.model.Deal
import com.pricefinder.app.model.Facets
import com.pricefinder.app.model.Filters
import com.pricefinder.app.model.Offer
import com.pricefinder.app.model.Product
import com.pricefinder.app.model.Ranking
import com.pricefinder.app.model.Stock

/** Read-only queries over the static catalogue. Derived data is built once. */
object PriceRepository {

    private data class IndexedProduct(
        val product: Product,
        val searchableText: String,
        val facets: Facets,
        val bestOffer: Offer?
    )

    private val index: List<IndexedProduct> by lazy(LazyThreadSafetyMode.PUBLICATION) {
        Catalog.products.map { product ->
            val searchableText = buildString {
                append(product.name).append(' ')
                append(product.brand).append(' ')
                append(product.category.label).append(' ')
                append(product.models.joinToString(" ")).append(' ')
                append(product.colors.joinToString(" "))
            }.lowercase()
            IndexedProduct(product, searchableText, createFacets(product), bestBuyable(product.offers))
        }
    }
    private val byId: Map<String, Product> by lazy { index.associate { it.product.id to it.product } }
    private val facetsById: Map<String, Facets> by lazy { index.associate { it.product.id to it.facets } }
    private val categorySizes: Map<Category, List<String>> by lazy {
        Category.entries.associateWith { category ->
            index.asSequence()
                .filter { it.product.category == category }
                .flatMap { it.product.sizes.asSequence() }
                .filterNot { it.equals("One size", ignoreCase = true) }
                .distinct()
                .filter { size -> index.any { it.product.category == category && size in it.facets.sizes } }
                .toList()
        }
    }
    private val allDeals: List<Deal> by lazy {
        index.mapNotNull { row -> row.bestOffer?.let { Deal(row.product, it) } }
            .filter { it.percent > 0 }
            .sortedWith(compareByDescending<Deal> { it.percent }.thenBy { it.offer.price })
    }

    val products: List<Product> get() = Catalog.products

    fun product(id: String): Product = findProduct(id) ?: products.first()

    fun findProduct(id: String): Product? = byId[id]

    private fun matchingProducts(query: String, category: Category?, brand: String?): Sequence<IndexedProduct> {
        val words = query.lowercase().split(' ').filter { it.isNotBlank() }
        return index.asSequence()
            .filter { row -> category == null || row.product.category == category }
            .filter { row -> brand == null || row.product.brand == brand }
            .filter { row -> words.all(row.searchableText::contains) }
    }

    fun search(query: String, category: Category?, brand: String?): List<Product> =
        matchingProducts(query, category, brand).map { it.product }.toList()

    /** One cheapest buyable offer per matching product; unavailable offers never win. */
    fun results(query: String, category: Category?, brand: String?, size: String?): List<Deal> {
        val selectedSize = size?.takeIf { it.isNotBlank() }
        val matches = matchingProducts(query, category, brand)
            .mapNotNull { row ->
                val offer = if (selectedSize == null) row.bestOffer else
                    row.product.offers.asSequence()
                        .filter { it.isBuyable && it.size.equals(selectedSize, ignoreCase = true) }
                        .minByOrNull { it.price }
                offer?.let { Deal(row.product, it) }
            }
        return if (selectedSize != null) {
            matches.sortedWith(compareBy<Deal> { it.offer.price }.thenBy { it.product.name })
        } else {
            matches.sortedWith(compareByDescending<Deal> { it.percent }.thenBy { it.offer.price })
        }.toList()
    }

    fun rank(product: Product, filters: Filters, inStockOnly: Boolean): Ranking {
        val matching = product.offers.filter { filters.matches(it) }
        val live = matching.filter { it.isBuyable }.sortedBy { it.price }
        val gone = if (inStockOnly) emptyList() else matching.filter { it.stock == Stock.OUT }.sortedBy { it.price }
        return Ranking(live = live, unavailable = gone)
    }

    fun facets(product: Product): Facets =
        facetsById[product.id]?.takeIf { byId[product.id] === product } ?: createFacets(product)

    private fun createFacets(product: Product): Facets {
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

    fun sizes(category: Category?): List<String> = category?.let { categorySizes[it].orEmpty() }.orEmpty()

    fun lowestPrice(product: Product): Double =
        bestBuyable(product.offers)?.price ?: product.offers.minOf { it.price }

    fun deals(category: Category? = null): List<Deal> =
        if (category == null) allDeals else allDeals.filter { it.product.category == category }

    fun storeCount(product: Product): Int =
        product.offers.asSequence().filter { it.isBuyable }.map { it.store }.distinct().count()

    private fun bestBuyable(offers: List<Offer>): Offer? =
        offers.asSequence().filter { it.isBuyable }.minByOrNull { it.price }
}
