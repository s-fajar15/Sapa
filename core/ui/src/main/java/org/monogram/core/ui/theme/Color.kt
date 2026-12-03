package org.monogram.core.ui.theme

import androidx.compose.ui.graphics.Color

// Sapa palette.
//
// Dark ("Malam"): near-black blue ground, translucent-looking layers, one lime accent.
// Light ("Langit"): soft sky-blue ground with white layers; outgoing bubbles are ink.
//
// Outgoing bubbles use primaryContainer / onPrimaryContainer (lime in dark, ink in light);
// incoming bubbles use surfaceContainerHigh. secondaryContainer is the lime indicator
// (navigation bar, selected chips) in both modes.

val SapaLime = Color(0xFFD4FF3F)
val SapaInk = Color(0xFF0B1220)

// ---------- Light ----------
val PrimaryLight = Color(0xFF0B1220)
val OnPrimaryLight = Color(0xFFFFFFFF)
val PrimaryContainerLight = Color(0xFF0B1220)
val OnPrimaryContainerLight = Color(0xFFFFFFFF)

val SecondaryLight = Color(0xFF3A4658)
val OnSecondaryLight = Color(0xFFFFFFFF)
val SecondaryContainerLight = Color(0xFFD4FF3F)
val OnSecondaryContainerLight = Color(0xFF0B1220)

val TertiaryLight = Color(0xFF3453C7)
val OnTertiaryLight = Color(0xFFFFFFFF)
val TertiaryContainerLight = Color(0xFFDCE5FF)
val OnTertiaryContainerLight = Color(0xFF0A1B52)

val ErrorLight = Color(0xFFB3261E)
val OnErrorLight = Color(0xFFFFFFFF)
val ErrorContainerLight = Color(0xFFFFDAD6)
val OnErrorContainerLight = Color(0xFF410002)

val SurfaceLight = Color(0xFFDCE6F5)
val OnSurfaceLight = Color(0xFF0B1220)
val OnSurfaceVariantLight = Color(0xFF455064)
val OutlineLight = Color(0xFF6A7589)
val OutlineVariantLight = Color(0xFFBCC8DA)
val InverseSurfaceLight = Color(0xFF0B1220)
val InverseOnSurfaceLight = Color(0xFFEEF2F7)
val InversePrimaryLight = Color(0xFFD4FF3F)
val SurfaceContainerLowestLight = Color(0xFFFFFFFF)
val SurfaceContainerLowLight = Color(0xFFE2EAF6)
val SurfaceContainerLight = Color(0xFFF1F5FB)
val SurfaceContainerHighLight = Color(0xFFFFFFFF)
val SurfaceContainerHighestLight = Color(0xFFF4F7FC)

// ---------- Dark ----------
val PrimaryDark = Color(0xFFD4FF3F)
val OnPrimaryDark = Color(0xFF0B0E12)
val PrimaryContainerDark = Color(0xFFD4FF3F)
val OnPrimaryContainerDark = Color(0xFF0B0E12)

val SecondaryDark = Color(0xFFB7C1CF)
val OnSecondaryDark = Color(0xFF1A222C)
val SecondaryContainerDark = Color(0xFFD4FF3F)
val OnSecondaryContainerDark = Color(0xFF0B0E12)

val TertiaryDark = Color(0xFF9DB8FF)
val OnTertiaryDark = Color(0xFF0F2150)
val TertiaryContainerDark = Color(0xFF243566)
val OnTertiaryContainerDark = Color(0xFFDCE5FF)

val ErrorDark = Color(0xFFFF8A80)
val OnErrorDark = Color(0xFF5C0A05)
val ErrorContainerDark = Color(0xFF7A1E17)
val OnErrorContainerDark = Color(0xFFFFDAD6)

val SurfaceDark = Color(0xFF07090D)
val OnSurfaceDark = Color(0xFFEEF2F7)
val OnSurfaceVariantDark = Color(0xFF98A2B3)
val OutlineDark = Color(0xFF6C7686)
val OutlineVariantDark = Color(0xFF232A33)
val InverseSurfaceDark = Color(0xFFEEF2F7)
val InverseOnSurfaceDark = Color(0xFF0B0E12)
val InversePrimaryDark = Color(0xFF5A7A00)
val SurfaceContainerLowestDark = Color(0xFF04060A)
val SurfaceContainerLowDark = Color(0xFF0D1117)
val SurfaceContainerDark = Color(0xFF111720)
val SurfaceContainerHighDark = Color(0xFF171E27)
val SurfaceContainerHighestDark = Color(0xFF1F2833)
