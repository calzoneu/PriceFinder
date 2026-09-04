package com.pricefinder.app

import com.pricefinder.app.data.Catalog
import com.pricefinder.app.data.PriceRepository
import com.pricefinder.app.model.Filters
import com.pricefinder.app.model.Stock
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * The rules the whole app rests on: the winner is the cheapest offer you can
 * actually buy that matches every filter. These run on the JVM — no device needed.
 * Run them with:  ./gradlew test
 */
class RankingTest {

    @Test
    fun `every product opens with a comparable set of offers`() {
        for (product in PriceRepository.products) {
            val ranking = PriceRepository.rank(product, Catalog.heroFilters(product), inStockOnly = true)
            assertTrue(
                "${product.name} should open with at least 3 buyable offers, had ${ranking.live.size}",
                ranking.live.size >= 3
            )
        }
    }

    @Test
    fun `winner is the cheapest buyable matching offer`() {
        for (product in PriceRepository.products) {
            val ranking = PriceRepository.rank(product, Catalog.heroFilters(product), inStockOnly = true)
            val best = ranking.best
            assertNotNull("${product.name} produced no winner", best)
            assertEquals(
                "${product.name} did not promote the cheapest offer",
                ranking.live.minOf { it.price },
                best!!.price,
                0.001
            )
        }
    }

    @Test
    fun `sold out listings can never win`() {
        for (product in PriceRepository.products) {
            // Deliberately relax the stock filter so sold-out offers are in scope.
            val ranking = PriceRepository.rank(product, Filters(), inStockOnly = false)
            assertTrue(
                "${product.name} ranked a sold-out listing",
                ranking.live.none { it.stock == Stock.OUT }
            )
            assertTrue(
                "${product.name} put a buyable offer in the unavailable list",
                ranking.unavailable.all { it.stock == Stock.OUT }
            )
            ranking.best?.let { assertTrue(it.isBuyable) }
        }
    }

    @Test
    fun `filters actually narrow the result`() {
        val product = PriceRepository.product("am90")
        val unfiltered = PriceRepository.rank(product, Filters(), inStockOnly = true)
        val filtered = PriceRepository.rank(
            product,
            Catalog.heroFilters(product),
            inStockOnly = true
        )
        assertTrue(
            "Filtering should not widen the result",
            filtered.live.size <= unfiltered.live.size
        )
        val hero = Catalog.heroFilters(product)
        assertTrue(
            "A filtered offer did not match the filter",
            filtered.live.all { hero.matches(it) }
        )
    }

    @Test
    fun `saving is measured against the priciest matching store`() {
        val product = PriceRepository.product("nuptse")
        val ranking = PriceRepository.rank(product, Catalog.heroFilters(product), inStockOnly = true)
        val expected = ranking.live.maxOf { it.price } - ranking.live.minOf { it.price }
        assertEquals(expected, ranking.saving, 0.001)
    }

    @Test
    fun `filter options only offer values a real listing uses`() {
        for (product in PriceRepository.products) {
            val facets = PriceRepository.facets(product)
            val sizes = product.offers.map { it.size }.toSet()
            val colors = product.offers.map { it.color }.toSet()
            val models = product.offers.map { it.model }.toSet()

            assertTrue(facets.sizes.all { it in sizes })
            assertTrue(facets.colors.all { it in colors })
            assertTrue(facets.models.all { it in models })
            assertFalse("${product.name} offered no sizes at all", facets.sizes.isEmpty())
        }
    }

    @Test
    fun `discount is only shown when there is a real markdown`() {
        for (product in PriceRepository.products) {
            for (offer in product.offers) {
                if (offer.was == null) {
                    assertEquals(0, offer.discountPercent)
                } else {
                    assertTrue(
                        "${product.name} at ${offer.store} has a reference price below its price",
                        offer.was > offer.price
                    )
                }
            }
        }
    }

    @Test
    fun `offers are reproducible across runs`() {
        val first = Catalog.products.first { it.id == "samba" }.offers
        val second = com.pricefinder.app.data.OfferGenerator.offersFor(
            Catalog.products.first { it.id == "samba" }
        )
        assertEquals(first.map { it.store to it.price }, second.map { it.store to it.price })
    }
}
