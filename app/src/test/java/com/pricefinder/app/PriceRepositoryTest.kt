package com.pricefinder.app

import com.pricefinder.app.data.PriceRepository
import com.pricefinder.app.model.Category
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class PriceRepositoryTest {

    @Test
    fun `findProduct returns exact id and null for unknown id`() {
        assertEquals("am90", PriceRepository.findProduct("am90")?.id)
        assertNull(PriceRepository.findProduct("missing-product"))
    }

    @Test
    fun `category sizes are unique and omit one size`() {
        val sneakerSizes = PriceRepository.sizes(Category.SNEAKERS)
        assertEquals((40..45).map { it.toString() }, sneakerSizes)
        assertEquals(sneakerSizes.size, sneakerSizes.distinct().size)
        assertFalse(sneakerSizes.any { it.equals("One size", ignoreCase = true) })
        assertEquals(emptyList<String>(), PriceRepository.sizes(null))
        assertEquals(emptyList<String>(), PriceRepository.sizes(Category.BAGS))
    }

    @Test
    fun `results choose the cheapest buyable offer in the requested size`() {
        val result = PriceRepository.results("air max 90", Category.SNEAKERS, null, "42")
        assertTrue(result.isNotEmpty())
        assertTrue(result.all { it.product.name.contains("Air Max 90", ignoreCase = true) })
        assertTrue(result.all { it.offer.size.equals("42", ignoreCase = true) && it.offer.isBuyable })
        assertEquals(result.sortedBy { it.offer.price }.map { it.offer.price }, result.map { it.offer.price })
        for (deal in result) {
            val cheapest = deal.product.offers.filter { it.isBuyable && it.size == deal.offer.size }.minOf { it.price }
            assertEquals(cheapest, deal.offer.price, 0.001)
        }
    }

    @Test
    fun `results without size use each product cheapest buyable offer`() {
        val result = PriceRepository.results("cuban", Category.CHAINS, null, null)
        assertTrue(result.any { it.product.id == "cubanlink" })
        for (deal in result) {
            assertTrue(deal.offer.isBuyable)
            assertEquals(PriceRepository.lowestPrice(deal.product), deal.offer.price, 0.001)
        }
    }

    @Test
    fun `invalid filters return no results and blank size behaves as no size`() {
        assertTrue(PriceRepository.results("", Category.SNEAKERS, null, "not-a-size").isEmpty())
        assertTrue(PriceRepository.results("no matching product", null, null, null).isEmpty())
        assertEquals(
            PriceRepository.results("cuban", Category.CHAINS, null, null),
            PriceRepository.results("cuban", Category.CHAINS, null, "  ")
        )
    }
}
