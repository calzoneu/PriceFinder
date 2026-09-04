# Price Finder — Android

Find the lowest price for a product across multiple stores, filtered to the exact
size, colour and model you want. Kotlin + Jetpack Compose, Material 3.

> **Sample data.** Prices, discounts and stock levels in this project are generated,
> not live retail prices. The store names are real so the UI reads realistically; no
> network call is made anywhere in the app. See *Going live* below.

---

## Open it

1. Android Studio → **File ▸ Open** → select the `PriceFinder` folder (the one with
   `settings.gradle.kts` in it).
2. Let Gradle sync. It downloads AGP, Kotlin and Compose on first run, so give it a
   few minutes and a working internet connection.
3. Run the `app` configuration on a device or emulator (API 26+).

Requirements: Android Studio Ladybug or newer, JDK 17 (bundled with Studio),
Android SDK Platform 35.

Command line:

```bash
./gradlew assembleDebug     # build an APK
./gradlew installDebug      # build and install on a connected device
./gradlew test              # run the ranking unit tests (JVM, no device needed)
```

---

## What the app does

Three screens, no navigation library — screen state lives in the ViewModel.

**Search** — free-text search across 33 products, plus a category grid
(Sneakers, Boots & Sandals, Outerwear, Knitwear & Hoodies, Jeans & Tops, Dresses,
Bags, Accessories, Jewellery, Watches) and a brand chip row covering 31 brands.
Every row shows a "from" price and how many stores currently stock the item.

**Results** — the comparison. The cheapest buyable offer that matches every filter
is promoted to a best-price card with the discount, the saving against the priciest
matching store, and the exact variant it applies to. Everything else is ranked low
to high with its gap to the winner. Sold-out matches are listed separately and can
never win.

**Price breakdown** — the full spread for the current filters: lowest, highest, the
gap between them, and every matching listing including the unavailable ones.

**Filter sheet** — a Material 3 `ModalBottomSheet` offering model, size and colour.
Only values a real listing actually uses are offered, so you can never filter
yourself into an empty screen by accident. The size group hides itself for one-size
items like hoops and scarves. Edits are held in a local draft and only applied on
"Show results".

---

## Project layout

```
app/src/main/java/com/pricefinder/app/
├── MainActivity.kt              edge-to-edge host, sets the theme
├── model/Models.kt              Product, Offer, Filters, Ranking, Stock, Category
├── data/
│   ├── Stores.kt                the 30 retailers, badge colours, shipping lines
│   ├── Catalog.kt               the 33 sample products
│   ├── OfferGenerator.kt        deterministic sample listings (seeded per product)
│   └── PriceRepository.kt       search, ranking, facets  ← the seam to replace
└── ui/
    ├── PriceFinderViewModel.kt  UiState + all state transitions
    ├── PriceFinderApp.kt        screen switching, snackbars, sheet host
    ├── FilterSheet.kt           variant filters
    ├── components/Common.kt     store badge, stock pill, discount pill, chips, money()
    ├── screens/SearchScreen.kt
    ├── screens/ResultsScreen.kt
    ├── screens/DetailScreen.kt
    └── theme/                   palette, type scale
```

### The ranking rule

All of it lives in `PriceRepository.rank()`:

1. Keep offers matching every active filter (a null filter field means "any").
2. Drop anything sold out — an unbeatable price you cannot buy is not a deal.
3. Sort ascending. The first one wins.
4. The saving is `highest matching price − winner's price`, so the number on the
   card refers to something the shopper can actually see in the list below it.

`app/src/test/java/com/pricefinder/app/RankingTest.kt` asserts each of those, plus
that filter options never offer a value no listing uses, and that a discount badge
only appears against a genuine markdown. Run with `./gradlew test`.

---

## Design system

The palette is in `ui/theme/Theme.kt` as `PriceFinderColors`, exposed through
`PF.colors` and a `CompositionLocal`, with a Material 3 `ColorScheme` derived from
it for the framework widgets. Light and dark are both defined explicitly.

- **Accent** — deep teal (`#0D5058` light, `#5FD4C6` dark). Used for actions only.
- **Semantic** — green for the best price, amber for low stock, red for sold out and
  markdowns. Deliberately separate from the accent, so a discount never reads as a
  warning and vice versa.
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
   `CustomTabsIntent` (or `Intent.ACTION_VIEW`) onto the offer's deep link, and add
   `<uses-permission android:name="android.permission.INTERNET" />` to the manifest —
   it is not there now because nothing in this build touches the network.

### Natural next features

Price history and drop alerts (`WorkManager` + a local Room cache), a saved-items
screen, and multi-currency handling.
