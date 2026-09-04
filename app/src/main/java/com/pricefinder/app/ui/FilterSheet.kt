package com.pricefinder.app.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.pricefinder.app.model.Facets
import com.pricefinder.app.model.Filters
import com.pricefinder.app.model.Product
import com.pricefinder.app.ui.components.Eyebrow
import com.pricefinder.app.ui.components.swatchFor
import com.pricefinder.app.ui.theme.PF

/**
 * Variant filters for the product being compared.
 *
 * Edits are held in a local draft and only reach the ViewModel on "Show results",
 * so a half-made choice never reshuffles the ranking underneath the shopper.
 */
@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun FilterSheet(
    product: Product,
    facets: Facets,
    filters: Filters,
    inStockOnly: Boolean,
    onDismiss: () -> Unit,
    onApply: (Filters, Boolean) -> Unit
) {
    val colors = PF.colors
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    var draft by remember { mutableStateOf(filters) }
    var stockOnly by remember { mutableStateOf(inStockOnly) }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = colors.surface,
        contentColor = colors.ink
    ) {
        Column(Modifier.padding(horizontal = 20.dp)) {
            Text("Filters", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = colors.ink)

            Column(
                modifier = Modifier
                    .heightIn(max = 460.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                FilterGroup("Brand") {
                    OptionChip(product.brand, selected = true, enabled = false) {}
                }

                FilterGroup("Model / version") {
                    OptionChip("Any", draft.model == null) { draft = draft.copy(model = null) }
                    facets.models.forEach { value ->
                        OptionChip(value, draft.model == value) { draft = draft.copy(model = value) }
                    }
                }

                if (!product.isOneSize) {
                    FilterGroup("Size") {
                        OptionChip("Any", draft.size == null) { draft = draft.copy(size = null) }
                        facets.sizes.forEach { value ->
                            OptionChip(value, draft.size == value) { draft = draft.copy(size = value) }
                        }
                    }
                }

                FilterGroup("Colour / finish") {
                    OptionChip("Any", draft.color == null) { draft = draft.copy(color = null) }
                    facets.colors.forEach { value ->
                        OptionChip(
                            label = value,
                            selected = draft.color == value,
                            swatch = swatchFor(value)
                        ) { draft = draft.copy(color = value) }
                    }
                }

                HorizontalDivider(color = colors.line)

                Row(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(Modifier.weight(1f)) {
                        Text("In stock only", fontSize = 13.5.sp, fontWeight = FontWeight.SemiBold, color = colors.ink)
                        Text("Hide listings you cannot buy today", fontSize = 12.sp, color = colors.ink3)
                    }
                    Switch(
                        checked = stockOnly,
                        onCheckedChange = { stockOnly = it },
                        colors = SwitchDefaults.colors(
                            checkedTrackColor = colors.good,
                            checkedThumbColor = colors.surface,
                            checkedBorderColor = colors.good
                        )
                    )
                }
            }

            Spacer(Modifier.height(4.dp))
            HorizontalDivider(color = colors.line)
            Spacer(Modifier.height(12.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(
                    modifier = Modifier
                        .weight(1f)
                        .border(1.dp, colors.line2, RoundedCornerShape(11.dp))
                        .clickable { draft = Filters() }
                        .padding(vertical = 13.dp),
                    horizontalArrangement = Arrangement.Center
                ) {
                    Text("Clear all", color = colors.ink, fontSize = 13.5.sp, fontWeight = FontWeight.SemiBold)
                }
                Row(
                    modifier = Modifier
                        .weight(2f)
                        .background(colors.accent, RoundedCornerShape(14.dp))
                        .clickable { onApply(draft, stockOnly) }
                        .padding(vertical = 13.dp),
                    horizontalArrangement = Arrangement.Center
                ) {
                    Text("Show results", color = colors.onAccent, fontSize = 15.sp, fontWeight = FontWeight.Bold)
                }
            }
            Spacer(Modifier.height(24.dp))
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun FilterGroup(label: String, content: @Composable () -> Unit) {
    Column(Modifier.padding(top = 14.dp, bottom = 4.dp)) {
        Eyebrow(label)
        Spacer(Modifier.height(9.dp))
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            content()
        }
    }
}

@Composable
private fun OptionChip(
    label: String,
    selected: Boolean,
    enabled: Boolean = true,
    swatch: androidx.compose.ui.graphics.Color? = null,
    onClick: () -> Unit
) {
    val colors = PF.colors
    Row(
        modifier = Modifier
            .background(if (selected) colors.accent else colors.surface, RoundedCornerShape(11.dp))
            .border(1.dp, if (selected) colors.accent else colors.line2, RoundedCornerShape(11.dp))
            .then(if (enabled) Modifier.clickable(onClick = onClick) else Modifier)
            .padding(horizontal = 14.dp, vertical = 9.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        if (swatch != null) {
            Box(
                Modifier
                    .size(14.dp)
                    .background(swatch, CircleShape)
                    .border(1.dp, colors.line2, CircleShape)
            )
        }
        Text(
            label,
            color = if (selected) colors.onAccent else colors.ink2,
            fontSize = 13.5.sp,
            fontWeight = FontWeight.SemiBold
        )
    }
}
