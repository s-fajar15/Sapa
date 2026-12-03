package org.monogram.core.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import org.monogram.core.ui.R

/**
 * Sapa type: Inter (bundled, SIL OFL 1.1) with tight tracking on headings.
 * To switch to another typeface, replace the files in res/font and keep these names.
 */
val SapaFontFamily = FontFamily(
    Font(R.font.sapa_regular, FontWeight.Normal),
    Font(R.font.sapa_medium, FontWeight.Medium),
    Font(R.font.sapa_semibold, FontWeight.SemiBold),
    Font(R.font.sapa_bold, FontWeight.Bold),
)

val Typography = Typography(
    displaySmall = TextStyle(
        fontFamily = SapaFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 36.sp,
        lineHeight = 42.sp,
        letterSpacing = (-0.03).em,
    ),
    headlineLarge = TextStyle(
        fontFamily = SapaFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 32.sp,
        lineHeight = 38.sp,
        letterSpacing = (-0.03).em,
    ),
    headlineMedium = TextStyle(
        fontFamily = SapaFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 28.sp,
        lineHeight = 34.sp,
        letterSpacing = (-0.025).em,
    ),
    headlineSmall = TextStyle(
        fontFamily = SapaFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 24.sp,
        lineHeight = 30.sp,
        letterSpacing = (-0.02).em,
    ),
    titleLarge = TextStyle(
        fontFamily = SapaFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 22.sp,
        lineHeight = 28.sp,
        letterSpacing = (-0.015).em,
    ),
    titleMedium = TextStyle(
        fontFamily = SapaFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 16.sp,
        lineHeight = 22.sp,
        letterSpacing = (-0.005).em,
    ),
    titleSmall = TextStyle(
        fontFamily = SapaFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp,
        lineHeight = 20.sp,
        letterSpacing = 0.sp,
    ),
    bodyLarge = TextStyle(
        fontFamily = SapaFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.sp,
    ),
    bodyMedium = TextStyle(
        fontFamily = SapaFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 20.sp,
        letterSpacing = 0.sp,
    ),
    bodySmall = TextStyle(
        fontFamily = SapaFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.01.em,
    ),
    labelLarge = TextStyle(
        fontFamily = SapaFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp,
        lineHeight = 20.sp,
        letterSpacing = 0.sp,
    ),
    labelMedium = TextStyle(
        fontFamily = SapaFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.02.em,
    ),
    labelSmall = TextStyle(
        fontFamily = SapaFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 11.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.02.em,
    ),
)

fun TextStyle.scaledToMessageSize(
    sizeSp: Int,
    lineSpacing: Float = 1f,
    letterSpacingEm: Float = 0f,
    defaultSp: Int = 16,
): TextStyle {
    val scale = sizeSp / defaultSp.toFloat()
    val spacing = lineSpacing.coerceIn(0.9f, 1.6f)
    val tracking = letterSpacingEm.coerceIn(0f, 0.12f)
    if (scale == 1f && spacing == 1f && tracking == 0f) return this
    return copy(
        fontSize = fontSize * scale,
        lineHeight = lineHeight * scale * spacing,
        letterSpacing = if (tracking == 0f) letterSpacing else tracking.em,
    )
}
