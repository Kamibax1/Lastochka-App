package com.example.front.presentation.view.homeScreen

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.front.presentation.view.common.BottomBar
import com.example.front.presentation.view.common.HeadBoardWithLogin
import com.example.front.presentation.view.homeScreen.common.HeroBanner
import com.example.front.presentation.view.homeScreen.common.searchRouteCard.SearchRouteCard
import com.example.front.ui.theme.*
import com.example.front.R
import com.example.front.presentation.view.homeScreen.common.EmptyTicketCard
import com.example.front.presentation.view.homeScreen.common.PerkCard

@RequiresApi(Build.VERSION_CODES.O)
@ThemePreviews
@Composable
fun Pr() {
    LastochkaTheme {
        HomeScreen {}
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun HomeScreen(
    onToggleTheme: () -> Unit
) {
    var notice by rememberSaveable { mutableStateOf("") }
    val authenticated = false
    val hasTicket = false

    Scaffold(
        topBar = {
            HeadBoardWithLogin(onToggleTheme)
        },
        bottomBar = {
            BottomBar(
                current = "home",
                onSelect = {}
            )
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
                SearchRouteCard(
                    notice
                )
            }
            Column(
                modifier = Modifier
                    .padding(
                        start = 18.dp,
                        end = 18.dp
                    )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth(),
                    verticalAlignment = Alignment.Bottom,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text(
                            text = "Ближайшая поездка",
                            style = MaterialTheme.typography.eyebrow,
                            color = MaterialTheme.appColors.accent
                        )
                        Spacer(Modifier.height(4.dp))
                        Text(
                            "Ваш билет",
                            style = MaterialTheme.typography.headlineSmall
                        )
                    }
                    Box(
                        modifier = Modifier
                            .heightIn(min = 44.dp)
                            .clickable(onClick = {})
                            .padding(horizontal = 8.dp),
                        contentAlignment = Alignment.Center,
                    ) { Text(
                        "Все",
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.appColors.accent
                    ) }
                }
                Spacer(Modifier.height(16.dp))

                if (authenticated && hasTicket) {
//                    TicketCard(
//                        trainId = "732М", departure = "07:18", arrival = "11:02", durationText = "3 ч 44 мин",
//                        from = "Санкт-Петербург", to = "Москва", dateText = "3 декабря",
//                        car = 3, seat = "12C", categoryText = "Стандарт",
//                        modifier = Modifier.clickable { },
//                    )
                } else {
                    EmptyTicketCard(
                        authenticated = authenticated,
                        onAction = { },
                    )
                }
            }

            Column(
                modifier = Modifier
                    .padding(
                        start = 18.dp,
                        end = 18.dp,
                        top = 28.dp,
                        bottom = 24.dp)
            ) {
                Text(
                    "Всё для поездки",
                    style = MaterialTheme.typography.headlineSmall
                )
                Spacer(Modifier.height(16.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    PerkCard(
                        icon = painterResource(id = R.drawable.ic_wifi),
                        title = "Wi-Fi в пути",
                        text = "Оставайтесь на связи",
                        Modifier.weight(1f)
                    )
                    PerkCard(
                        icon = painterResource(id = R.drawable.ic_bolt),
                        title = "Розетки",
                        text = "Заряд для ваших планов",
                        Modifier.weight(1f)
                    )
                }
            }
        }
    }
}
