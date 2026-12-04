package org.monogram.core.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MotionScheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat
import org.monogram.core.ui.AccentPreset

private val DarkColorScheme = darkColorScheme(
    primary = PrimaryDark,
    onPrimary = OnPrimaryDark,
    primaryContainer = PrimaryContainerDark,
    onPrimaryContainer = OnPrimaryContainerDark,
    secondary = SecondaryDark,
    onSecondary = OnSecondaryDark,
    secondaryContainer = SecondaryContainerDark,
    onSecondaryContainer = OnSecondaryContainerDark,
    tertiary = TertiaryDark,
    onTertiary = OnTertiaryDark,
    tertiaryContainer = TertiaryContainerDark,
    onTertiaryContainer = OnTertiaryContainerDark,
    error = ErrorDark,
    onError = OnErrorDark,
    errorContainer = ErrorContainerDark,
    onErrorContainer = OnErrorContainerDark,
    background = SurfaceDark,
    onBackground = OnSurfaceDark,
    surface = SurfaceDark,
    onSurface = OnSurfaceDark,
    surfaceVariant = SurfaceContainerHighDark,
    onSurfaceVariant = OnSurfaceVariantDark,
    outline = OutlineDark,
    outlineVariant = OutlineVariantDark,
    inverseSurface = InverseSurfaceDark,
    inverseOnSurface = InverseOnSurfaceDark,
    inversePrimary = InversePrimaryDark,
    surfaceContainerLowest = SurfaceContainerLowestDark,
    surfaceContainerLow = SurfaceContainerLowDark,
    surfaceContainer = SurfaceContainerDark,
    surfaceContainerHigh = SurfaceContainerHighDark,
    surfaceContainerHighest = SurfaceContainerHighestDark,
)

private val LightColorScheme = lightColorScheme(
    primary = PrimaryLight,
    onPrimary = OnPrimaryLight,
    primaryContainer = PrimaryContainerLight,
    onPrimaryContainer = OnPrimaryContainerLight,
    secondary = SecondaryLight,
    onSecondary = OnSecondaryLight,
    secondaryContainer = SecondaryContainerLight,
    onSecondaryContainer = OnSecondaryContainerLight,
    tertiary = TertiaryLight,
    onTertiary = OnTertiaryLight,
    tertiaryContainer = TertiaryContainerLight,
    onTertiaryContainer = OnTertiaryContainerLight,
    error = ErrorLight,
    onError = OnErrorLight,
    errorContainer = ErrorContainerLight,
    onErrorContainer = OnErrorContainerLight,
    background = SurfaceLight,
    onBackground = OnSurfaceLight,
    surface = SurfaceLight,
    onSurface = OnSurfaceLight,
    surfaceVariant = SurfaceContainerHighLight,
    onSurfaceVariant = OnSurfaceVariantLight,
    outline = OutlineLight,
    outlineVariant = OutlineVariantLight,
    inverseSurface = InverseSurfaceLight,
    inverseOnSurface = InverseOnSurfaceLight,
    inversePrimary = InversePrimaryLight,
    surfaceContainerLowest = SurfaceContainerLowestLight,
    surfaceContainerLow = SurfaceContainerLowLight,
    surfaceContainer = SurfaceContainerLight,
    surfaceContainerHigh = SurfaceContainerHighLight,
    surfaceContainerHighest = SurfaceContainerHighestLight,
)

// Sapa shape language: every container carries one sharper bottom-start corner,
// the same "bubble tail" used by the logo, avatars and message bubbles.
private val MonogramShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(topStart = 18.dp, topEnd = 18.dp, bottomEnd = 18.dp, bottomStart = 6.dp),
    large = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp, bottomEnd = 24.dp, bottomStart = 8.dp),
    extraLarge = RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp, bottomEnd = 32.dp, bottomStart = 10.dp),
)

/**
 * Sapa theme (Material 3 Expressive base). Dark-first palette with a single lime accent.
 * Motion uses [MotionScheme.expressive] from the installed Material3 artifact.
 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun MonogramTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
    accentPreset: AccentPreset = AccentPreset.Monogram,
    content: @Composable () -> Unit,
) {
    val context = LocalContext.current
    val targetScheme = remember(darkTheme, dynamicColor, accentPreset) {
        when {
            dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
                if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
            }
            darkTheme -> DarkColorScheme.withAccent(accentPreset, dark = true)
            else -> LightColorScheme.withAccent(accentPreset, dark = false)
        }
    }
    val motionScheme = remember { MotionScheme.expressive() }

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            val insets = WindowCompat.getInsetsController(window, view)
            insets.isAppearanceLightStatusBars = !darkTheme
            insets.isAppearanceLightNavigationBars = !darkTheme
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                window.isNavigationBarContrastEnforced = false
            }
        }
    }

    MaterialTheme(
        colorScheme = targetScheme.animated(),
        typography = Typography,
        shapes = MonogramShapes,
        motionScheme = motionScheme,
        content = content,
    )
}

@Composable
private fun animatedColor(target: Color): Color =
    animateColorAsState(targetValue = target, animationSpec = tween(450), label = "themeColor").value

/** Cross-fades every colour over 450 ms when the scheme changes (light/dark, accent). */
@Composable
private fun ColorScheme.animated(): ColorScheme = copy(
    primary = animatedColor(primary),
    onPrimary = animatedColor(onPrimary),
    primaryContainer = animatedColor(primaryContainer),
    onPrimaryContainer = animatedColor(onPrimaryContainer),
    inversePrimary = animatedColor(inversePrimary),
    secondary = animatedColor(secondary),
    onSecondary = animatedColor(onSecondary),
    secondaryContainer = animatedColor(secondaryContainer),
    onSecondaryContainer = animatedColor(onSecondaryContainer),
    tertiary = animatedColor(tertiary),
    onTertiary = animatedColor(onTertiary),
    tertiaryContainer = animatedColor(tertiaryContainer),
    onTertiaryContainer = animatedColor(onTertiaryContainer),
    background = animatedColor(background),
    onBackground = animatedColor(onBackground),
    surface = animatedColor(surface),
    onSurface = animatedColor(onSurface),
    surfaceVariant = animatedColor(surfaceVariant),
    onSurfaceVariant = animatedColor(onSurfaceVariant),
    inverseSurface = animatedColor(inverseSurface),
    inverseOnSurface = animatedColor(inverseOnSurface),
    error = animatedColor(error),
    onError = animatedColor(onError),
    errorContainer = animatedColor(errorContainer),
    onErrorContainer = animatedColor(onErrorContainer),
    outline = animatedColor(outline),
    outlineVariant = animatedColor(outlineVariant),
    surfaceContainerLowest = animatedColor(surfaceContainerLowest),
    surfaceContainerLow = animatedColor(surfaceContainerLow),
    surfaceContainer = animatedColor(surfaceContainer),
    surfaceContainerHigh = animatedColor(surfaceContainerHigh),
    surfaceContainerHighest = animatedColor(surfaceContainerHighest),
)
