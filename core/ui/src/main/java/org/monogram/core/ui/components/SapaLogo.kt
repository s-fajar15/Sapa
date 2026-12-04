package org.monogram.core.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.scale
import androidx.compose.ui.graphics.vector.PathParser
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import org.monogram.core.ui.theme.SapaInk
import org.monogram.core.ui.theme.SapaLime

/** The Sapa mark: an ink "S" inside a lime bubble whose bottom-start corner is sharp. */
@Composable
fun SapaLogo(size: Dp = 72.dp, modifier: Modifier = Modifier) {
    val bubble = remember {
        PathParser()
            .parsePathString("M20 2h24a18 18 0 0 1 18 18v24a18 18 0 0 1-18 18H8a6 6 0 0 1-6-6V20A18 18 0 0 1 20 2Z")
            .toPath()
    }
    val glyph = remember {
        PathParser()
            .parsePathString("M43 21C43 15 38 12 32 12c-6.5 0-11 3-11 8.5 0 5.5 5 7 11.5 9S44 34 44 42c0 6-5.5 10-12.5 10C25 52 20 48.5 20 43.5")
            .toPath()
    }
    Canvas(modifier = modifier.size(size)) {
        val factor = this.size.minDimension / 64f
        scale(factor, factor, Offset.Zero) {
            drawPath(bubble, SapaLime)
            drawPath(glyph, SapaInk, style = Stroke(width = 8f, cap = StrokeCap.Round, join = StrokeJoin.Round))
        }
    }
}
