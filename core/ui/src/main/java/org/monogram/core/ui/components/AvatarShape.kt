package org.monogram.core.ui.components

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp

/**
 * Sapa avatar: a rounded square whose bottom-start corner is sharp, the same "bubble tail"
 * used by the logo and message bubbles. Radii scale with [size].
 */
fun avatarShape(size: Dp): Shape = RoundedCornerShape(
    topStart = size * 0.34f,
    topEnd = size * 0.34f,
    bottomEnd = size * 0.34f,
    bottomStart = size * 0.11f,
)
