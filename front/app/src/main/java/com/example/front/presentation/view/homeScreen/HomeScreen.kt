package com.example.front.presentation.view.homeScreen

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import com.example.front.R
import com.example.front.presentation.view.common.BottomNav
import com.example.front.presentation.view.common.HeadBoardWithLogin
import com.example.front.presentation.view.homeScreen.common.HeroBanner
import com.example.front.presentation.view.homeScreen.common.searchRouteCard.SearchRouteCard
import com.example.front.ui.theme.*

@ThemePreviews
@Composable
fun Pr() {
    LastochkaTheme {
        YourTrip()
    }
}

@Composable
fun HomeScreen() {
    Scaffold(
        topBar = {
            HeadBoardWithLogin()
        },

        bottomBar = {
            BottomNav()
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
        ) {
            HeroBanner()

            Box(
                modifier = Modifier
                    .padding(horizontal = 20.dp)
                    .offset(y = (-66).dp)
            ) {
                SearchRouteCard()
            }
        }
    }
}

@Composable
fun YourTrip() {
    Column(
        modifier = Modifier.fillMaxWidth()
    ){
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Bottom
        ){
            Column{
                Text(
                    "ВАША ПОЕЗДКА",
                    style = ManropeText,
                    color = MaterialTheme.colorScheme.primary,
                    fontSize = 10.sp,
                    letterSpacing = 1.5.sp
                )
                Text(
                    "Ближайшие билеты",
                    color = MaterialTheme.colorScheme.onSurface,
                    fontFamily = Manrope,
                    fontSize = 19.sp,
                    lineHeight = 1.25.em
                )
            }
            Text(
                "все",
                modifier = Modifier.clickable {}
            )
        }
    }
}
