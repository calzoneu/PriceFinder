package com.pricefinder.app

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import com.pricefinder.app.data.PriceRepository
import com.pricefinder.app.model.Category
import com.pricefinder.app.ui.components.money
import org.junit.Rule
import org.junit.Test

class ShoppingFlowTest {
    @get:Rule val rule = createAndroidComposeRule<MainActivity>()

    private fun waitFor(label: String) {
        rule.waitUntil(20_000) { rule.onAllNodesWithText(label).fetchSemanticsNodes().isNotEmpty() }
    }

    @Test fun searchFailureAndRecovery() {
        waitFor("Price Finder")
        rule.onNodeWithText("Search products or brands").performClick()
        rule.onNode(hasSetTextAction()).performTextInput("zzzznoresults")
        rule.onNode(hasSetTextAction()).performImeAction()
        waitFor("No matching products")
        rule.onNodeWithText("Clear filters").performClick()
        rule.onNode(hasSetTextAction()).performTextInput("samba")
        rule.onNode(hasSetTextAction()).performImeAction()
        waitFor("adidas Samba OG")
        rule.onNodeWithText("adidas Samba OG").performClick()
        rule.onNodeWithText("Compare prices").assertIsDisplayed()
        rule.onNodeWithContentDescription("Back").performClick()
        rule.onNode(hasSetTextAction()).assertTextContains("samba")
    }

    @Test fun sizePriceBreakdownAndRecreation() {
        waitFor("Price Finder")
        rule.onAllNodesWithText("Sneakers").onFirst().performClick()
        rule.onNodeWithText("42").performScrollTo().performClick()
        val first = PriceRepository.results("", Category.SNEAKERS, null, "42").first()
        rule.onNode(hasText(first.product.name) and hasText(money(first.offer.price))).performClick()
        rule.activityRule.scenario.recreate()
        waitFor("Compare prices")
        rule.onNodeWithText("Size: 42").assertExists()
        rule.onNodeWithText("See price breakdown").performClick()
        rule.onNodeWithText("Price breakdown").assertIsDisplayed()
        rule.onNodeWithContentDescription("Back").performClick()
        rule.onNodeWithText("Compare prices").assertIsDisplayed()
        rule.onNodeWithContentDescription("Back").performClick()
        rule.onNodeWithText("42").assertIsSelected()
        rule.onNodeWithText("Any size").performScrollTo().performClick()
    }

    @Test fun saveRemoveAndUndo() {
        waitFor("Price Finder")
        rule.onNodeWithText("All deals").performScrollTo().performClick()
        val product = PriceRepository.deals().first().product
        rule.onNodeWithText(product.name).performClick()
        val alreadySaved = rule.onAllNodesWithContentDescription("Remove from saved products")
            .fetchSemanticsNodes().isNotEmpty()
        if (!alreadySaved) rule.onNodeWithContentDescription("Save product").performClick()
        rule.onNodeWithContentDescription("Back").performClick()
        rule.onNodeWithText("Saved").performClick()
        rule.onNodeWithContentDescription("Remove ${product.name} from saved").performClick()
        waitFor("Undo")
        rule.onNodeWithText("Undo").performClick()
        rule.onNodeWithText(product.name).assertExists()
        if (!alreadySaved) rule.onNodeWithContentDescription("Remove ${product.name} from saved").performClick()
    }

    @Test fun chooseBrandAndInspectOffer() {
        waitFor("Price Finder")
        rule.onNodeWithText("Browse").performClick()
        rule.onNodeWithText("All categories").performClick()
        rule.onNodeWithText("Sneakers").performClick()
        rule.onNodeWithText("All brands").performClick()
        rule.onNodeWithText("Find a brand").performTextInput("adidas")
        rule.onNode(hasText("adidas") and !hasSetTextAction()).performClick()
        rule.onNodeWithText("Brand: adidas").assertExists()
        rule.onNodeWithText("Any size").performClick()
        val match = PriceRepository.results("", Category.SNEAKERS, "adidas", null).first()
        rule.onNodeWithText(match.product.name).performClick()
        rule.onNodeWithText("Clear options").performScrollTo().performClick()
        rule.onNodeWithText("Any colour").performClick()
        rule.onNodeWithText(match.offer.color).performClick()
        rule.onNodeWithText("Colour: ${match.offer.color}").assertExists()
        rule.onNode(hasScrollToIndexAction()).performScrollToNode(hasText("Offer details"))
        rule.onNodeWithText("Offer details").performClick()
        rule.onNodeWithText("Done").performClick()
        rule.onNodeWithText("See price breakdown").performClick()
        rule.onNodeWithText("Available offers").assertExists()
    }
}
