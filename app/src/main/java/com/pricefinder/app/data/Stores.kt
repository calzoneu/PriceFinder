package com.pricefinder.app.data

import com.pricefinder.app.model.Store

/**
 * The retailers this prototype compares against.
 *
 * In a production build this table would come from your affiliate network account
 * rather than being hard-coded — see README for where that plugs in.
 */
object Stores {

    private val all = listOf(
        Store("Zalando", 0xFF2E5BE8, "Free delivery"),
        Store("ASOS", 0xFF1D2330, "Free over €35"),
        Store("About You", 0xFF6B4BD6, "Free over €75"),
        Store("Foot Locker", 0xFFC4302B, "€4.95 delivery"),
        Store("JD Sports", 0xFF0E5A44, "€4.95 delivery"),
        Store("Snipes", 0xFFD2231A, "Free over €50"),
        Store("Size?", 0xFF2B2F36, "€4.95 delivery"),
        Store("BSTN", 0xFF101215, "€5 delivery"),
        Store("END.", 0xFF111318, "€9 express"),
        Store("SSENSE", 0xFF22252C, "Free over €200"),
        Store("Farfetch", 0xFF1B2A5B, "€12 delivery"),
        Store("Mytheresa", 0xFF8C2B36, "Free delivery"),
        Store("Net-a-Porter", 0xFF171717, "Free express"),
        Store("Selfridges", 0xFFA88400, "Free over €150"),
        Store("Flannels", 0xFF1D1D1D, "€6 delivery"),
        Store("Nordstrom", 0xFF3A3A3A, "Free delivery"),
        Store("Amazon", 0xFFD07A1E, "Free delivery"),
        Store("eBay", 0xFF3C8F3C, "€6.90 delivery"),
        Store("Otto", 0xFFB03060, "Free delivery"),
        Store("Nike", 0xFF22252C, "Free for members"),
        Store("adidas", 0xFF14161A, "Free for members"),
        Store("Sunglass Hut", 0xFF1A1C22, "Free delivery"),
        Store("Pandora", 0xFFB5566F, "Free delivery"),
        Store("Swarovski", 0xFF1B4C9B, "Free delivery"),
        Store("Mejuri", 0xFF3E4A3F, "Free over €75"),
        Store("Monica Vinader", 0xFF46685A, "Free delivery"),
        Store("Goldsmiths", 0xFF8A6A2F, "Free insured delivery"),
        Store("Beaverbrooks", 0xFF1A3A6B, "Free insured delivery"),
        Store("Ernest Jones", 0xFF7A2233, "Free delivery"),
        Store("Watches of Switzerland", 0xFF0E2A47, "Free insured delivery")
    )

    private val byName = all.associateBy { it.name }

    val count: Int get() = all.size

    operator fun get(name: String): Store =
        byName[name] ?: Store(name, 0xFF5A5E6B, "Standard delivery")

    /** "About You" -> "AY", "Zalando" -> "Z". Used for the round store badge. */
    fun initials(name: String): String {
        val words = name.filter { it.isLetter() || it == ' ' }
            .trim()
            .split(" ")
            .filter { it.length > 2 }
        return if (words.size >= 2) {
            "${words[0].first()}${words[1].first()}".uppercase()
        } else {
            name.first().uppercase()
        }
    }
}
