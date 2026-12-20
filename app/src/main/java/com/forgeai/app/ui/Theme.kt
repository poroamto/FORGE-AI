package com.forgeai.app.ui

import androidx.compose.material3.Typography
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.ExperimentalTextApi
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.forgeai.app.R

object ForgeColors {
    val Red = Color(0xFFEC0106)
    val RedDark = Color(0xFFB80012)
    val LightBg = Color(0xFFF7F7F7)
    val LightText = Color(0xFF0F0F10)
    val LightMuted = Color(0xFF8C8C91)
    val Divider = Color(0xFFCFCFD2)
    val DarkCard = Color(0xFF1C1C1E)
    val DarkMuted = Color(0xFF8E8E93)
    val DarkText = Color(0xFFF4F4F4)
}

/** Заголовки: Russo One с курсивом (в макете спортивный широкий курсив). */
val HeadingFont = FontFamily(Font(R.font.russo_one))

/** Основной текст: Rubik (variable font). */
@OptIn(ExperimentalTextApi::class)
val BodyFont = FontFamily(
    Font(R.font.rubik, FontWeight.Normal, variationSettings = FontVariation.Settings(FontVariation.weight(400))),
    Font(R.font.rubik, FontWeight.Medium, variationSettings = FontVariation.Settings(FontVariation.weight(500))),
    Font(R.font.rubik, FontWeight.SemiBold, variationSettings = FontVariation.Settings(FontVariation.weight(600))),
    Font(R.font.rubik, FontWeight.Bold, variationSettings = FontVariation.Settings(FontVariation.weight(700)))
)

fun headingStyle(size: Int, color: Color) = TextStyle(
    fontFamily = HeadingFont,
    fontStyle = FontStyle.Italic,
    fontSize = size.sp,
    color = color
)

val ForgeTypography: Typography = Typography().let { t ->
    t.copy(
        displayLarge = t.displayLarge.copy(fontFamily = BodyFont),
        displayMedium = t.displayMedium.copy(fontFamily = BodyFont),
        displaySmall = t.displaySmall.copy(fontFamily = BodyFont),
        headlineLarge = t.headlineLarge.copy(fontFamily = BodyFont),
        headlineMedium = t.headlineMedium.copy(fontFamily = BodyFont),
        headlineSmall = t.headlineSmall.copy(fontFamily = BodyFont),
        titleLarge = t.titleLarge.copy(fontFamily = BodyFont),
        titleMedium = t.titleMedium.copy(fontFamily = BodyFont),
        titleSmall = t.titleSmall.copy(fontFamily = BodyFont),
        bodyLarge = t.bodyLarge.copy(fontFamily = BodyFont),
        bodyMedium = t.bodyMedium.copy(fontFamily = BodyFont),
        bodySmall = t.bodySmall.copy(fontFamily = BodyFont),
        labelLarge = t.labelLarge.copy(fontFamily = BodyFont),
        labelMedium = t.labelMedium.copy(fontFamily = BodyFont),
        labelSmall = t.labelSmall.copy(fontFamily = BodyFont)
    )
}
