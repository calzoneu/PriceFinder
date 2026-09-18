package com.pricefinder.app.data

import com.pricefinder.app.model.Category
import com.pricefinder.app.model.Filters
import com.pricefinder.app.model.Product

object Catalog {

    private val SNEAKER_SIZES = listOf("40", "41", "42", "43", "44", "45")
    private val BOOT_SIZES = listOf("39", "40", "41", "42", "43", "44")
    private val CLOTHING_SIZES = listOf("XS", "S", "M", "L", "XL", "XXL")
    private val JEANS_SIZES = listOf("W30 L32", "W32 L32", "W34 L32", "W36 L32")
    private val CAP_SIZES = listOf("7", "7 1/8", "7 1/4", "7 3/8", "7 1/2", "7 5/8")
    private val BELT_SIZES = listOf("80 cm", "85 cm", "90 cm", "95 cm", "100 cm")
    private val RING_SIZES = listOf("50", "52", "54", "56", "58")
    private val CHAIN_LENGTHS = listOf("40 cm", "45 cm", "50 cm")
    private val MENS_CHAIN_LENGTHS = listOf("45 cm", "50 cm", "55 cm", "60 cm")
    private val BRACELET_LENGTHS = listOf("16 cm", "18 cm", "20 cm")
    private val MENS_BRACELET_LENGTHS = listOf("19 cm", "21 cm", "23 cm")
    private val WATCH_BANDS = listOf("S/M", "M/L")
    private val ONE_SIZE = listOf("One size")

    private val SNEAKER_CHAINS = listOf("Foot Locker", "JD Sports", "Snipes", "Size?", "Courir", "Schuh", "Office")
    private val SNEAKER_BOUTIQUES = listOf("BSTN", "END.", "Sneakersnstuff", "Solebox", "Footshop", "Kickz", "Overkill", "43einhalb", "Footpatrol")
    private val RESALE = listOf("StockX", "GOAT", "Klekt")
    private val FASHION = listOf("Zalando", "ASOS", "About You", "Urban Outfitters", "Boozt", "Peek & Cloppenburg")
    private val HIGH_STREET = listOf("Next", "Very", "Otto")
    private val MARKETPLACES = listOf("Amazon", "eBay", "Kaufland", "Bol.com", "Cdiscount", "Allegro")
    private val SPORTS = listOf("Intersport", "Sports Direct", "SportScheck", "Decathlon")
    private val OUTDOOR = listOf("Bergfreunde", "Globetrotter", "Snow+Rock", "Blue Tomato", "REI", "Backcountry")
    private val DEPARTMENT = listOf("Selfridges", "John Lewis", "Breuninger", "Galeries Lafayette", "El Corte Inglés", "De Bijenkorf", "Nordstrom", "Macy's")
    private val LUXURY = listOf("SSENSE", "Farfetch", "Mytheresa", "Mr Porter", "LuisaViaRoma", "24S", "Flannels")
    private val LUXURY_DEPARTMENT = listOf("Harrods", "Harvey Nichols", "KaDeWe", "Bloomingdale's", "Saks Fifth Avenue")
    private val WOMENSWEAR = listOf("Net-a-Porter", "Revolve", "Shopbop")
    private val JEWELLERS = listOf("Goldsmiths", "Beaverbrooks", "Ernest Jones", "H.Samuel", "Christ", "The Jewel Hut", "Warren James", "Argento")
    private val WATCH_DEALERS = listOf("Watches of Switzerland", "Watch Shop", "Tic Watches", "Wempe", "Bucherer", "Mayors")
    private val WATCH_DISCOUNTERS = listOf("Jomashop", "Chrono24")
    private val ELECTRONICS = listOf("MediaMarkt", "Currys", "Best Buy")

