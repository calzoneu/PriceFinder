package com.pricefinder.app.data

import com.pricefinder.app.model.Store

object Stores {

    private val all = listOf(

        Store("Zalando", 0xFF2E5BE8, "Free delivery"),
        Store("ASOS", 0xFF1D2330, "Free over €35"),
        Store("About You", 0xFF6B4BD6, "Free over €75"),
        Store("Urban Outfitters", 0xFF3D3A36, "Free over €60"),
        Store("Boozt", 0xFF20242B, "Free over €50"),
        Store("Peek & Cloppenburg", 0xFF1C3F74, "Free over €50"),
        Store("Next", 0xFF26282C, "€4.99 delivery"),
        Store("Very", 0xFFC2186B, "€3.99 delivery"),
        Store("Otto", 0xFFB03060, "Free delivery"),
        Store("Revolve", 0xFF1A1A1D, "Free delivery"),
        Store("Shopbop", 0xFF2A2D33, "Free express"),

        Store("Foot Locker", 0xFFC4302B, "€4.95 delivery"),
        Store("JD Sports", 0xFF0E5A44, "€4.95 delivery"),
        Store("Snipes", 0xFFD2231A, "Free over €50"),
        Store("Size?", 0xFF2B2F36, "€4.95 delivery"),
        Store("Courir", 0xFF1F4FA0, "Free over €50"),
        Store("Schuh", 0xFF2A2A2E, "€4 delivery"),
        Store("Office", 0xFF33363C, "Free over €50"),
        Store("Deichmann", 0xFF0B6B4A, "€4.95 delivery"),
        Store("BSTN", 0xFF101215, "€5 delivery"),
        Store("Sneakersnstuff", 0xFF1C1E22, "€7 delivery"),
        Store("Solebox", 0xFF18191C, "€5.95 delivery"),
        Store("Footshop", 0xFFD9412E, "Free over €100"),
        Store("Kickz", 0xFFD9560F, "Free over €50"),
        Store("Overkill", 0xFF242529, "€5.90 delivery"),
        Store("43einhalb", 0xFF2C2E33, "€4.90 delivery"),
        Store("Footpatrol", 0xFF15171A, "€6 delivery"),
        Store("Intersport", 0xFF1947A0, "Free over €50"),
        Store("Sports Direct", 0xFF0A2F8C, "€4.99 delivery"),
        Store("SportScheck", 0xFFD0121B, "Free over €50"),
        Store("Decathlon", 0xFF0077B8, "€3.99 delivery"),
        Store("StockX", 0xFF0A8F54, "Fees at checkout"),
        Store("GOAT", 0xFF16171A, "€15 delivery"),
        Store("Klekt", 0xFF1E1F23, "€12 delivery"),

        Store("Bergfreunde", 0xFF5E8A2A, "Free over €50"),
        Store("Globetrotter", 0xFF2F5E32, "Free over €50"),
        Store("Snow+Rock", 0xFF1D4E89, "€5 delivery"),
        Store("Blue Tomato", 0xFF1A6FB0, "Free over €50"),
        Store("REI", 0xFF3E6B48, "€20 intl. delivery"),
        Store("Backcountry", 0xFF3A4450, "€18 intl. delivery"),

        Store("Selfridges", 0xFFA88400, "Free over €150"),
        Store("John Lewis", 0xFF2F4F3A, "Free over €50"),
        Store("Harrods", 0xFF4B6A36, "€8 delivery"),
        Store("Harvey Nichols", 0xFF1E1E1E, "Free over €100"),
        Store("Breuninger", 0xFF2A2C31, "Free delivery"),
        Store("KaDeWe", 0xFF1A1A1A, "Free over €100"),
        Store("Galeries Lafayette", 0xFF23252A, "Free over €100"),
        Store("El Corte Inglés", 0xFF0E7C3A, "€3.95 delivery"),
        Store("De Bijenkorf", 0xFF191919, "Free over €50"),
        Store("Nordstrom", 0xFF3A3A3A, "Free delivery"),
        Store("Bloomingdale's", 0xFF2A2A2A, "€15 intl. delivery"),
        Store("Saks Fifth Avenue", 0xFF1B1B1B, "€20 intl. delivery"),
        Store("Macy's", 0xFFC8102E, "€15 intl. delivery"),

        Store("END.", 0xFF111318, "€9 express"),
        Store("SSENSE", 0xFF22252C, "Free over €200"),
        Store("Farfetch", 0xFF1B2A5B, "€12 delivery"),
        Store("Mytheresa", 0xFF8C2B36, "Free delivery"),
        Store("Net-a-Porter", 0xFF171717, "Free express"),
        Store("Mr Porter", 0xFF12213A, "Free express"),
        Store("LuisaViaRoma", 0xFF1A1A1A, "Free over €200"),
        Store("24S", 0xFF2B2B2B, "Free delivery"),
        Store("Flannels", 0xFF1D1D1D, "€6 delivery"),

        Store("Amazon", 0xFFD07A1E, "Free delivery"),
        Store("eBay", 0xFF3C8F3C, "€6.90 delivery"),
        Store("Kaufland", 0xFFE10915, "€4.95 delivery"),
        Store("Bol.com", 0xFF0000A4, "Free over €25"),
        Store("Cdiscount", 0xFF203F8E, "€5.99 delivery"),
        Store("Allegro", 0xFFE8561E, "Free with Smart!"),
        Store("MediaMarkt", 0xFFDF0000, "Free delivery"),
        Store("Currys", 0xFF4C12A1, "Free delivery"),
        Store("Best Buy", 0xFF0046BE, "€20 intl. delivery"),

        Store("Goldsmiths", 0xFF8A6A2F, "Free insured delivery"),
        Store("Beaverbrooks", 0xFF1A3A6B, "Free insured delivery"),
        Store("Ernest Jones", 0xFF7A2233, "Free delivery"),
        Store("H.Samuel", 0xFF7A1F2B, "Free over €50"),
        Store("Christ", 0xFF0F3A5F, "Free delivery"),
        Store("Wempe", 0xFF1A2F4F, "Free insured delivery"),
        Store("Bucherer", 0xFF1A1A1A, "Free insured delivery"),
        Store("The Jewel Hut", 0xFF2E2E5A, "Free delivery"),
        Store("Warren James", 0xFF6A1B3F, "€3.99 delivery"),
        Store("Argento", 0xFF2A2A2A, "Free over €30"),
        Store("Watches of Switzerland", 0xFF0E2A47, "Free insured delivery"),
        Store("Watch Shop", 0xFF222F5E, "Free delivery"),
        Store("Tic Watches", 0xFF1B1B1B, "Free delivery"),
        Store("Mayors", 0xFF1C2B4B, "€20 intl. delivery"),
        Store("Jomashop", 0xFF0D3B66, "€18 intl. delivery"),
        Store("Chrono24", 0xFF1F4E79, "Buyer protection incl."),
        Store("Sunglass Hut", 0xFF1A1C22, "Free delivery"),

        Store("Nike", 0xFF22252C, "Free for members"),
        Store("adidas", 0xFF14161A, "Free for members"),
        Store("New Balance", 0xFFCF2A27, "Free over €50"),
        Store("ASICS", 0xFF1B2F7A, "Free delivery"),
        Store("Puma", 0xFF1A1A1A, "Free over €50"),
        Store("Converse", 0xFF1A1A1A, "Free over €60"),
        Store("Vans", 0xFFB3202A, "Free over €50"),
        Store("On", 0xFF1F1F1F, "Free delivery"),
        Store("HOKA", 0xFF1D4F91, "Free delivery"),
        Store("Salomon", 0xFF1A1A1A, "Free delivery"),
        Store("Dr. Martens", 0xFF2B2B2B, "Free over €75"),
        Store("Birkenstock", 0xFF1F3A5F, "Free delivery"),
        Store("Timberland", 0xFF8A5A1F, "Free over €50"),
        Store("UGG", 0xFF2A2A2A, "Free delivery"),

        Store("Carhartt WIP", 0xFF9C6A2F, "Free over €80"),
        Store("The North Face", 0xFFC13B2A, "Free over €50"),
        Store("Arc'teryx", 0xFF1C1C1C, "Free delivery"),
        Store("Patagonia", 0xFF1E2A44, "Free over €75"),
        Store("Canada Goose", 0xFFB5202E, "Free delivery"),
        Store("Moncler", 0xFF1B2B4F, "Free delivery"),
        Store("Stone Island", 0xFF1A1A1A, "Free delivery"),
        Store("Barbour", 0xFF3B4A32, "Free over €75"),
        Store("Alpha Industries", 0xFF4A5230, "Free over €60"),
        Store("Stüssy", 0xFF1A1A1A, "€8 delivery"),
        Store("Champion", 0xFF1B3A7A, "Free over €50"),
        Store("Tommy Hilfiger", 0xFF1D2F5E, "Free over €60"),
        Store("Ralph Lauren", 0xFF1C2B4A, "Free delivery"),
        Store("Lacoste", 0xFF1F5F3A, "Free over €60"),
        Store("Calvin Klein", 0xFF1A1A1A, "Free over €50"),
        Store("BOSS", 0xFF1A1A1A, "Free delivery"),
        Store("Levi's", 0xFFC41230, "Free over €60"),
        Store("Dickies", 0xFF2A2F3A, "Free over €50"),
        Store("Diesel", 0xFFB5121B, "Free delivery"),
        Store("Acne Studios", 0xFF2A2A2A, "Free delivery"),
        Store("Under Armour", 0xFF1A1A1A, "Free over €50"),
        Store("Trapstar", 0xFF1A1A1A, "€7 delivery"),
        Store("Ganni", 0xFF2A2A2A, "Free over €100"),
        Store("Self-Portrait", 0xFF2A2A2A, "Free delivery"),
        Store("ROTATE", 0xFF1A1A1A, "Free delivery"),
        Store("Free People", 0xFF3A3A3A, "Free over €100"),

        Store("Longchamp", 0xFF3A2A1F, "Free delivery"),
        Store("Coach", 0xFF3A2E24, "Free delivery"),
        Store("Michael Kors", 0xFF1A1A1A, "Free delivery"),
        Store("Fjällräven", 0xFF1F4F3A, "Free over €75"),
        Store("Herschel", 0xFF2A2A2A, "Free over €60"),
        Store("New Era", 0xFF1A1A1A, "Free over €50"),
        Store("Ray-Ban", 0xFFC8102E, "Free delivery"),
        Store("Oakley", 0xFF1A1A1A, "Free delivery"),
        Store("Gucci", 0xFF1A1A1A, "Free express"),

        Store("Pandora", 0xFFB5566F, "Free delivery"),
        Store("Swarovski", 0xFF1B4C9B, "Free delivery"),
        Store("Mejuri", 0xFF3E4A3F, "Free over €75"),
        Store("Monica Vinader", 0xFF46685A, "Free delivery"),
        Store("Thomas Sabo", 0xFF1A1A1A, "Free delivery"),
        Store("Missoma", 0xFF8A6F3E, "Free over €150"),
        Store("Ana Luisa", 0xFF6E5A3F, "Free delivery"),
        Store("Vivienne Westwood", 0xFF5C2E6E, "Free over €100"),
        Store("Cernucci", 0xFF1A1A1A, "Free delivery"),
        Store("The GLD Shop", 0xFFA07F2E, "Free delivery"),
        Store("Jaxxon", 0xFF1E1E1E, "Free delivery"),
        Store("King Ice", 0xFF9A7418, "Free over €50"),
        Store("Craftd", 0xFF1A1A1A, "Free delivery"),
        Store("Vitaly", 0xFF2B2B2B, "Free over €100"),
        Store("Hatton Labs", 0xFF1A1A1A, "€10 delivery"),
        Store("Tom Wood", 0xFF2A2A2A, "Free delivery"),
        Store("Serge DeNimes", 0xFF1A1A1A, "Free over €50"),

        Store("Daniel Wellington", 0xFF1A1A1A, "Free delivery"),
        Store("Seiko Boutique", 0xFF1A1A1A, "Free delivery"),
        Store("Casio", 0xFF1D3F95, "Free over €50"),
        Store("Tissot", 0xFFB5202A, "Free delivery"),
        Store("Hamilton", 0xFF1A1A1A, "Free delivery"),
        Store("Citizen", 0xFF1E3D6B, "Free delivery"),
        Store("Timex", 0xFF1A2B4A, "Free over €50"),
        Store("Fossil", 0xFF4A3B2F, "Free over €50"),
        Store("TAG Heuer", 0xFF0F3A2A, "Free insured delivery"),
        Store("Apple", 0xFF1D1D1F, "Free delivery"),
        Store("Garmin", 0xFF111111, "Free delivery")
    )

    private val byName = all.associateBy { it.name }

    val count: Int get() = all.size

    operator fun get(name: String): Store =
        byName[name] ?: Store(name, 0xFF5A5E6B, "Standard delivery")

    operator fun contains(name: String): Boolean = name in byName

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
