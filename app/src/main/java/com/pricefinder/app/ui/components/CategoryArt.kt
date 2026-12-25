package com.pricefinder.app.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.withTransform
import androidx.compose.ui.graphics.vector.PathParser
import com.pricefinder.app.model.Category
import com.pricefinder.app.ui.theme.PF

/** Monochrome category outlines for missing or unavailable photographs. */
@Composable
fun CategoryArt(category: Category, modifier: Modifier = Modifier) {
    val ink = PF.colors.ink2
    Box(modifier.drawWithCache {
        val unit = minOf(size.width, size.height) / 40f
        val outline = when (category) {
            Category.SNEAKERS, Category.BOOTS ->
                "M4 27V14Q10 18 15 11L23 18Q26 20 32 20Q36 21 36 27ZM4 24H36M17 14L14 17M20 16L17 19M23 18L20 21"
            Category.WATCHES ->
                "M20 10A10 10 0 1 0 20 30A10 10 0 1 0 20 10M14 12L15 4H25L26 12M14 28L15 36H25L26 28M20 14V20L25 23"
            Category.CHAINS, Category.JEWELLERY ->
                "M7 6Q9 20 20 23Q31 20 33 6M20 23L25 28L20 34L15 28Z"
            Category.BAGS -> "M8 14H32L34 34H6ZM14 18V11A6 6 0 0 1 26 11V18"
            Category.JEANS -> "M11 5H29L32 35H23L20 15L17 35H8ZM11 10H29M20 10V15"
            Category.HATS -> "M6 23Q6 9 20 9Q32 10 32 23L37 28H20L6 25ZM6 23H32M20 9Q14 13 14 23"
            Category.ACCESSORIES -> "M3 15H16L18 17H22L24 15H37L35 23Q27 30 22 19H18Q13 30 5 23Z"
            Category.DRESSES -> "M14 5Q20 12 26 5L24 17L33 34H7L16 17ZM16 17H24"
            else -> "M14 6Q20 14 26 6L37 12L33 20L28 17V34H12V17L7 20L3 12Z"
        }
        val path = PathParser().parsePathString(outline).toPath()
        val stroke = Stroke(width = 1.35f, cap = StrokeCap.Round, join = StrokeJoin.Round)
        onDrawBehind {
            withTransform({
                translate((size.width - 40 * unit) / 2, (size.height - 40 * unit) / 2)
                scale(unit, unit, Offset.Zero)
            }) { drawPath(path, ink, style = stroke) }
        }
    })
}
