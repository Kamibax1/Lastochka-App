package com.example.front.ui.theme

import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp
import com.example.front.R

val Unbounded = FontFamily(
    Font(R.font.unbounded_font)
)

val TitleApp = TextStyle(
    fontFamily = Unbounded,
    fontSize = 16.sp,
    fontWeight = FontWeight(700),
    letterSpacing = (-0.5).sp
)
