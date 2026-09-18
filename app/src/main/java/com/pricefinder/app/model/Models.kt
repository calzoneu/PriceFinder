package com.pricefinder.app.model

enum class Stock { IN, LOW, OUT }

data class Store(
    val name: String,

    val badge: Long,
    val shipping: String
)

enum class Category(val label: String, val icon: String) {
    SNEAKERS("Sneakers", "👟"),
    BOOTS("Boots & Sandals", "🥾"),
    OUTERWEAR("Outerwear", "🧥"),
    KNITWEAR("Knitwear & Hoodies", "🧶"),
    TOPS("T-shirts & Tops", "👕"),
    JEANS("Jeans & Trousers", "👖"),
    SPORTSWEAR("Sportswear", "🎽"),
    DRESSES("Dresses", "👗"),
    BAGS("Bags", "👜"),
    HATS("Caps & Hats", "🧢"),
    ACCESSORIES("Accessories", "🕶️"),
    CHAINS("Chains & Pendants", "⛓️"),
    JEWELLERY("Jewellery", "💍"),
    WATCHES("Watches", "⌚")
}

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

data class ProductImage(val url: String, val credit: String, val source: String)

data class Product(
    val id: String,
    val name: String,
    val brand: String,
    val category: Category,

    val emoji: String,
    val msrp: Double,
    val models: List<String>,
    val colors: List<String>,
    val sizes: List<String>,
    val stores: List<String>,
    val offers: List<Offer> = emptyList(),
    val image: ProductImage? = null
) {
    val isOneSize: Boolean get() = sizes.size == 1 && sizes.first() == "One size"
}

data class Deal(val product: Product, val offer: Offer) {
    val percent: Int get() = offer.discountPercent
}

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

data class Facets(
    val models: List<String>,
    val colors: List<String>,
    val sizes: List<String>
)

data class Ranking(
    val live: List<Offer>,
    val unavailable: List<Offer>
) {
    val best: Offer? get() = live.firstOrNull()
    val highest: Offer? get() = live.lastOrNull()

    val saving: Double
        get() {
            val b = best ?: return 0.0
            val h = highest ?: return 0.0
            return (h.price - b.price).coerceAtLeast(0.0)
        }
}
