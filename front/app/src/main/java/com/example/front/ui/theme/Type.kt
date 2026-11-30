package com.example.front.ui.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import com.example.front.R

val Unbounded = FontFamily(
    Font(R.font.unbounded_font)
)
val Manrope = FontFamily(
    Font(R.font.manrope_font)
)

val TitleApp = TextStyle(
    fontFamily = Unbounded,
    fontSize = 16.sp,
    fontWeight = FontWeight(700),
    letterSpacing = (-0.5).sp
)

val ManropeText = TextStyle(
    fontFamily = Manrope,
    fontWeight = FontWeight(800),
    color = Color.White
)

val HeroContentText = TextStyle(
    fontFamily = Unbounded,
    fontSize = 35.sp,
    letterSpacing = (-1).sp,
    lineHeight = 1.18.em,
    fontWeight = FontWeight(700),
    color = Color.White
)

val FieldCaptionText = TextStyle(
    fontFamily = Manrope,
    fontSize = 10.sp,
    fontWeight = FontWeight(600)
)

val FieldStackText = TextStyle(
    fontSize = 15.sp,
    fontWeight = FontWeight(700)
)

val DateInputText = TextStyle(
    fontFamily = Manrope,
    fontWeight = FontWeight.Bold,
    fontSize = 13.sp
)
