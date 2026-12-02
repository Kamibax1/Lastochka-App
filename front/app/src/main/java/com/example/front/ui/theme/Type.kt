package com.example.front.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.PlatformTextStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.front.R

val Manrope = FontFamily(
    Font(R.font.manrope_font)
)

val Unbounded = FontFamily(
    Font(R.font.unbounded_font)
)

val ManropeText = TextStyle(
    fontFamily = Manrope,
    fontWeight = FontWeight(800),
    color = Color.White
)

private fun style(
    size: Int,
    weight: FontWeight,
    line: Int = size,
    tracking: Double = 0.0,
    fontFamily: FontFamily = Manrope
) = TextStyle(
    fontWeight = weight,
    fontSize = size.sp,
    lineHeight = line.sp,
    letterSpacing = tracking.sp,
    platformStyle = PlatformTextStyle(includeFontPadding = false),
    fontFamily = fontFamily
)

val AppTypography = Typography(
    displayLarge = style(45, FontWeight.ExtraBold, line = 45, tracking = -2.5),
    displayMedium = style(36, FontWeight.ExtraBold, line = 40, tracking = -1.5),
    displaySmall = style(34, FontWeight.ExtraBold, line = 37, tracking = -1.5),
    headlineLarge = style(34, FontWeight.ExtraBold, line = 37, tracking = -1.5),
    headlineMedium = style(27, FontWeight.ExtraBold, line = 34, tracking = -1.0),
    headlineSmall = style(24, FontWeight.ExtraBold, line = 32, tracking = -0.8),
    titleLarge = style(20, FontWeight.ExtraBold, line = 28, fontFamily = Unbounded),
    titleMedium = style(16, FontWeight.ExtraBold, line = 24),
    titleSmall = style(14, FontWeight.Bold, line = 20),
    bodyLarge = style(16, FontWeight.Normal, line = 24),
    bodyMedium = style(14, FontWeight.Normal, line = 24),
    bodySmall = style(14, FontWeight.Normal, line = 20),
    labelLarge = style(14, FontWeight.ExtraBold, line = 20),
    labelMedium = style(12, FontWeight.Bold, line = 16),
    labelSmall = style(12, FontWeight.Medium, line = 16)
)

val Typography.eyebrow: TextStyle
    get() = style(12, FontWeight.ExtraBold, line = 16, tracking = 1.6)

val Typography.timeLarge: TextStyle
    get() = style(28, FontWeight.ExtraBold, line = 28, tracking = -1.0)

val Typography.timeMedium: TextStyle
    get() = style(26, FontWeight.ExtraBold, line = 26, tracking = -1.0)

val Typography.timer: TextStyle
    get() = style(26, FontWeight.ExtraBold, line = 32).copy(fontFeatureSettings = "tnum")

val Typography.seatLabel: TextStyle
    get() = style(12, FontWeight.ExtraBold, line = 16)

val Typography.brandLogo: TextStyle
    get() = style(18, FontWeight.ExtraBold, line = 28).copy(fontStyle = FontStyle.Italic)