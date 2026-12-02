package com.example.front.presentation.view.homeScreen.common

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.BiasAlignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import com.example.front.R
import com.example.front.ui.theme.*

@Composable
fun HeroBanner() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(320.dp)
            .clip(RoundedCornerShape(bottomStart = 34.dp, bottomEnd = 34.dp))
            .background(HeroBg)
    ){
        Image(
            painter = painterResource(R.drawable.lastochka),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            alignment = BiasAlignment(horizontalBias = 0.24f, verticalBias = 0f),
            modifier = Modifier
                .matchParentSize()
                .drawWithContent {
                    drawContent()
                    drawRect(
                        brush = Brush.verticalGradient(
                            0.0f to Color.Transparent,
                            0.5f to Color.Transparent,
                            1.0f to Color(0x9E08080A)
                        )
                    )
                    drawRect(
                        brush = Brush.horizontalGradient(
                            0.0f to Color(0xD1080C13),
                            0.75f to Color(0x4D080C13),
                            1.0f to Color(0x4D080C13)
                        )
                    )
                }
        )
        Column(
            Modifier
                .matchParentSize()
                .padding(
                    start = 28.dp,
                    end = 28.dp,
                    bottom = 80.dp
                ),
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                "МЕЖДУ СТОЛИЦАМИ",
                style = ManropeText,
                color = PastelPink,
                fontSize = 10.sp,
                letterSpacing = 1.5.sp
            )
            Text(
                "Ближе,\nчем кажется",
                fontFamily = Unbounded,
                fontSize = 35.sp,
                letterSpacing = (-1).sp,
                lineHeight = 1.18.em,
                fontWeight = FontWeight(700),
                color = Color.White,
                modifier = Modifier.padding(vertical = 10.dp)
            )
            Text(
                "Комфортные поездки каждый день",
                style = ManropeText,
                fontSize = 13.sp,
                modifier = Modifier.alpha(0.8f)
            )
        }
    }
}