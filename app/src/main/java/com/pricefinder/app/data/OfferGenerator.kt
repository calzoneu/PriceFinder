package com.pricefinder.app.data

import com.pricefinder.app.model.Filters
import com.pricefinder.app.model.Offer
import com.pricefinder.app.model.Product
import com.pricefinder.app.model.Stock
import kotlin.math.floor

object OfferGenerator {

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
        var h = -2128831035
        for (ch in text) {
            h = h xor ch.code
            h *= 16777619
        }
        return h
    }

    private val endings = listOf(0.99, 0.95, 0.90, 0.00, 0.50, 0.99)

    private fun pricePoint(value: Double, index: Int): Double =
        maxOf(1.0, floor(value) + endings[index % endings.size])

    private val lowStockNotes = listOf("2 left", "3 left", "Last one", "Low stock")

    private val stockPlan = listOf(
        Stock.IN, Stock.IN, Stock.IN, Stock.LOW, Stock.IN, Stock.OUT, Stock.IN, Stock.IN
    )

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
