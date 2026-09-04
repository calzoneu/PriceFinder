package com.pricefinder.app.model

/** Availability of a single listing. Only IN and LOW can win a comparison. */
enum class Stock { IN, LOW, OUT }

/** A shop we compare against. */
data class Store(
    val name: String,
    /** Brand colour used for the round store badge, as 0xAARRGGBB. */
    val badge: Long,
    val shipping: String
)

/** Product groupings used by the browse screen. */
enum class Category(val label: String, val icon: String) {
    SNEAKERS("Sneakers", "👟"),
    BOOTS("Boots & Sandals", "🥾"),
    OUTERWEAR("Outerwear", "🧥"),
    KNITWEAR("Knitwear & Hoodies", "🧶"),
    JEANS_TOPS("Jeans & Tops", "👖"),
    DRESSES("Dresses", "👗"),
    BAGS("Bags", "👜"),
    ACCESSORIES("Accessories", "🕶️"),
    JEWELLERY("Jewellery", "💍"),
    WATCHES("Watches", "⌚")
}

/**
 * One listing of one product variant at one store.
 *
 * [was] is the retailer's reference price and is null when the item is not discounted.
 */
data class Offer(
    val store: String,
    val price: Double,
    val was: Double?,
    val stock: Stock,
    val size: String,
    val color: String,
    val model: String,
    val shipping: String,
    val note: String = ""
) {
    val discountPercent: Int
        get() = if (was == null || was <= price) 0
        else Math.round((1.0 - price / was) * 100).toInt()

    val isBuyable: Boolean get() = stock != Stock.OUT
}

/**
 * A product we can compare. [sizes], [colors] and [models] are the declared vocabulary;
 * the filter sheet only ever offers values that at least one real offer uses.
 */
data class Product(
    val id: String,
    val name: String,
    val brand: String,
    val category: Category,
    val emoji: String,
    /** Soft tile colour behind the product emoji, as 0xAARRGGBB. */
    val tint: Long,
    val msrp: Double,
    val models: List<String>,
    val colors: List<String>,
    val sizes: List<String>,
    val stores: List<String>,
    val offers: List<Offer> = emptyList()
) {
    val isOneSize: Boolean get() = sizes.size == 1 && sizes.first() == "One size"
}

/** The shopper's variant choice. A null field means "any". */
data class Filters(
    val model: String? = null,
    val color: String? = null,
    val size: String? = null
) {
    fun matches(offer: Offer): Boolean =
        (model == null || offer.model == model) &&
            (color == null || offer.color == color) &&
            (size == null || offer.size == size)

    val activeCount: Int get() = listOfNotNull(model, color, size).size
}

/** The values the filter sheet should offer for a given product. */
data class Facets(
    val models: List<String>,
    val colors: List<String>,
    val sizes: List<String>
)

/**
 * The outcome of a comparison.
 *
 * [live] is sorted low to high and only contains offers you can actually buy;
 * [unavailable] is shown separately and can never produce a winner.
 */
data class Ranking(
    val live: List<Offer>,
    val unavailable: List<Offer>
) {
    val best: Offer? get() = live.firstOrNull()
    val highest: Offer? get() = live.lastOrNull()

    /** What the shopper avoids paying by taking the winner over the priciest match. */
    val saving: Double
        get() {
            val b = best ?: return 0.0
            val h = highest ?: return 0.0
            return (h.price - b.price).coerceAtLeast(0.0)
        }
}