    val products: List<Product> = buildList {

        add(
            Product(
                "am90", "Nike Air Max 90", "Nike", Category.SNEAKERS, "👟", 159.99,
                listOf("Air Max 90", "Air Max 90 SE"),
                listOf("Black", "White", "Volt"),
                SNEAKER_SIZES,
                listOf("Nike", "Deichmann") + SNEAKER_CHAINS + FASHION + MARKETPLACES + SPORTS
            )
        )
        add(
            Product(
                "samba", "adidas Samba OG", "adidas", Category.SNEAKERS, "👟", 120.0,
                listOf("Samba OG", "Samba OG W"),
                listOf("Black", "White", "Cream"),
                SNEAKER_SIZES,
                listOf("adidas", "END.", "BSTN", "Footshop") + SNEAKER_CHAINS + FASHION + MARKETPLACES + RESALE
            )
        )
        add(
            Product(
                "nb550", "New Balance 550", "New Balance", Category.SNEAKERS, "👟", 130.0,
                listOf("550", "550 Suede"),
                listOf("White/Green", "White/Grey", "Black"),
                SNEAKER_SIZES,
                listOf("New Balance", "END.", "Sneakersnstuff", "Footpatrol") + SNEAKER_CHAINS + FASHION + MARKETPLACES + RESALE
            )
        )
        add(
            Product(
                "dunk", "Nike Dunk Low Retro", "Nike", Category.SNEAKERS, "👟", 119.99,
                listOf("Dunk Low Retro", "Dunk Low SE"),
                listOf("Panda", "University Red", "Kentucky"),
                SNEAKER_SIZES,
                listOf("Nike", "Foot Locker", "Snipes", "JD Sports") + SNEAKER_BOUTIQUES + listOf("Zalando", "Amazon", "eBay") + RESALE
            )
        )
        add(
            Product(
                "kayano", "ASICS Gel-Kayano 14", "ASICS", Category.SNEAKERS, "👟", 160.0,
                listOf("Gel-Kayano 14", "Gel-Kayano 14 W"),
                listOf("Cream/Black", "Silver/Blue", "Black"),
                SNEAKER_SIZES,
                listOf("ASICS", "Size?", "Foot Locker") + SNEAKER_BOUTIQUES + FASHION + listOf("Amazon", "eBay") + RESALE
            )
        )
        add(
            Product(
                "xt6", "Salomon XT-6", "Salomon", Category.SNEAKERS, "👟", 200.0,
                listOf("XT-6", "XT-6 Gore-Tex"),
                listOf("Black", "Silver", "Vanilla"),
                SNEAKER_SIZES,
                listOf("Salomon", "END.", "BSTN", "Sneakersnstuff", "Footshop") + LUXURY + OUTDOOR + listOf("Zalando", "Amazon")
            )
        )
        add(
            Product(
                "veja", "Veja V-10", "Veja", Category.SNEAKERS, "👟", 150.0,
                listOf("V-10", "V-10 Leather"),
                listOf("White/Nautico", "All Black", "White/Rose"),
                SNEAKER_SIZES,
                FASHION + DEPARTMENT + WOMENSWEAR + listOf("Mr Porter", "Amazon", "Otto")
            )
        )
        add(
            Product(
                "chuck70", "Converse Chuck 70 High", "Converse", Category.SNEAKERS, "👟", 110.0,
                listOf("Chuck 70 Hi", "Chuck 70 Ox"),
                listOf("Black", "Parchment", "Egret"),
                SNEAKER_SIZES,
                listOf("Converse", "Deichmann") + SNEAKER_CHAINS + FASHION + HIGH_STREET + MARKETPLACES
            )
        )
        add(
            Product(
                "cloudm", "On Cloudmonster", "On", Category.SNEAKERS, "👟", 179.95,
                listOf("Cloudmonster", "Cloudmonster 2"),
                listOf("Black/Frost", "White/Cyan", "Eclipse"),
                SNEAKER_SIZES,
                listOf("On", "END.", "John Lewis") + SPORTS + FASHION + OUTDOOR + listOf("Amazon")
            )
        )
        add(
            Product(
                "speedcat", "Puma Speedcat OG", "Puma", Category.SNEAKERS, "👟", 110.0,
                listOf("Speedcat OG", "Speedcat Ballet"),
                listOf("Black", "Red", "White"),
                SNEAKER_SIZES,
                listOf("Puma", "Footshop", "END.") + SNEAKER_CHAINS + FASHION + listOf("Amazon", "eBay", "Otto")
            )
        )
        add(
            Product(
                "af1", "Nike Air Force 1 '07", "Nike", Category.SNEAKERS, "👟", 119.99,
                listOf("Air Force 1 '07", "Air Force 1 '07 LV8"),
                listOf("White", "Black", "White/Sail"),
                SNEAKER_SIZES,
                listOf("Nike", "Deichmann") + SNEAKER_CHAINS + FASHION + HIGH_STREET + MARKETPLACES + SPORTS
            )
        )
        add(
            Product(
                "aj1mid", "Air Jordan 1 Mid", "Jordan", Category.SNEAKERS, "👟", 134.99,
                listOf("Air Jordan 1 Mid", "Air Jordan 1 Mid SE"),
                listOf("Black/White", "Gym Red", "Light Smoke Grey"),
                SNEAKER_SIZES,
                listOf("Nike", "Kickz", "Footshop", "Solebox", "BSTN") + SNEAKER_CHAINS + MARKETPLACES + RESALE
            )
        )
        add(
            Product(
                "gazelle", "adidas Gazelle Indoor", "adidas", Category.SNEAKERS, "👟", 120.0,
                listOf("Gazelle Indoor", "Gazelle 85"),
                listOf("Blue/Gum", "Black/Gum", "Scarlet"),
                SNEAKER_SIZES,
                listOf("adidas", "END.", "Sneakersnstuff", "Overkill") + SNEAKER_CHAINS + FASHION + MARKETPLACES
            )
        )
        add(
            Product(
                "campus", "adidas Campus 00s", "adidas", Category.SNEAKERS, "👟", 110.0,
                listOf("Campus 00s", "Campus 00s W"),
                listOf("Core Black", "Grey", "Dark Green"),
                SNEAKER_SIZES,
                listOf("adidas", "Deichmann") + SNEAKER_CHAINS + FASHION + HIGH_STREET + listOf("Amazon", "eBay")
            )
        )
        add(
            Product(
                "nb9060", "New Balance 9060", "New Balance", Category.SNEAKERS, "👟", 160.0,
                listOf("9060", "9060 Suede"),
                listOf("Rain Cloud", "Black Castlerock", "Sea Salt"),
                SNEAKER_SIZES,
                listOf("New Balance") + SNEAKER_CHAINS + SNEAKER_BOUTIQUES + listOf("Zalando", "About You", "Amazon") + RESALE
            )
        )
        add(
            Product(
                "oldskool", "Vans Old Skool", "Vans", Category.SNEAKERS, "👟", 80.0,
                listOf("Old Skool", "Old Skool Platform"),
                listOf("Black/White", "True White", "Navy"),
                SNEAKER_SIZES,
                listOf("Vans", "Deichmann", "Blue Tomato") + SNEAKER_CHAINS + FASHION + HIGH_STREET + MARKETPLACES
            )
        )
        add(
            Product(
                "gt2160", "ASICS GT-2160", "ASICS", Category.SNEAKERS, "👟", 140.0,
                listOf("GT-2160", "GT-2160 W"),
                listOf("White/Pure Silver", "Black/Pure Silver", "Cream/Oyster"),
                SNEAKER_SIZES,
                listOf("ASICS", "Size?", "Foot Locker") + SNEAKER_BOUTIQUES + listOf("Zalando", "About You", "ASOS", "Amazon") + RESALE
            )
        )
        add(
            Product(
                "suede", "Puma Suede Classic", "Puma", Category.SNEAKERS, "👟", 85.0,
                listOf("Suede Classic XXI", "Suede XL"),
                listOf("Black/White", "Peacoat", "Red"),
                SNEAKER_SIZES,
                listOf("Puma", "Deichmann") + SNEAKER_CHAINS + FASHION + HIGH_STREET + MARKETPLACES
            )
        )
        add(
            Product(
                "clifton", "HOKA Clifton 9", "HOKA", Category.SNEAKERS, "👟", 150.0,
                listOf("Clifton 9", "Clifton 9 Wide"),
                listOf("Black/White", "Cerise", "Blue"),
                SNEAKER_SIZES,
                listOf("HOKA", "END.", "John Lewis", "Nordstrom") + SPORTS + OUTDOOR + listOf("Zalando", "About You", "Amazon")
            )
        )
        add(
            Product(
                "vomero5", "Nike Zoom Vomero 5", "Nike", Category.SNEAKERS, "👟", 169.99,
                listOf("Zoom Vomero 5", "Zoom Vomero 5 W"),
                listOf("Photon Dust", "Black/Anthracite", "Pink Foam"),
                SNEAKER_SIZES,
                listOf("Nike") + SNEAKER_CHAINS + SNEAKER_BOUTIQUES + listOf("Zalando", "Amazon") + RESALE
            )
        )
        add(
            Product(
                "tn", "Nike Air Max Plus TN", "Nike", Category.SNEAKERS, "👟", 189.99,
                listOf("Air Max Plus", "Air Max Plus OG"),
                listOf("Black", "Triple White", "Hyper Blue"),
                SNEAKER_SIZES,
                listOf("Nike") + SNEAKER_CHAINS + SPORTS + FASHION + listOf("Amazon", "eBay") + RESALE
            )
        )

        add(
            Product(
                "dm1460", "Dr. Martens 1460 Boot", "Dr. Martens", Category.BOOTS, "🥾", 199.0,
                listOf("1460 Smooth", "1460 Pascal"),
                listOf("Black", "Cherry Red", "White"),
                BOOT_SIZES,
                listOf("Dr. Martens", "Schuh", "Office", "Deichmann") + FASHION + HIGH_STREET + listOf("Nordstrom", "John Lewis") + MARKETPLACES
            )
        )
        add(
            Product(
                "boston", "Birkenstock Boston Clog", "Birkenstock", Category.BOOTS, "🥾", 160.0,
                listOf("Boston Suede", "Boston Oiled Leather"),
                listOf("Taupe", "Mocha", "Black"),
                BOOT_SIZES,
                listOf("Birkenstock", "END.", "Mr Porter") + FASHION + DEPARTMENT + listOf("Amazon", "Otto")
            )
        )
        add(
            Product(
                "timbs", "Timberland 6-Inch Premium Boot", "Timberland", Category.BOOTS, "🥾", 219.0,
                listOf("6-Inch Premium", "6-Inch Premium WP"),
                listOf("Wheat Nubuck", "Black Nubuck", "Dark Brown"),
                BOOT_SIZES,
                listOf("Timberland", "Deichmann") + SNEAKER_CHAINS + FASHION + HIGH_STREET + MARKETPLACES
            )
        )
        add(
            Product(
                "uggmini", "UGG Classic Mini II Boot", "UGG", Category.BOOTS, "🥾", 179.0,
                listOf("Classic Mini II", "Classic Ultra Mini"),
                listOf("Chestnut", "Black", "Sand"),
                BOOT_SIZES,
                listOf("UGG", "Schuh", "Office") + FASHION + DEPARTMENT + WOMENSWEAR + listOf("Amazon")
            )
        )
        add(
            Product(
                "arizona", "Birkenstock Arizona Sandal", "Birkenstock", Category.BOOTS, "👡", 110.0,
                listOf("Arizona Birko-Flor", "Arizona Soft Footbed"),
                listOf("Mocha", "Black", "Taupe"),
                BOOT_SIZES,
                listOf("Birkenstock", "Deichmann", "Nordstrom", "John Lewis") + FASHION + HIGH_STREET + MARKETPLACES
            )
        )
        add(
            Product(
                "blundstone", "Blundstone 550 Chelsea Boot", "Blundstone", Category.BOOTS, "🥾", 209.0,
                listOf("550 Original", "585 Classic"),
                listOf("Rustic Brown", "Black", "Stout Brown"),
                BOOT_SIZES,
                listOf("Schuh", "Office", "END.", "Mr Porter", "John Lewis", "Nordstrom") + FASHION + OUTDOOR + listOf("Amazon")
            )
        )
        add(
            Product(
                "jadon", "Dr. Martens Jadon Platform Boot", "Dr. Martens", Category.BOOTS, "🥾", 229.0,
                listOf("Jadon Smooth", "Jadon Max"),
                listOf("Black", "Cherry Red", "White"),
                BOOT_SIZES,
                listOf("Dr. Martens", "Schuh", "Office", "Selfridges", "Nordstrom") + FASHION + HIGH_STREET + listOf("Amazon", "eBay")
            )
        )

        add(
            Product(
                "detroit", "Carhartt WIP Detroit Jacket", "Carhartt WIP", Category.OUTERWEAR, "🧥", 240.0,
                listOf("Detroit Jacket", "Detroit Jacket Rinsed"),
                listOf("Hamilton Brown", "Black", "Blue"),
                CLOTHING_SIZES,
                listOf("Carhartt WIP", "Farfetch", "Mr Porter", "Selfridges") + SNEAKER_BOUTIQUES + FASHION
            )
        )
        add(
            Product(
                "nuptse", "The North Face 1996 Nuptse", "The North Face", Category.OUTERWEAR, "🧥", 350.0,
                listOf("Nuptse 1996", "Nuptse 1996 W"),
                listOf("TNF Black", "Summit Navy", "Gardenia White"),
                CLOTHING_SIZES,
                listOf("The North Face", "JD Sports", "END.", "Selfridges") + FASHION + OUTDOOR + SPORTS + listOf("Amazon")
            )
        )
        add(
            Product(
                "betalt", "Arc'teryx Beta LT Jacket", "Arc'teryx", Category.OUTERWEAR, "🧥", 450.0,
                listOf("Beta LT", "Beta LT W"),
                listOf("Black", "Solitude", "Forage"),
                CLOTHING_SIZES,
                listOf("Arc'teryx", "END.", "BSTN", "Selfridges") + OUTDOOR + LUXURY + listOf("Zalando", "Amazon")
            )
        )
        add(
            Product(
                "chilliwack", "Canada Goose Chilliwack Bomber", "Canada Goose", Category.OUTERWEAR, "🧥", 1395.0,
                listOf("Chilliwack Bomber", "Chilliwack Bomber Heritage"),
                listOf("Black", "Navy", "Military Green"),
                CLOTHING_SIZES,
                listOf("Canada Goose") + LUXURY + LUXURY_DEPARTMENT + DEPARTMENT
            )
        )
        add(
            Product(
                "maya", "Moncler Maya Short Down Jacket", "Moncler", Category.OUTERWEAR, "🧥", 1450.0,
                listOf("Maya", "Maya 70"),
                listOf("Black", "Navy", "Olive"),
                CLOTHING_SIZES,
                listOf("Moncler", "Selfridges", "Breuninger", "Nordstrom") + LUXURY + LUXURY_DEPARTMENT
            )
        )
        add(
            Product(
                "softshell", "Stone Island Soft Shell-R Jacket", "Stone Island", Category.OUTERWEAR, "🧥", 590.0,
                listOf("Soft Shell-R", "Soft Shell-R Hooded"),
                listOf("Black", "Navy", "Olive"),
                CLOTHING_SIZES,
                listOf("Stone Island", "END.", "Selfridges", "Breuninger", "Zalando") + LUXURY + LUXURY_DEPARTMENT
            )
        )
        add(
            Product(
                "bedale", "Barbour Bedale Wax Jacket", "Barbour", Category.OUTERWEAR, "🧥", 369.0,
                listOf("Bedale Wax", "Ashby Wax"),
                listOf("Sage", "Navy", "Olive"),
                CLOTHING_SIZES,
                listOf("Barbour", "END.", "Mr Porter", "Harrods") + DEPARTMENT + FASHION + listOf("Amazon")
            )
        )
        add(
            Product(
                "ma1", "Alpha Industries MA-1 Bomber", "Alpha Industries", Category.OUTERWEAR, "🧥", 189.0,
                listOf("MA-1", "MA-1 VF 59"),
                listOf("Black", "Sage Green", "Replica Blue"),
                CLOTHING_SIZES,
                listOf("Alpha Industries", "Snipes", "JD Sports", "Kickz") + FASHION + HIGH_STREET + MARKETPLACES
            )
        )
        add(
            Product(
                "denali", "The North Face Denali Jacket", "The North Face", Category.OUTERWEAR, "🧥", 200.0,
                listOf("Denali Jacket", "Denali Jacket W"),
                listOf("TNF Black", "Summit Navy", "Almond Butter"),
                CLOTHING_SIZES,
                listOf("The North Face", "JD Sports", "Snipes") + FASHION + OUTDOOR + SPORTS + listOf("Amazon")
            )
        )

        add(
            Product(
                "bettersweater", "Patagonia Better Sweater Fleece", "Patagonia", Category.KNITWEAR, "🧶", 140.0,
                listOf("Better Sweater 1/4 Zip", "Better Sweater Full Zip"),
                listOf("Stonewash", "Black", "Oatmeal"),
                CLOTHING_SIZES,
                listOf("Patagonia", "END.", "Mr Porter", "John Lewis", "Nordstrom") + OUTDOOR + FASHION + listOf("Amazon")
            )
        )
        add(
            Product(
                "techfleece", "Nike Tech Fleece Hoodie", "Nike", Category.KNITWEAR, "🧶", 129.99,
                listOf("Tech Fleece Hoodie", "Tech Fleece Windrunner"),
                listOf("Black", "Dark Grey Heather", "Olive"),
                CLOTHING_SIZES,
                listOf("Nike") + SNEAKER_CHAINS + SPORTS + FASHION + listOf("Amazon", "eBay")
            )
        )
        add(
            Product(
                "thflag", "Tommy Hilfiger Flag Logo Hoodie", "Tommy Hilfiger", Category.KNITWEAR, "🧶", 129.90,
                listOf("Flag Logo Hoodie", "Flag Logo Crew"),
                listOf("Navy", "Grey Heather", "White"),
                CLOTHING_SIZES,
                listOf("Tommy Hilfiger") + FASHION + HIGH_STREET + DEPARTMENT + listOf("Amazon", "eBay")
            )
        )
        add(
            Product(
                "fogessentials", "Fear of God Essentials Hoodie", "Fear of God Essentials", Category.KNITWEAR, "🧶", 110.0,
                listOf("Pullover Hoodie", "Full-Zip Hoodie"),
                listOf("Black", "Heather Oatmeal", "Dark Heather"),
                CLOTHING_SIZES,
                listOf("END.", "Selfridges", "Nordstrom", "Zalando", "ASOS") + LUXURY + RESALE + listOf("eBay")
            )
        )
        add(
            Product(
                "chase", "Carhartt WIP Hooded Chase Sweat", "Carhartt WIP", Category.KNITWEAR, "🧶", 99.0,
                listOf("Hooded Chase Sweat", "Chase Sweatshirt"),
                listOf("Black/Gold", "Dark Navy/Gold", "Grey Heather/Gold"),
                CLOTHING_SIZES,
                listOf("Carhartt WIP") + SNEAKER_BOUTIQUES + FASHION + listOf("Amazon")
            )
        )
        add(
            Product(
                "rlcable", "Ralph Lauren Cable-Knit Cotton Jumper", "Ralph Lauren", Category.KNITWEAR, "🧶", 219.0,
                listOf("Cable-Knit Crew", "Cable-Knit Quarter Zip"),
                listOf("Navy", "Cream", "Green"),
                CLOTHING_SIZES,
                listOf("Ralph Lauren", "Mr Porter", "Farfetch") + DEPARTMENT + LUXURY_DEPARTMENT + FASHION
            )
        )
        add(
            Product(
                "stussyhood", "Stüssy Basic Hoodie", "Stüssy", Category.KNITWEAR, "🧶", 150.0,
                listOf("Basic Hoodie", "Basic Zip Hoodie"),
                listOf("Black", "Ash Heather", "Navy"),
                CLOTHING_SIZES,
                listOf("Stüssy", "SSENSE", "Mr Porter", "Selfridges", "Urban Outfitters") + SNEAKER_BOUTIQUES + RESALE
            )
        )
        add(
            Product(
                "reverseweave", "Champion Reverse Weave Hoodie", "Champion", Category.KNITWEAR, "🧶", 90.0,
                listOf("Reverse Weave Hoodie", "Reverse Weave Crew"),
                listOf("Oxford Grey", "Black", "Navy"),
                CLOTHING_SIZES,
                listOf("Champion", "JD Sports", "Snipes", "Foot Locker") + FASHION + HIGH_STREET + MARKETPLACES + SPORTS
            )
        )

        add(
            Product(
                "rlpolo", "Ralph Lauren Custom Slim Polo", "Ralph Lauren", Category.TOPS, "👕", 129.0,
                listOf("Custom Slim Fit", "Classic Fit"),
                listOf("Navy", "White", "Red"),
                CLOTHING_SIZES,
                listOf("Ralph Lauren", "Mr Porter") + FASHION + DEPARTMENT + HIGH_STREET + listOf("Amazon")
            )
        )
        add(
            Product(
                "l1212", "Lacoste L.12.12 Polo Shirt", "Lacoste", Category.TOPS, "👕", 110.0,
                listOf("L.12.12 Classic Fit", "L.12.12 Slim Fit"),
                listOf("White", "Navy", "Green"),
                CLOTHING_SIZES,
                listOf("Lacoste", "JD Sports", "Foot Locker") + FASHION + DEPARTMENT + MARKETPLACES
            )
        )
        add(
            Product(
                "pockettee", "Carhartt WIP Pocket T-shirt", "Carhartt WIP", Category.TOPS, "👕", 45.0,
                listOf("S/S Pocket T-shirt", "L/S Pocket T-shirt"),
                listOf("Black", "White", "Hamilton Brown"),
                CLOTHING_SIZES,
                listOf("Carhartt WIP", "Mr Porter") + SNEAKER_BOUTIQUES + FASHION + listOf("Amazon")
            )
        )
        add(
            Product(
                "ckmonogram", "Calvin Klein Jeans Monogram T-shirt", "Calvin Klein", Category.TOPS, "👕", 45.0,
                listOf("Monogram Regular Fit", "Monogram Slim Fit"),
                listOf("Black", "White", "Grey Heather"),
                CLOTHING_SIZES,
                listOf("Calvin Klein", "JD Sports") + FASHION + HIGH_STREET + DEPARTMENT + MARKETPLACES
            )
        )
        add(
            Product(
                "clubtee", "Nike Sportswear Club T-shirt", "Nike", Category.TOPS, "👕", 29.99,
                listOf("Club T-shirt", "Club Max90 T-shirt"),
                listOf("Black", "White", "Dark Grey Heather"),
                CLOTHING_SIZES,
                listOf("Nike") + SNEAKER_CHAINS + SPORTS + FASHION + MARKETPLACES
            )
        )
        add(
            Product(
                "bossshirt", "BOSS Slim-Fit Stretch Cotton Shirt", "BOSS", Category.TOPS, "👔", 129.0,
                listOf("H-Hank Slim Fit", "Joe Regular Fit"),
                listOf("White", "Light Blue", "Black"),
                CLOTHING_SIZES,
                listOf("BOSS", "Mr Porter", "Flannels") + DEPARTMENT + FASHION + listOf("Amazon")
            )
        )

        add(
            Product(
                "lv501", "Levi's 501 Original", "Levi's", Category.JEANS, "👖", 109.90,
                listOf("501 Original", "501 '93"),
                listOf("Indigo", "Black", "Stonewash"),
                JEANS_SIZES,
                listOf("Levi's") + FASHION + HIGH_STREET + DEPARTMENT + MARKETPLACES
            )
        )
        add(
            Product(
                "lv511", "Levi's 511 Slim Fit", "Levi's", Category.JEANS, "👖", 99.90,
                listOf("511 Slim", "511 Slim Flex"),
                listOf("Dark Indigo", "Black", "Mid Wash"),
                JEANS_SIZES,
                listOf("Levi's", "JD Sports") + FASHION + HIGH_STREET + MARKETPLACES
            )
        )
        add(
            Product(
                "dickies874", "Dickies 874 Work Trousers", "Dickies", Category.JEANS, "👖", 65.0,
                listOf("874 Original Fit", "872 Slim Fit"),
                listOf("Black", "Khaki", "Dark Navy"),
                JEANS_SIZES,
                listOf("Dickies", "Snipes", "Size?") + SNEAKER_BOUTIQUES + FASHION + MARKETPLACES
            )
        )
        add(
            Product(
                "singleknee", "Carhartt WIP Single Knee Pant", "Carhartt WIP", Category.JEANS, "👖", 119.0,
                listOf("Single Knee Pant", "Double Knee Pant"),
                listOf("Black", "Hamilton Brown", "Blue"),
                JEANS_SIZES,
                listOf("Carhartt WIP", "Mr Porter", "Selfridges") + SNEAKER_BOUTIQUES + FASHION + listOf("Amazon")
            )
        )
        add(
            Product(
                "dstrukt", "Diesel D-Strukt Slim Jeans", "Diesel", Category.JEANS, "👖", 150.0,
                listOf("2019 D-Strukt", "2023 D-Finitive"),
                listOf("Dark Blue", "Black", "Light Blue"),
                JEANS_SIZES,
                listOf("Diesel", "Farfetch", "Flannels") + FASHION + DEPARTMENT + listOf("Amazon", "eBay")
            )
        )
        add(
            Product(
                "acne1996", "Acne Studios 1996 Loose Fit Jeans", "Acne Studios", Category.JEANS, "👖", 320.0,
                listOf("1996 Loose Fit", "1991 Slim Fit"),
                listOf("Mid Blue", "Black", "Light Blue"),
                JEANS_SIZES,
                listOf("Acne Studios", "END.", "Selfridges", "Breuninger") + LUXURY + LUXURY_DEPARTMENT
            )
        )

        add(
            Product(
                "techjogger", "Nike Tech Fleece Joggers", "Nike", Category.SPORTSWEAR, "🎽", 109.99,
                listOf("Tech Fleece Jogger", "Tech Fleece Open Hem"),
                listOf("Black", "Dark Grey Heather", "Light Carbon Heather"),
                CLOTHING_SIZES,
                listOf("Nike") + SNEAKER_CHAINS + SPORTS + FASHION + MARKETPLACES
            )
        )
        add(
            Product(
                "firebird", "adidas Adicolor Firebird Track Top", "adidas", Category.SPORTSWEAR, "🎽", 90.0,
                listOf("Firebird Track Top", "Beckenbauer Track Top"),
                listOf("Black/White", "Navy/White", "Green/White"),
                CLOTHING_SIZES,
                listOf("adidas") + SNEAKER_CHAINS + SPORTS + FASHION + HIGH_STREET + listOf("Amazon")
            )
        )
        add(
            Product(
                "tiro24", "adidas Tiro 24 Training Pants", "adidas", Category.SPORTSWEAR, "🎽", 55.0,
                listOf("Tiro 24 Training Pants", "Tiro 24 Sweat Pants"),
                listOf("Black/White", "Team Navy", "Team Royal Blue"),
                CLOTHING_SIZES,
                listOf("adidas") + SPORTS + SNEAKER_CHAINS + listOf("Zalando", "Otto") + MARKETPLACES
            )
        )
        add(
            Product(
                "irongate", "Trapstar Irongate Tracksuit", "Trapstar", Category.SPORTSWEAR, "🎽", 200.0,
                listOf("Irongate Chenille", "Irongate Arch"),
                listOf("Black/Grey", "Black/Red", "Navy"),
                CLOTHING_SIZES,
                listOf("Trapstar", "JD Sports", "Foot Locker", "Selfridges", "Flannels", "Harvey Nichols", "END.", "ASOS", "Zalando", "Very") + RESALE + listOf("eBay")
            )
        )
        add(
            Product(
                "uatech", "Under Armour Tech 2.0 T-shirt", "Under Armour", Category.SPORTSWEAR, "🎽", 30.0,
                listOf("Tech 2.0 Short Sleeve", "Tech 2.0 Long Sleeve"),
                listOf("Black", "Academy Blue", "Red"),
                CLOTHING_SIZES,
                listOf("Under Armour") + SPORTS + SNEAKER_CHAINS + FASHION + MARKETPLACES
            )
        )

        add(
            Product(
                "ganni", "Ganni Printed Mesh Midi Dress", "Ganni", Category.DRESSES, "👗", 265.0,
                listOf("Mesh Midi", "Mesh Maxi"),
                listOf("Black", "Flower Print", "Egret"),
                CLOTHING_SIZES,
                listOf("Ganni") + WOMENSWEAR + LUXURY + DEPARTMENT + listOf("Zalando", "About You")
            )
        )
        add(
            Product(
                "selfportrait", "Self-Portrait Lace Midi Dress", "Self-Portrait", Category.DRESSES, "👗", 420.0,
                listOf("Lace Midi", "Lace Mini"),
                listOf("Black", "Cream", "Pink"),
                CLOTHING_SIZES,
                listOf("Self-Portrait", "Selfridges", "Nordstrom") + WOMENSWEAR + LUXURY + LUXURY_DEPARTMENT
            )
        )
        add(
            Product(
                "rotate", "ROTATE Sequin Mini Dress", "ROTATE", Category.DRESSES, "👗", 330.0,
                listOf("Sequin Mini", "Sequin Wrap Mini"),
                listOf("Black", "Silver", "Pink"),
                CLOTHING_SIZES,
                listOf("ROTATE", "Selfridges", "Harvey Nichols") + WOMENSWEAR + LUXURY + listOf("Zalando", "About You")
            )
        )
        add(
            Product(
                "adella", "Free People Adella Maxi Slip Dress", "Free People", Category.DRESSES, "👗", 128.0,
                listOf("Adella Maxi Slip", "Adella Mini Slip"),
                listOf("Black", "Ivory", "Sage"),
                CLOTHING_SIZES,
                listOf("Free People") + FASHION + DEPARTMENT + WOMENSWEAR + listOf("Amazon")
            )
        )

        add(
            Product(
                "lepliage", "Longchamp Le Pliage Tote", "Longchamp", Category.BAGS, "👜", 130.0,
                listOf("Le Pliage M", "Le Pliage L"),
                listOf("Black", "Navy", "Bilberry"),
                ONE_SIZE,
                listOf("Longchamp") + DEPARTMENT + FASHION + LUXURY_DEPARTMENT + listOf("Farfetch", "Amazon", "Otto")
            )
        )
        add(
            Product(
                "tabby", "Coach Tabby Shoulder Bag 26", "Coach", Category.BAGS, "👜", 450.0,
                listOf("Tabby 26", "Tabby 20"),
                listOf("Brass/Black", "Silver/Chalk", "Brass/Wine"),
                ONE_SIZE,
                listOf("Coach", "Farfetch", "Flannels", "Revolve") + DEPARTMENT + LUXURY_DEPARTMENT + listOf("Zalando", "Amazon")
            )
        )
        add(
            Product(
                "jetset", "Michael Kors Jet Set Tote", "Michael Kors", Category.BAGS, "👜", 348.0,
                listOf("Jet Set Large", "Jet Set Medium"),
                listOf("Black", "Vanilla", "Brown"),
                ONE_SIZE,
                listOf("Michael Kors") + DEPARTMENT + FASHION + MARKETPLACES
            )
        )
        add(
            Product(
                "kanken", "Fjällräven Kånken Backpack", "Fjällräven", Category.BAGS, "🎒", 115.0,
                listOf("Kånken", "Kånken Mini"),
                listOf("Black", "Navy", "Frost Green"),
                ONE_SIZE,
                listOf("Fjällräven", "John Lewis") + OUTDOOR + FASHION + HIGH_STREET + MARKETPLACES
            )
        )
        add(
            Product(
                "littleamerica", "Herschel Little America Backpack", "Herschel", Category.BAGS, "🎒", 110.0,
                listOf("Little America", "Little America Mid"),
                listOf("Black", "Navy", "Ash Rose"),
                ONE_SIZE,
                listOf("Herschel", "John Lewis", "Nordstrom") + FASHION + OUTDOOR + SPORTS + listOf("Amazon", "eBay")
            )
        )

        add(
            Product(
                "59fifty", "New Era 59FIFTY New York Yankees Cap", "New Era", Category.HATS, "🧢", 45.0,
                listOf("59FIFTY Fitted", "59FIFTY Low Profile"),
                listOf("Black", "Navy", "Grey"),
                CAP_SIZES,
                listOf("New Era") + SNEAKER_CHAINS + FASHION + SPORTS + MARKETPLACES
            )
        )
        add(
            Product(
                "watchhat", "Carhartt WIP Acrylic Watch Hat", "Carhartt WIP", Category.HATS, "🧢", 25.0,
                listOf("Acrylic Watch Hat", "Short Watch Hat"),
                listOf("Black", "Hamilton Brown", "Grey Heather"),
                ONE_SIZE,
                listOf("Carhartt WIP", "Blue Tomato") + SNEAKER_BOUTIQUES + FASHION + listOf("Amazon", "eBay")
            )
        )
        add(
            Product(
                "clubcap", "Nike Club Unstructured Cap", "Nike", Category.HATS, "🧢", 24.99,
                listOf("Club Cap", "Club Futura Cap"),
                listOf("Black", "White", "Navy"),
                ONE_SIZE,
                listOf("Nike") + SNEAKER_CHAINS + SPORTS + FASHION + listOf("Amazon")
            )
        )
        add(
            Product(
                "rlcap", "Ralph Lauren Classic Chino Cap", "Ralph Lauren", Category.HATS, "🧢", 59.0,
                listOf("Classic Chino Cap", "Big Pony Cap"),
                listOf("Navy", "Black", "Stone"),
                ONE_SIZE,
                listOf("Ralph Lauren", "Mr Porter", "Farfetch") + DEPARTMENT + FASHION + listOf("Amazon")
            )
        )

        add(
            Product(
                "acnescarf", "Acne Studios Face Logo Scarf", "Acne Studios", Category.ACCESSORIES, "🧣", 220.0,
                listOf("Face Wool Scarf", "Face Mohair Scarf"),
                listOf("Grey Melange", "Black", "Pink"),
                ONE_SIZE,
                listOf("Acne Studios", "END.", "Net-a-Porter", "Selfridges", "Breuninger") + LUXURY + LUXURY_DEPARTMENT
            )
        )
        add(
            Product(
                "wayfarer", "Ray-Ban Wayfarer Classic", "Ray-Ban", Category.ACCESSORIES, "🕶️", 165.0,
                listOf("RB2140 50 mm", "RB2140 54 mm"),
                listOf("Black/G-15", "Tortoise/Green", "Blue/Grey"),
                ONE_SIZE,
                listOf("Ray-Ban", "Sunglass Hut") + FASHION + DEPARTMENT + MARKETPLACES
            )
        )
        add(
            Product(
                "aviator", "Ray-Ban Aviator Classic", "Ray-Ban", Category.ACCESSORIES, "🕶️", 170.0,
                listOf("RB3025 58 mm", "RB3025 62 mm"),
                listOf("Gold/G-15", "Silver/Grey Mirror", "Black/Green"),
                ONE_SIZE,
                listOf("Ray-Ban", "Sunglass Hut") + FASHION + DEPARTMENT + MARKETPLACES
            )
        )
        add(
            Product(
                "holbrook", "Oakley Holbrook", "Oakley", Category.ACCESSORIES, "🕶️", 150.0,
                listOf("Holbrook", "Holbrook XL"),
                listOf("Matte Black", "Polished Clear", "Tortoise"),
                ONE_SIZE,
                listOf("Oakley", "Sunglass Hut", "Zalando", "JD Sports") + SPORTS + OUTDOOR + MARKETPLACES
            )
        )
        add(
            Product(
                "marmont", "Gucci GG Marmont Leather Belt", "Gucci", Category.ACCESSORIES, "👝", 450.0,
                listOf("3 cm Belt", "4 cm Belt"),
                listOf("Black", "Brown", "White"),
                BELT_SIZES,
                listOf("Gucci", "Selfridges", "Breuninger", "Net-a-Porter", "Nordstrom") + LUXURY + LUXURY_DEPARTMENT
            )
        )

        add(
            Product(
                "cubanlink", "Cernucci Miami Cuban Link Chain", "Cernucci", Category.CHAINS, "⛓️", 115.0,
                listOf("8 mm", "10 mm"),
                listOf("Gold", "Silver"),
                MENS_CHAIN_LENGTHS,
                listOf("Cernucci", "Selfridges", "Harvey Nichols", "Flannels", "The Jewel Hut", "Argento") + FASHION + MARKETPLACES
            )
        )
        add(
            Product(
                "diamondcuban", "The GLD Shop Diamond Cuban Link Chain", "The GLD Shop", Category.CHAINS, "⛓️", 399.0,
                listOf("8 mm", "12 mm"),
                listOf("Yellow Gold", "White Gold", "Rose Gold"),
                MENS_CHAIN_LENGTHS,
                listOf("The GLD Shop", "Selfridges", "Nordstrom", "Macy's", "Urban Outfitters", "ASOS", "Zalando") + MARKETPLACES
            )
        )
        add(
            Product(
                "rope", "Jaxxon Rope Chain", "Jaxxon", Category.CHAINS, "⛓️", 139.0,
                listOf("3 mm", "5 mm"),
                listOf("Gold", "Silver"),
                MENS_CHAIN_LENGTHS,
                listOf("Jaxxon") + FASHION + DEPARTMENT + MARKETPLACES
            )
        )
        add(
            Product(
                "tennischain", "King Ice Tennis Chain", "King Ice", Category.CHAINS, "💎", 129.0,
                listOf("4 mm", "5 mm"),
                listOf("Gold", "White Gold"),
                MENS_CHAIN_LENGTHS,
                listOf("King Ice", "JD Sports", "Snipes", "Kickz", "Urban Outfitters", "Zalando", "ASOS", "Macy's") + MARKETPLACES
            )
        )
        add(
            Product(
                "figaro", "Craftd Figaro Chain", "Craftd", Category.CHAINS, "⛓️", 69.0,
                listOf("3 mm", "5 mm"),
                listOf("Gold", "Silver"),
                MENS_CHAIN_LENGTHS,
                listOf("Craftd", "Selfridges", "END.", "Flannels", "Very", "Next") + FASHION + MARKETPLACES
            )
        )
        add(
            Product(
                "boxchain", "Vitaly Box Chain Necklace", "Vitaly", Category.CHAINS, "⛓️", 75.0,
                listOf("Box Chain", "Cable Chain"),
                listOf("Silver", "Gold"),
                MENS_CHAIN_LENGTHS,
                listOf("Vitaly", "Nordstrom") + FASHION + SNEAKER_BOUTIQUES + listOf("Amazon")
            )
        )
        add(
            Product(
                "crosspendant", "Hatton Labs Cross Pendant Necklace", "Hatton Labs", Category.CHAINS, "✝️", 250.0,
                listOf("Cross Pendant", "Mini Cross Pendant"),
                listOf("Silver", "Gold"),
                MENS_CHAIN_LENGTHS,
                listOf("Hatton Labs", "END.", "Selfridges", "Harvey Nichols", "Zalando", "ASOS") + LUXURY
            )
        )
        add(
            Product(
                "orb", "Vivienne Westwood Mini Bas Relief Pendant", "Vivienne Westwood", Category.CHAINS, "💫", 145.0,
                listOf("Mini Bas Relief", "Petite Orb"),
                listOf("Gold", "Silver", "Rose Gold"),
                ONE_SIZE,
                listOf("Vivienne Westwood", "Selfridges", "Breuninger", "Zalando", "END.") + LUXURY + LUXURY_DEPARTMENT + WOMENSWEAR + listOf("eBay")
            )
        )
        add(
            Product(
                "curb", "Tom Wood Curb Chain", "Tom Wood", Category.CHAINS, "⛓️", 395.0,
                listOf("Curb Chain M", "Curb Chain L"),
                listOf("Silver", "Gold"),
                MENS_CHAIN_LENGTHS,
                listOf("Tom Wood", "END.", "Net-a-Porter", "Selfridges", "Breuninger", "Nordstrom") + LUXURY
            )
        )
        add(
            Product(
                "axiom", "Missoma Axiom Chain Necklace", "Missoma", Category.CHAINS, "⛓️", 149.0,
                listOf("Axiom Chain", "Chunky Axiom Chain"),
                listOf("Gold", "Silver"),
                CHAIN_LENGTHS,
                listOf("Missoma", "ASOS", "Zalando", "About You") + WOMENSWEAR + DEPARTMENT + listOf("Amazon")
            )
        )
        add(
            Product(
                "swarnecklace", "Swarovski Millenia Necklace", "Swarovski", Category.CHAINS, "💎", 145.0,
                listOf("Millenia Pendant", "Millenia Collar"),
                listOf("Rhodium", "Rose Gold", "Gold"),
                CHAIN_LENGTHS,
                listOf("Swarovski") + JEWELLERS + FASHION + DEPARTMENT + listOf("Amazon", "Otto")
            )
        )

        add(
            Product(
                "pandorabr", "Pandora Moments Snake Chain Bracelet", "Pandora", Category.JEWELLERY, "💍", 79.0,
                listOf("Sterling Silver", "14k Rose Gold-plated"),
                listOf("Silver", "Rose Gold", "Gold"),
                BRACELET_LENGTHS,
                listOf("Pandora", "Nordstrom", "John Lewis") + JEWELLERS + FASHION + MARKETPLACES
            )
        )
        add(
            Product(
                "mejurihoops", "Mejuri Bold Hoops", "Mejuri", Category.JEWELLERY, "💫", 128.0,
                listOf("14k Gold Vermeil", "Sterling Silver"),
                listOf("Gold", "Silver"),
                ONE_SIZE,
                listOf("Mejuri", "Farfetch", "Zalando") + WOMENSWEAR + DEPARTMENT
            )
        )
        add(
            Product(
                "mvsiren", "Monica Vinader Siren Muse Ring", "Monica Vinader", Category.JEWELLERY, "💍", 195.0,
                listOf("Sterling Silver", "18k Gold Vermeil"),
                listOf("Silver", "Gold"),
                RING_SIZES,
                listOf("Monica Vinader", "Farfetch") + WOMENSWEAR + DEPARTMENT + LUXURY_DEPARTMENT
            )
        )
        add(
            Product(
                "tsring", "Thomas Sabo Charm Club Ring", "Thomas Sabo", Category.JEWELLERY, "💍", 98.0,
                listOf("Charm Club", "Charming"),
                listOf("Silver", "Gold", "Rose Gold"),
                RING_SIZES,
                listOf("Thomas Sabo", "Breuninger", "Galeries Lafayette") + JEWELLERS + FASHION + listOf("Amazon", "Otto")
            )
        )
        add(
            Product(
                "swarstuds", "Swarovski Millenia Stud Earrings", "Swarovski", Category.JEWELLERY, "💎", 99.0,
                listOf("Square Cut Studs", "Round Cut Studs"),
                listOf("Rhodium", "Gold", "Rose Gold"),
                ONE_SIZE,
                listOf("Swarovski") + JEWELLERS + FASHION + DEPARTMENT + listOf("Amazon")
            )
        )
        add(
            Product(
                "tennisbracelet", "Ana Luisa Tennis Bracelet", "Ana Luisa", Category.JEWELLERY, "💎", 105.0,
                listOf("Classic Tennis", "Petite Tennis"),
                listOf("Gold", "Silver"),
                BRACELET_LENGTHS,
                listOf("Ana Luisa", "Nordstrom", "Selfridges") + WOMENSWEAR + FASHION + listOf("Amazon")
            )
        )
        add(
            Product(
                "signet", "Serge DeNimes Oval Signet Ring", "Serge DeNimes", Category.JEWELLERY, "💍", 95.0,
                listOf("Oval Signet", "Square Signet"),
                listOf("Silver", "Gold"),
                RING_SIZES,
                listOf("Serge DeNimes", "Selfridges", "Harvey Nichols", "END.", "Flannels", "Mr Porter", "Next", "Very") + FASHION + JEWELLERS
            )
        )
        add(
            Product(
                "cubanbracelet", "Cernucci Cuban Link Bracelet", "Cernucci", Category.JEWELLERY, "⛓️", 69.0,
                listOf("6 mm", "8 mm"),
                listOf("Gold", "Silver"),
                MENS_BRACELET_LENGTHS,
                listOf("Cernucci", "Selfridges", "Flannels", "The Jewel Hut") + FASHION + MARKETPLACES
            )
        )

        add(
            Product(
                "dwatch", "Daniel Wellington Petite Melrose", "Daniel Wellington", Category.WATCHES, "⌚", 179.0,
                listOf("28 mm", "32 mm"),
                listOf("Rose Gold", "Gold", "Silver"),
                ONE_SIZE,
                listOf("Daniel Wellington", "Watch Shop", "Tic Watches") + JEWELLERS + FASHION + MARKETPLACES
            )
        )
        add(
            Product(
                "seiko5", "Seiko 5 Sports SRPD", "Seiko", Category.WATCHES, "⌚", 320.0,
                listOf("SRPD55 Black", "SRPD51 Blue"),
                listOf("Black", "Blue", "Green"),
                ONE_SIZE,
                listOf("Seiko Boutique") + WATCH_DEALERS + JEWELLERS + WATCH_DISCOUNTERS + listOf("Amazon", "eBay")
            )
        )
        add(
            Product(
                "casio", "Casio Vintage A168", "Casio", Category.WATCHES, "⌚", 69.90,
                listOf("A168WA Steel", "A168WEGB Gold"),
                listOf("Silver", "Gold", "Black"),
                ONE_SIZE,
                listOf("Casio", "Watch Shop", "Tic Watches", "H.Samuel") + FASHION + HIGH_STREET + MARKETPLACES
            )
        )
        add(
            Product(
                "ga2100", "Casio G-Shock GA-2100", "Casio", Category.WATCHES, "⌚", 99.0,
                listOf("GA-2100 Analog-Digital", "GA-B2100 Solar"),
                listOf("Black", "Olive", "White"),
                ONE_SIZE,
                listOf("Casio", "JD Sports", "Snipes", "Size?", "Watch Shop", "Tic Watches", "H.Samuel", "Ernest Jones", "Christ") + FASHION + MARKETPLACES
            )
        )
        add(
            Product(
                "prx", "Tissot PRX 40 mm", "Tissot", Category.WATCHES, "⌚", 375.0,
                listOf("PRX Quartz", "PRX Powermatic 80"),
                listOf("Blue", "Green", "Silver"),
                ONE_SIZE,
                listOf("Tissot") + WATCH_DEALERS + JEWELLERS + WATCH_DISCOUNTERS + listOf("Amazon")
            )
        )
        add(
            Product(
                "khakifield", "Hamilton Khaki Field Mechanical", "Hamilton", Category.WATCHES, "⌚", 575.0,
                listOf("38 mm", "42 mm"),
                listOf("Black", "Green", "Khaki"),
                ONE_SIZE,
                listOf("Hamilton", "Goldsmiths", "Beaverbrooks", "Christ", "Mr Porter", "END.") + WATCH_DEALERS + WATCH_DISCOUNTERS + listOf("Amazon")
            )
        )
        add(
            Product(
                "presage", "Seiko Presage Cocktail Time", "Seiko", Category.WATCHES, "⌚", 450.0,
                listOf("Cocktail Time", "Cocktail Time Star Bar"),
                listOf("Ice Blue", "Blue", "Brown"),
                ONE_SIZE,
                listOf("Seiko Boutique") + WATCH_DEALERS + JEWELLERS + WATCH_DISCOUNTERS + listOf("Amazon")
            )
        )
        add(
            Product(
                "tsuyosa", "Citizen Tsuyosa Automatic", "Citizen", Category.WATCHES, "⌚", 399.0,
                listOf("40 mm", "37 mm"),
                listOf("Turquoise", "Yellow", "Black"),
                ONE_SIZE,
                listOf("Citizen", "Zalando") + WATCH_DEALERS + JEWELLERS + listOf("Jomashop", "Amazon", "eBay")
            )
        )
        add(
            Product(
                "qtimex", "Timex Q Reissue", "Timex", Category.WATCHES, "⌚", 179.0,
                listOf("Q Reissue 38 mm", "Q Falcon Eye"),
                listOf("Blue/Red", "Black", "Blue"),
                ONE_SIZE,
                listOf("Timex", "Mr Porter", "END.", "Watch Shop", "Tic Watches", "John Lewis", "Nordstrom") + FASHION + MARKETPLACES
            )
        )
        add(
            Product(
                "grant", "Fossil Grant Chronograph", "Fossil", Category.WATCHES, "⌚", 169.0,
                listOf("Grant 44 mm", "Grant Sport 44 mm"),
                listOf("Brown/Rose Gold", "Black", "Navy"),
                ONE_SIZE,
                listOf("Fossil", "Watch Shop", "Macy's") + FASHION + JEWELLERS + MARKETPLACES
            )
        )
        add(
            Product(
                "formula1", "TAG Heuer Formula 1 Quartz", "TAG Heuer", Category.WATCHES, "⌚", 1700.0,
                listOf("43 mm", "38 mm"),
                listOf("Black", "Blue", "Green"),
                ONE_SIZE,
                listOf("TAG Heuer", "Goldsmiths", "Beaverbrooks", "Ernest Jones", "Christ", "Harrods") + WATCH_DEALERS + WATCH_DISCOUNTERS
            )
        )
        add(
            Product(
                "applewatchse", "Apple Watch SE", "Apple", Category.WATCHES, "⌚", 279.0,
                listOf("40 mm GPS", "44 mm GPS"),
                listOf("Midnight", "Starlight", "Silver"),
                WATCH_BANDS,
                listOf("Apple", "John Lewis", "Otto", "Very") + ELECTRONICS + MARKETPLACES
            )
        )
        add(
            Product(
                "fr265", "Garmin Forerunner 265", "Garmin", Category.WATCHES, "⌚", 449.99,
                listOf("42 mm", "46 mm"),
                listOf("Black", "Whitestone", "Aqua"),
                ONE_SIZE,
                listOf("Garmin") + ELECTRONICS + SPORTS + OUTDOOR + MARKETPLACES
            )
        )
    }.map { product ->
        val stocked = product.copy(stores = product.stores.distinct())
        stocked.copy(offers = OfferGenerator.offersFor(stocked), image = ProductImages[product.id])
    }

    val brands: List<String> = products
        .groupingBy { it.brand }
        .eachCount()
        .entries
        .sortedWith(compareByDescending<Map.Entry<String, Int>> { it.value }.thenBy { it.key.lowercase() })
        .map { it.key }

    fun countIn(category: Category): Int = products.count { it.category == category }

    fun heroFilters(product: Product): Filters = OfferGenerator.heroFor(product)
}
