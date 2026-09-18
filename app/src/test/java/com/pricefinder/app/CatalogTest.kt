package com.pricefinder.app

import com.pricefinder.app.data.Catalog
import com.pricefinder.app.data.PriceRepository
import com.pricefinder.app.data.ProductImages
import com.pricefinder.app.data.Stores
import com.pricefinder.app.model.Category
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class CatalogTest {

    @Test
    fun `every store a product lists is a known retailer`() {
        for (product in Catalog.products) {
            val unknown = product.stores.filterNot { it in Stores }
            assertTrue("${product.name} lists unknown stores $unknown — typo, or add them to Stores", unknown.isEmpty())
        }
    }

    @Test
    fun `product ids are unique`() {

        val dupes = Catalog.products.groupBy { it.id }.filterValues { it.size > 1 }.keys
        assertTrue("Duplicate product ids: $dupes", dupes.isEmpty())
    }

    @Test
    fun `no product lists the same store twice`() {
        for (product in Catalog.products) {
            assertEquals(product.name, product.stores.size, product.stores.distinct().size)
        }
    }

    @Test
    fun `every product is compared across plenty of stores`() {
        for (product in Catalog.products) {
            assertTrue(
                "${product.name} is only carried by ${product.stores.size} stores",
                product.stores.size >= 12
            )
        }
    }

    @Test
    fun `every category has products`() {
        for (category in Category.entries) {
            assertTrue("${category.label} is empty", Catalog.countIn(category) > 0)
        }
    }

    @Test
    fun `search matches every word in any order`() {
        val hits = PriceRepository.search("gold cuban", category = null, brand = null)
        assertTrue("Expected the Cuban link chains", hits.any { it.id == "cubanlink" })
        assertTrue(hits.all { "cuban" in it.name.lowercase() })
    }

    @Test
    fun `every photo belongs to a real product and is credited`() {
        val ids = Catalog.products.map { it.id }.toSet()
        for (id in ProductImages.ids) {
            assertTrue("Photo for unknown product $id", id in ids)
            val image = ProductImages[id]!!
            assertTrue("$id photo is not https", image.url.startsWith("https://"))
            assertTrue("$id photo has no credit", image.credit.isNotBlank())
            assertTrue("$id photo has no source page", image.source.startsWith("https://commons.wikimedia.org/"))
        }
    }

    @Test
    fun `deals are real markdowns, biggest first`() {
        val deals = PriceRepository.deals()
        assertTrue("Expected some deals", deals.isNotEmpty())
        assertTrue(deals.all { it.percent > 0 && it.offer.isBuyable })
        assertEquals(deals.sortedByDescending { it.percent }.map { it.percent }, deals.map { it.percent })

        for (deal in deals) {
            assertEquals(PriceRepository.lowestPrice(deal.product), deal.offer.price, 0.001)
        }
    }
}
