package com.pricefinder.app.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.withTransform
import androidx.compose.ui.graphics.vector.PathParser
import com.pricefinder.app.model.Category
import com.pricefinder.app.ui.theme.PF

/** Original vector illustrations double as offline placeholders. */
@Composable
fun CategoryArt(category: Category, modifier: Modifier = Modifier) {
    val colors = PF.colors
    Box(modifier.drawWithCache {
        val unit = minOf(size.width / 120f, size.height / 80f)
        val ink = colors.ink
        val blue = colors.accent
        val paper = colors.surface2
        val silver = colors.ink3
        val layers = mutableListOf<Triple<androidx.compose.ui.graphics.Path, Color, Float>>()
        fun shape(path: String, color: Color, stroke: Float = 0f) {
            layers.add(Triple(PathParser().parsePathString(path).toPath(), color, stroke))
        }
        when (category) {
            Category.SNEAKERS, Category.BOOTS -> {
                shape("M9 53L14 28Q20 23 25 31Q36 39 50 18L58 15L72 32L90 40Q111 40 113 52L111 58L10 63Z", ink)
                shape("M13 38L35 44L51 30L60 37L35 53L13 46Z", blue)
                shape("M9 54Q68 56 113 48L113 56Q105 64 11 63Z", silver)
                shape("M10 55Q65 59 112 50M55 24L48 30M61 29L54 35M67 34L60 40M74 38L67 44", paper, 3f)
                shape("M14 57L38 58", blue, 3f)
            }
            Category.WATCHES -> {
                shape("M47 3H73L76 27V54L72 77H48L44 54V27Z", ink)
                shape("M49 3H71L73 22H47ZM47 57H73L71 77H49Z", silver)
                shape("M42 18H78L81 28H86V40H81V59H39V22Z", ink)
                shape("M60 17A23 23 0 1 0 60 63A23 23 0 1 0 60 17", silver)
                shape("M60 20A20 20 0 1 0 60 60A20 20 0 1 0 60 20", blue)
                shape("M60 22V26M60 54V58M42 40H46M74 40H78M50 32L60 40L73 30", colors.onAccent, 2.5f)
            }
            Category.CHAINS, Category.JEWELLERY -> {
                for (i in -6..6) {
                    val x = 60 + i * 6
                    val y = 51 - i * i * 1.18f
                    shape("M$x $y m-4 0a4 5 0 1 0 8 0a4 5 0 1 0 -8 0", if (i%2==0) ink else silver, 2.6f)
                }
                shape("M60 49L73 61L60 76L47 61Z", blue)
                shape("M52 61H68M60 54L56 61L60 71L64 61Z", colors.onAccent, 1.4f)
            }
            Category.BAGS -> {
                shape("M45 35V21A15 15 0 1 1 75 21V35", ink, 5f)
                shape("M29 25H91L99 70H21Z", blue)
                shape("M29 25H91L80 45H40Z", ink)
                shape("M55 40H65V51H55Z", paper)
            }
            Category.JEANS -> {
                shape("M37 5H83L92 74H66L60 31L54 74H28Z", blue)
                shape("M37 13H83M60 14V25M37 25L47 14M83 25L73 14", paper, 2f)
            }
            Category.HATS -> {
                shape("M25 49Q26 10 61 10Q91 11 93 49L113 59Q99 68 65 56L25 53Z", blue)
                shape("M26 48L92 46M61 11Q43 17 45 46", ink, 3f)
            }
            Category.ACCESSORIES -> {
                shape("M9 22L52 25L60 29L68 25L111 22L107 45Q84 73 67 40L60 36L53 40Q36 73 13 45Z", ink)
                shape("M20 32H42M76 32H98", blue, 4f)
            }
            else -> {
                shape("M46 7Q60 17 74 7L94 17L112 58L95 65L82 39L85 73H35L38 39L25 65L8 58L26 17Z", blue)
                shape("M46 7Q60 24 74 7M35 68H85M12 53L28 60M92 60L108 53", ink, 5f)
                shape("M38 39L34 22M82 39L86 22M47 49L42 60H78L73 49Z", colors.onAccent.copy(alpha=.6f), 1.6f)
            }
        }
        onDrawBehind {
            withTransform({
                translate((size.width - 120 * unit)/2, (size.height - 80 * unit)/2)
                scale(unit, unit, Offset.Zero)
            }) {
                layers.forEach { (path, color, width) ->
                    if (width == 0f) drawPath(path, color) else drawPath(path, color, style = Stroke(width))
                }
            }
        }
    })
}
