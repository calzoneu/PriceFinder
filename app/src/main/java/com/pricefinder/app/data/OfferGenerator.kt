package com.pricefinder.app.data

import com.pricefinder.app.model.Filters
import com.pricefinder.app.model.Offer
import com.pricefinder.app.model.Product
import com.pricefinder.app.model.Stock
import kotlin.math.floor

/**
 * Builds a plausible set of store listings for a product.
 *
 * This exists so the prototype has believable data without a network. It is seeded
 * from the product id, so the same product always produces the same offers — useful
 * for screenshots, demos and tests. Replace the whole object once you have a real feed.
 */
object OfferGenerator {

    /** Small deterministic PRNG (mulberry32). Same seed, same sequence, every run. */
    private class Rng(seed: Int) {
        private var a = seed
        fun next(): Double {
            a += 0x6D2B79F5.toInt()
            var t = (a xor (a ushr 15)) * (1 or a)
            t = (t + ((t xor (t ushr 7)) * (61 or t))) xor t
            return ((t xor (t ushr 14)).toLong() and 0xFFFFFFFFL).toDouble() / 4294967296.0
        }
        fun <T> pick(items: List<T>): T = items[(next() * items.size).toInt().coerceIn(0, items.size - 1)]
    }

    private fun seedOf(text: String): Int {
        var h = -2128831035 // 2166136261 as a signed Int
        for (ch in text) {
            h = h xor ch.code
            h *= 16777619
        }
        return h
    }

    /** Retail prices rarely land on round numbers; give each store a house style. */
    private val endings = listOf(0.99, 0.95, 0.90, 0.00, 0.50, 0.99)

    private fun pricePoint(value: Double, index: Int): Double =
        maxOf(1.0, floor(value) + endings[index % endings.size])

    private val lowStockNotes = listOf("2 left", "3 left", "Last one", "Low stock")

    /**
     * Stock pattern applied across a product's stores. Guarantees at least three
     * buyable listings while still showing a low-stock and a sold-out case.
     */
    private val stockPlan = listOf(
        Stock.IN, Stock.IN, Stock.IN, Stock.LOW, Stock.IN, Stock.OUT, Stock.IN, Stock.IN
    )

    /**
     * The variant a shopper most often lands on: a mid-range size with the first
     * listed colour and model. Every store carries this variant, so a comparison
     * always has something to rank the moment a product is opened.
     */
    fun heroFor(product: Product): Filters = Filters(
        model = product.models.first(),
        color = product.colors.first(),
        size = product.sizes[minOf(2, product.sizes.size - 1)]
    )

    fun offersFor(product: Product): List<Offer> {
        val rng = Rng(seedOf(product.id))
        val hero = heroFor(product)
        val heroSize = hero.size ?: product.sizes.first()
        val heroColor = hero.color ?: product.colors.first()
        val heroModel = hero.model ?: product.models.first()

        val offers = mutableListOf<Offer>()

        fun add(
            store: String,
            price: Double,
            stock: Stock,
            size: String,
            color: String,
            model: String,
            note: String
        ) {
            offers += Offer(
                store = store,
                price = price,
                was = if (price < product.msrp * 0.965) product.msrp else null,
                stock = stock,
                size = size,
                color = color,
                model = model,
                shipping = Stores[store].shipping,
                note = note
            )
        }

        // Every store carries the hero variant, so the default comparison is never empty.
        product.stores.forEachIndexed { i, store ->
            val factor = 0.70 + rng.next() * 0.40
            add(
                store = store,
                price = pricePoint(product.msrp * factor, i),
                stock = stockPlan[i % stockPlan.size],
                size = heroSize,
                color = heroColor,
                model = heroModel,
                note = rng.pick(lowStockNotes)
            )
        }

        // Some stores also list a different size, colour or model.
        product.stores.forEachIndexed { i, store ->
            if (rng.next() > 0.58) return@forEachIndexed
            val size = rng.pick(product.sizes)
            val color = rng.pick(product.colors)
            val model = rng.pick(product.models)
            if (size == heroSize && color == heroColor && model == heroModel) return@forEachIndexed

            val factor = 0.66 + rng.next() * 0.46
            val roll = rng.next()
            add(
                store = store,
                price = pricePoint(product.msrp * factor, i + 2),
                stock = when {
                    roll < 0.18 -> Stock.OUT
                    roll < 0.32 -> Stock.LOW
                    else -> Stock.IN
                },
                size = size,
                color = color,
                model = model,
                note = rng.pick(lowStockNotes)
            )
        }

        return offers
    }
}
