package com.example.front.presentation.view.homeScreen.common

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.front.R
import com.example.front.ui.theme.HeroContentText
import com.example.front.ui.theme.ManropeText
import com.example.front.ui.theme.PastelPink

@Composable
fun HeroBanner() {
    Box(
    ){
        Image(
            painter = painterResource(R.drawable.lastochka),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .width(387.dp)
                .height(320.dp)
                .clipToBounds()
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
            modifier = Modifier.padding(
                start = 24.dp,
                top = 62.dp
            )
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
                style = HeroContentText,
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