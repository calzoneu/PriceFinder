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

## Shopping flow

- **Home** offers quick search, featured categories and the three largest sample discounts.
- **Browse** combines search, category, brand and size. Choose a category to see its sizes. Pick a size to rank matching in-stock offers by price. Any size clears the preference for that category.
- **Deals** shows discounted available offers, largest percentage first.
- **Saved** keeps bookmarked products on this device. Removing a bookmark offers Undo. Saved tracks the product, so its starting price covers all variants.
- **Compare prices** opens the exact model, colour and size of the tapped offer. Adjust or clear options to compare other variants. Size choices are remembered by category. Offer details show simulated stock and shipping. Example photos may show another colour.
- **Price breakdown** lists matching offers and separates sold-out listings. Price differences exclude shipping.

The catalogue and offers work offline. Coil caches photos and the app draws local category illustrations if images are missing or unavailable. Photo credits open the original Wikimedia page. The app has no account, live retail feed, purchase flow or notifications.

## Implementation

The single activity hosts Compose with Material 3. The ViewModel stores the tab, query, product, filters and navigation in SavedStateHandle. Private SharedPreferences store only saved product IDs and preferred sizes. The generated catalogue and price index initialize off the main thread. See `data/PriceRepository.kt` for matching and `ui/theme` for the cobalt palette, system light/dark themes, typography and shared dimensions.

## Verification

With JDK 21, SDK Platform 35 and a test emulator running, use the following commands from PowerShell.

```powershell
.\gradlew.bat assembleDebug testDebugUnitTest lintDebug
.\gradlew.bat connectedDebugAndroidTest
```

The debug build is written to `app/build/outputs/apk/debug/app-debug.apk`. Use a test emulator for instrumentation because the shopping tests exercise local preferences and bookmarks.

## Live data

A live version would require an authorized retailer feed, exact variant identifiers, freshness and offline rules, product links and licensed photos. The demo never submits a purchase.
