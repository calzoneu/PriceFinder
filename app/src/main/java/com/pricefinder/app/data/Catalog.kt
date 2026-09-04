package com.pricefinder.app.data

import com.pricefinder.app.model.Category
import com.pricefinder.app.model.Filters
import com.pricefinder.app.model.Product

/**
 * The sample catalogue.
 *
 * Prices here are illustrative, not live retail prices. Offers are generated
 * deterministically from each product's id by [OfferGenerator], so the app shows
 * the same numbers on every launch and on every device.
 */
object Catalog {

    private val SNEAKER_SIZES = listOf("40", "41", "42", "43", "44", "45")
    private val BOOT_SIZES = listOf("39", "40", "41", "42", "43", "44")
    private val CLOTHING_SIZES = listOf("XS", "S", "M", "L", "XL", "XXL")
    private val JEANS_SIZES = listOf("W30 L32", "W32 L32", "W34 L32", "W36 L32")
    private val RING_SIZES = listOf("50", "52", "54", "56", "58")
    private val CHAIN_LENGTHS = listOf("40 cm", "45 cm", "50 cm")
    private val BRACELET_LENGTHS = listOf("16 cm", "18 cm", "20 cm")
    private val ONE_SIZE = listOf("One size")

    val products: List<Product> = buildList {
        // ---- sneakers ----
        add(
            Product(
                "am90", "Nike Air Max 90", "Nike", Category.SNEAKERS, "👟", 0xFFEFF3F8, 159.99,
                listOf("Air Max 90", "Air Max 90 SE"),
                listOf("Black", "White", "Volt"),
                SNEAKER_SIZES,
                listOf("Foot Locker", "Zalando", "Amazon", "JD Sports", "About You", "Nike", "eBay", "Snipes")
            )
        )
        add(
            Product(
                "samba", "adidas Samba OG", "adidas", Category.SNEAKERS, "👟", 0xFFF1EFEA, 120.0,
                listOf("Samba OG", "Samba OG W"),
                listOf("Black", "White", "Cream"),
                SNEAKER_SIZES,
                listOf("JD Sports", "Zalando", "Foot Locker", "About You", "Amazon", "adidas", "Snipes")
            )
        )
        add(
            Product(
                "nb550", "New Balance 550", "New Balance", Category.SNEAKERS, "👟", 0xFFEEF1F5, 130.0,
                listOf("550", "550 Suede"),
                listOf("White/Green", "White/Grey", "Black"),
                SNEAKER_SIZES,
                listOf("END.", "Zalando", "Foot Locker", "Amazon", "About You", "Size?")
            )
        )
        add(
            Product(
                "dunk", "Nike Dunk Low Retro", "Nike", Category.SNEAKERS, "👟", 0xFFF2EFF1, 119.99,
                listOf("Dunk Low Retro", "Dunk Low SE"),
                listOf("Panda", "University Red", "Kentucky"),
                SNEAKER_SIZES,
                listOf("Nike", "Foot Locker", "Snipes", "Zalando", "eBay", "BSTN")
            )
        )
        add(
            Product(
                "kayano", "ASICS Gel-Kayano 14", "ASICS", Category.SNEAKERS, "👟", 0xFFEEF0F6, 160.0,
                listOf("Gel-Kayano 14", "Gel-Kayano 14 W"),
                listOf("Cream/Black", "Silver/Blue", "Black"),
                SNEAKER_SIZES,
                listOf("END.", "Zalando", "Amazon", "About You", "Size?", "BSTN")
            )
        )
        add(
            Product(
                "xt6", "Salomon XT-6", "Salomon", Category.SNEAKERS, "👟", 0xFFECEFF2, 200.0,
                listOf("XT-6", "XT-6 Gore-Tex"),
                listOf("Black", "Silver", "Vanilla"),
                SNEAKER_SIZES,
                listOf("END.", "SSENSE", "Zalando", "Farfetch", "BSTN", "Amazon")
            )
        )
        add(
            Product(
                "veja", "Veja V-10", "Veja", Category.SNEAKERS, "👟", 0xFFEFF2EE, 150.0,
                listOf("V-10", "V-10 Leather"),
                listOf("White/Nautico", "All Black", "White/Rose"),
                SNEAKER_SIZES,
                listOf("Zalando", "About You", "Net-a-Porter", "Amazon", "Otto")
            )
        )
        add(
            Product(
                "chuck70", "Converse Chuck 70 High", "Converse", Category.SNEAKERS, "👟", 0xFFF1EEEB, 110.0,
                listOf("Chuck 70 Hi", "Chuck 70 Ox"),
                listOf("Black", "Parchment", "Egret"),
                SNEAKER_SIZES,
                listOf("Zalando", "Foot Locker", "About You", "Amazon", "Snipes", "eBay")
            )
        )
        add(
            Product(
                "cloudm", "On Cloudmonster", "On", Category.SNEAKERS, "👟", 0xFFEDF1F3, 179.95,
                listOf("Cloudmonster", "Cloudmonster 2"),
                listOf("Black/Frost", "White/Cyan", "Eclipse"),
                SNEAKER_SIZES,
                listOf("Zalando", "Amazon", "About You", "END.", "Otto")
            )
        )
        add(
            Product(
                "speedcat", "Puma Speedcat OG", "Puma", Category.SNEAKERS, "👟", 0xFFF2EEEE, 110.0,
                listOf("Speedcat OG", "Speedcat Ballet"),
                listOf("Black", "Red", "White"),
                SNEAKER_SIZES,
                listOf("Zalando", "Snipes", "About You", "Amazon", "JD Sports")
            )
        )

        // ---- boots & sandals ----
        add(
            Product(
                "dm1460", "Dr. Martens 1460 Boot", "Dr. Martens", Category.BOOTS, "🥾", 0xFFF0ECEA, 199.0,
                listOf("1460 Smooth", "1460 Pascal"),
                listOf("Black", "Cherry Red", "White"),
                BOOT_SIZES,
                listOf("Zalando", "About You", "Amazon", "Otto", "Nordstrom", "eBay")
            )
        )
        add(
            Product(
                "boston", "Birkenstock Boston Clog", "Birkenstock", Category.BOOTS, "🥾", 0xFFF1EEE8, 160.0,
                listOf("Boston Suede", "Boston Oiled Leather"),
                listOf("Taupe", "Mocha", "Black"),
                BOOT_SIZES,
                listOf("Zalando", "About You", "Amazon", "Otto", "Nordstrom")
            )
        )

        // ---- outerwear ----
        add(
            Product(
                "detroit", "Carhartt WIP Detroit Jacket", "Carhartt WIP", Category.OUTERWEAR, "🧥", 0xFFF1EEE6, 240.0,
                listOf("Detroit Jacket", "Detroit Jacket Rinsed"),
                listOf("Hamilton Brown", "Black", "Blue"),
                CLOTHING_SIZES,
                listOf("END.", "Zalando", "ASOS", "About You", "BSTN", "Farfetch")
            )
        )
        add(
            Product(
                "nuptse", "The North Face 1996 Nuptse", "The North Face", Category.OUTERWEAR, "🧥", 0xFFECEFF4, 350.0,
                listOf("Nuptse 1996", "Nuptse 1996 W"),
                listOf("TNF Black", "Summit Navy", "Gardenia White"),
                CLOTHING_SIZES,
                listOf("Zalando", "ASOS", "About You", "END.", "Amazon", "Otto")
            )
        )
        add(
            Product(
                "betalt", "Arc'teryx Beta LT Jacket", "Arc'teryx", Category.OUTERWEAR, "🧥", 0xFFEBF0F1, 450.0,
                listOf("Beta LT", "Beta LT W"),
                listOf("Black", "Solitude", "Forage"),
                CLOTHING_SIZES,
                listOf("END.", "Zalando", "Amazon", "Farfetch", "BSTN")
            )
        )

        // ---- knitwear & hoodies ----
        add(
            Product(
                "bettersweater", "Patagonia Better Sweater Fleece", "Patagonia", Category.KNITWEAR, "🧶", 0xFFEFF1EC, 140.0,
                listOf("Better Sweater 1/4 Zip", "Better Sweater Full Zip"),
                listOf("Stonewash", "Black", "Oatmeal"),
                CLOTHING_SIZES,
                listOf("Zalando", "Amazon", "About You", "END.", "Otto")
            )
        )
        add(
            Product(
                "techfleece", "Nike Tech Fleece Hoodie", "Nike", Category.KNITWEAR, "🧶", 0xFFEFF1F4, 129.99,
                listOf("Tech Fleece Hoodie", "Tech Fleece Windrunner"),
                listOf("Black", "Dark Grey Heather", "Olive"),
                CLOTHING_SIZES,
                listOf("Nike", "Zalando", "Foot Locker", "About You", "Amazon", "JD Sports")
            )
        )
        add(
            Product(
                "thflag", "Tommy Hilfiger Flag Logo Hoodie", "Tommy Hilfiger", Category.KNITWEAR, "🧶", 0xFFEDF0F5, 129.90,
                listOf("Flag Logo Hoodie", "Flag Logo Crew"),
                listOf("Navy", "Grey Heather", "White"),
                CLOTHING_SIZES,
                listOf("Zalando", "About You", "Amazon", "ASOS", "Otto")
            )
        )

        // ---- jeans & tops ----
        add(
            Product(
                "lv501", "Levi's 501 Original", "Levi's", Category.JEANS_TOPS, "👖", 0xFFEDF0F6, 109.90,
                listOf("501 Original", "501 '93"),
                listOf("Indigo", "Black", "Stonewash"),
                JEANS_SIZES,
                listOf("Zalando", "Amazon", "About You", "Otto", "eBay", "ASOS")
            )
        )
        add(
            Product(
                "rlpolo", "Ralph Lauren Custom Slim Polo", "Ralph Lauren", Category.JEANS_TOPS, "👕", 0xFFEFF1F5, 129.0,
                listOf("Custom Slim Fit", "Classic Fit"),
                listOf("Navy", "White", "Red"),
                CLOTHING_SIZES,
                listOf("Zalando", "About You", "Nordstrom", "Amazon", "ASOS", "Otto")
            )
        )

        // ---- dresses ----
        add(
            Product(
                "ganni", "Ganni Printed Mesh Midi Dress", "Ganni", Category.DRESSES, "👗", 0xFFF2EDF0, 265.0,
                listOf("Mesh Midi", "Mesh Maxi"),
                listOf("Black", "Flower Print", "Egret"),
                CLOTHING_SIZES,
                listOf("Net-a-Porter", "Farfetch", "Zalando", "Mytheresa", "About You")
            )
        )

        // ---- bags ----
        add(
            Product(
                "lepliage", "Longchamp Le Pliage Tote", "Longchamp", Category.BAGS, "👜", 0xFFF0EDEA, 130.0,
                listOf("Le Pliage M", "Le Pliage L"),
                listOf("Black", "Navy", "Bilberry"),
                ONE_SIZE,
                listOf("Zalando", "Nordstrom", "Amazon", "Farfetch", "About You", "Otto")
            )
        )
        add(
            Product(
                "tabby", "Coach Tabby Shoulder Bag 26", "Coach", Category.BAGS, "👜", 0xFFF1EEE9, 450.0,
                listOf("Tabby 26", "Tabby 20"),
                listOf("Brass/Black", "Silver/Chalk", "Brass/Wine"),
                ONE_SIZE,
                listOf("Nordstrom", "Farfetch", "Zalando", "Amazon", "Flannels")
            )
        )

        // ---- accessories ----
        add(
            Product(
                "acnescarf", "Acne Studios Face Logo Scarf", "Acne Studios", Category.ACCESSORIES, "🧣", 0xFFF2EFEF, 220.0,
                listOf("Face Wool Scarf", "Face Mohair Scarf"),
                listOf("Grey Melange", "Black", "Pink"),
                ONE_SIZE,
                listOf("SSENSE", "Farfetch", "Mytheresa", "END.", "Net-a-Porter", "Flannels")
            )
        )
        add(
            Product(
                "wayfarer", "Ray-Ban Wayfarer Classic", "Ray-Ban", Category.ACCESSORIES, "🕶️", 0xFFEFEFF2, 165.0,
                listOf("RB2140 50 mm", "RB2140 54 mm"),
                listOf("Black/G-15", "Tortoise/Green", "Blue/Grey"),
                ONE_SIZE,
                listOf("Sunglass Hut", "Amazon", "Zalando", "Otto", "eBay", "Nordstrom")
            )
        )

        // ---- jewellery ----
        add(
            Product(
                "pandorabr", "Pandora Moments Snake Chain Bracelet", "Pandora", Category.JEWELLERY, "💍", 0xFFF4EEF0, 79.0,
                listOf("Sterling Silver", "14k Rose Gold-plated"),
                listOf("Silver", "Rose Gold", "Gold"),
                BRACELET_LENGTHS,
                listOf("Pandora", "Amazon", "Otto", "Zalando", "eBay", "Nordstrom")
            )
        )
        add(
            Product(
                "swarnecklace", "Swarovski Millenia Necklace", "Swarovski", Category.JEWELLERY, "💎", 0xFFEDF0F7, 145.0,
                listOf("Millenia Pendant", "Millenia Collar"),
                listOf("Rhodium", "Rose Gold", "Gold"),
                CHAIN_LENGTHS,
                listOf("Swarovski", "Zalando", "Amazon", "Otto", "Nordstrom", "About You")
            )
        )
        add(
            Product(
                "mejurihoops", "Mejuri Bold Hoops", "Mejuri", Category.JEWELLERY, "💫", 0xFFF3F0E9, 128.0,
                listOf("14k Gold Vermeil", "Sterling Silver"),
                listOf("Gold", "Silver"),
                ONE_SIZE,
                listOf("Mejuri", "Net-a-Porter", "Nordstrom", "Farfetch")
            )
        )
        add(
            Product(
                "mvsiren", "Monica Vinader Siren Muse Ring", "Monica Vinader", Category.JEWELLERY, "💍", 0xFFF1F2ED, 195.0,
                listOf("Sterling Silver", "18k Gold Vermeil"),
                listOf("Silver", "Gold"),
                RING_SIZES,
                listOf("Monica Vinader", "Net-a-Porter", "Selfridges", "Nordstrom", "Farfetch")
            )
        )
        add(
            Product(
                "tsring", "Thomas Sabo Charm Club Ring", "Thomas Sabo", Category.JEWELLERY, "💍", 0xFFF2F0F3, 98.0,
                listOf("Charm Club", "Charming"),
                listOf("Silver", "Gold", "Rose Gold"),
                RING_SIZES,
                listOf("Zalando", "Amazon", "Otto", "About You", "Ernest Jones")
            )
        )

        // ---- watches ----
        add(
            Product(
                "dwatch", "Daniel Wellington Petite Melrose", "Daniel Wellington", Category.WATCHES, "⌚", 0xFFF3F0EB, 179.0,
                listOf("28 mm", "32 mm"),
                listOf("Rose Gold", "Gold", "Silver"),
                ONE_SIZE,
                listOf("Amazon", "Zalando", "Otto", "About You", "Goldsmiths", "eBay")
            )
        )
        add(
            Product(
                "seiko5", "Seiko 5 Sports SRPD", "Seiko", Category.WATCHES, "⌚", 0xFFECEFF3, 320.0,
                listOf("SRPD55 Black", "SRPD51 Blue"),
                listOf("Black", "Blue", "Green"),
                ONE_SIZE,
                listOf("Amazon", "Goldsmiths", "Beaverbrooks", "Watches of Switzerland", "eBay")
            )
        )
        add(
            Product(
                "casio", "Casio Vintage A168", "Casio", Category.WATCHES, "⌚", 0xFFEFF1F1, 69.90,
                listOf("A168WA Steel", "A168WEGB Gold"),
                listOf("Silver", "Gold", "Black"),
                ONE_SIZE,
                listOf("Amazon", "Zalando", "Otto", "About You", "eBay", "ASOS")
            )
        )
    }.map { it.copy(offers = OfferGenerator.offersFor(it)) }

    val brands: List<String> = products.map { it.brand }.distinct().sorted()

    fun countIn(category: Category): Int = products.count { it.category == category }

    /** @see OfferGenerator.heroFor */
    fun heroFilters(product: Product): Filters = OfferGenerator.heroFor(product)
}
