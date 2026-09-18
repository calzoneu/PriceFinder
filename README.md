# Price Finder — Android

Find the lowest price for a product across multiple stores, filtered to the exact
size, colour and model you want. Kotlin + Jetpack Compose, Material 3.

> **Sample data.** Prices, discounts and stock levels in this project are generated,
> not live retail prices. The store names are real so the UI reads realistically.
> The only network traffic is product photos, loaded from Wikimedia Commons. See
> *Going live* below.

---

## Open it

1. Android Studio → **File ▸ Open** → select the `PriceFinder` folder (the one with
   `settings.gradle.kts` in it).
2. Let Gradle sync. It downloads AGP, Kotlin and Compose on first run, so give it a
   few minutes and a working internet connection.
3. Run the `app` configuration on a device or emulator (API 26+).

Requirements: Android Studio Ladybug or newer, Android SDK Platform 35, and a JDK
from 17 to 23 for Gradle. Newer Android Studio releases bundle JDK 25, which this
project's Gradle (8.11.1) can't run on — point **Settings ▸ Build, Execution,
Deployment ▸ Build Tools ▸ Gradle ▸ Gradle JDK** at a JDK 21 install instead.

Command line:

```bash
./gradlew assembleDebug     # build an APK
./gradlew installDebug      # build and install on a connected device
./gradlew test              # run the ranking and catalogue unit tests (JVM, no device needed)
```

---

## What the app does

Three tabs plus a product page, no navigation library — screen state lives in the
ViewModel, and the system back button steps back through it.

**Home** — a search bar, four colour-coded category cards and the deal of the day
(the single biggest markdown right now).

**Browse** — free-text search across 112 products (every word must match, in any
order), a scrolling row of all 14 categories in their own colours (Sneakers, Boots &
Sandals, Outerwear, Knitwear & Hoodies, T-shirts & Tops, Jeans & Trousers,
Sportswear, Dresses, Bags, Caps & Hats, Accessories, Chains & Pendants, Jewellery,
Watches), and 81 brands, collapsed to the biggest 12 until you tap "+N more". Every
product is compared across 13 to 28 of the 165 retailers.

**Deals** — every product whose cheapest buyable listing is marked down, biggest
markdown first, filterable by category.

**Product page** — a header in the category's colour with a product photo where one
is available (47 products; the rest show their emoji), then size, colour and model
dropdowns. They only offer values a real listing uses, so you can't pick your way
into an empty screen, and the size one hides itself for one-size items. The cheapest
buyable offer that matches is promoted to a green best-price card with the saving
against the priciest matching store; every other store is listed cheapest first. Sold-out
stores are hidden behind a "Show N sold-out stores" link and can never win. A bar
pinned to the bottom always shows the lowest price and a button to that store.

**Price breakdown** — the full spread for the current options: lowest, highest, the
gap between them, and every matching listing including the sold-out ones.

---

## Project layout

```
app/src/main/java/com/pricefinder/app/
├── MainActivity.kt              edge-to-edge host, theme, photo loader (Coil)
├── model/Models.kt              Product, Offer, Deal, Filters, Ranking, Stock, Category
├── data/
│   ├── Stores.kt                the 165 retailers, badge colours, shipping lines
│   ├── Catalog.kt               the 112 sample products + who stocks what
│   ├── ProductImages.kt         freely licensed product photos and their credits
│   ├── OfferGenerator.kt        deterministic sample listings (seeded per product)
│   └── PriceRepository.kt       search, ranking, deals, facets  ← the seam to replace
└── ui/
    ├── PriceFinderViewModel.kt  UiState, tabs, back stack, all state transitions
    ├── PriceFinderApp.kt        bottom bar, screen switching, snackbars
    ├── components/Common.kt     product tile and photo, store row, chips, money()
    ├── screens/HomeScreen.kt
    ├── screens/BrowseScreen.kt
    ├── screens/DealsScreen.kt
    ├── screens/ProductScreen.kt
    ├── screens/DetailScreen.kt  price breakdown
    └── theme/                   palette, category colours, type scale
```

### The ranking rule

All of it lives in `PriceRepository.rank()`:

1. Keep offers matching every active filter (a null filter field means "any").
2. Drop anything sold out — an unbeatable price you cannot buy is not a deal.
3. Sort ascending. The first one wins.
4. The saving is `highest matching price − winner's price`, so the number on the
   card refers to something the shopper can actually see in the list below it.

`app/src/test/java/com/pricefinder/app/RankingTest.kt` asserts each of those, plus
that the variant pickers never offer a value no listing uses, and that a discount
badge only appears against a genuine markdown. `CatalogTest.kt` guards the data:
every store a product names is a known retailer, ids are unique, deals are real
markdowns in order, and every photo is credited. Run with `./gradlew test`.

---

## Design system

The palette is in `ui/theme/Theme.kt` as `PriceFinderColors`, exposed through
`PF.colors` and a `CompositionLocal`, with a Material 3 `ColorScheme` derived from
it for the framework widgets. Light and dark are both defined explicitly.

- **Chrome** — a soft off-white page, white cards, near-black actions (inverted in
  dark mode). Kept quiet so the colour comes from the content.
- **Categories** — each category has a hue (`PF.hue(category)`, a `CategoryHue` of
  container, content and on-container colours, light and dark). It fills the
  category's cards, chips, product tiles and the product page header. Chains are
  gold on purpose.
- **Semantic** — green for the best price, amber for low stock, red for sold out and
  markdowns. Deliberately separate from the category colours, so a discount never
  reads as a warning and vice versa.
- **Type** — four sizes, two weights (`ui/theme/Type.kt`). Prices use a monospaced
  style with tabular figures, because the whole point of the screen is comparing
  numbers down a column.

To match the web prototype's typography exactly, drop Bricolage Grotesque and IBM
Plex Mono `.ttf` files into `app/src/main/res/font/` and swap the two `FontFamily`
values at the top of `Type.kt`.

---

## Going live

`PriceRepository` is the only thing that needs to change. Make its functions
`suspend`, back them with a real source, and the UI keeps working as-is.

1. **Get prices from feeds, not scraping.** Retailer product feeds and affiliate
   APIs — Amazon PA-API, Awin, Tradedoubler, Rakuten Advertising — give you price,
   stock and a commissionable deep link, legally and in bulk. Scraping retail sites
   breaks constantly and violates most terms of service.
2. **Solve variant matching.** This is the hard part, not the UI. Two listings are
   the same product only if brand, model *and* variant agree, and every retailer
   describes those differently. GTIN/EAN is the reliable key when present; otherwise
   you need normalisation rules per category. Jewellery is the worst case — ring
   sizing conventions, plating descriptions and carat weights vary wildly between
   retailers.
3. **Cache and timestamp.** Show shoppers when a price was last checked, and never
   present a stale price as current.
4. **Open real links.** Replace the demo snackbar in `PriceFinderApp.kt` with a
   `CustomTabsIntent` (or `Intent.ACTION_VIEW`) onto the offer's deep link.
5. **Use the feed's photos.** `ProductImages.kt` holds freely licensed Wikimedia
   Commons photos, which cover 47 of the 112 products and sometimes show the model
   line rather than the exact colourway. Retailer and affiliate feeds come with
   product images you're licensed to show; put those URLs on `Product.image` instead.

### Natural next features

Price history and drop alerts (`WorkManager` + a local Room cache), a saved-items
screen, and multi-currency handling.
