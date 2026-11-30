package com.example.front.presentation.view.homeScreen.common.searchRouteCard

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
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
import androidx.compose.ui.unit.sp
import com.example.front.R
import com.example.front.ui.theme.*

@Composable
fun SearchRouteCard() {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface,
            contentColor = MaterialTheme.colorScheme.onSurface
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp)
        ) {
            Box{
                Column {
                    RowSearchField(
                        fieldCaptionName = "Откуда",
                        fieldRouteDotName = "Санкт-Петербург",
                        isFrom = true
                    )
                    RowSearchField(
                        fieldCaptionName = "Куда",
                        fieldRouteDotName = "Москва",
                        isFrom = false
                    )
                }
                Box(
                    modifier = Modifier
                        .offset(
                            x = 15.dp,
                            y = 25.dp
                        )
                        .size(9.dp)
                        .border(
                            width = 2.dp,
                            color = MaterialTheme.colorScheme.primary,
                            shape = CircleShape
                        )
                )
                Canvas(
                    modifier = Modifier
                        .offset(
                            x = 19.dp,
                            y = 35.dp
                        )
                        .width(1.dp)
                        .height(50.dp)
                ) {
                    drawLine(
                        color = Red.copy(alpha = 0.45f),
                        start = Offset(x = size.width / 2f, y = 0f),
                        end = Offset(x = size.width / 2f, y = size.height),
                        strokeWidth = 1.dp.toPx(),
                        pathEffect = PathEffect.dashPathEffect(
                            intervals = floatArrayOf(4.dp.toPx(), 4.dp.toPx()),
                            phase = 0f
                        )
                    )
                }
                IconButton(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .offset(
                            x = (-8).dp,
                            y = 40.dp
                        )
                        .size(38.dp)
                        .background(
                            color = MaterialTheme.colorScheme.secondary,
                            shape = CircleShape
                        )
                        .border(
                            width = 1.dp,
                            color = MaterialTheme.colorScheme.outline,
                            shape = CircleShape
                        )
                        .clip(CircleShape)
                    ,
                    onClick = {}
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_swap),
                        contentDescription = null,
                        modifier = Modifier.size(19.dp),
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
            }
            HorizontalDivider(
                thickness = 1.dp,
                color = MaterialTheme.colorScheme.outline
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        start = 14.dp,
                        top = 18.dp,
                        end = 14.dp,
                        bottom = 18.dp
                    ),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_calendary),
                    contentDescription = null,
                    modifier = Modifier.size(19.dp),
                    tint = MaterialTheme.colorScheme.primary
                )
                Column {
                    Text(
                        "Дата поездки",
                        style = FieldCaptionText,
                        color = MaterialTheme.colorScheme.onSecondary
                    )
                    Text(
                        "24 декабря, среда",
                        style = DateInputText,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
            Button(
                shape = RoundedCornerShape(14.dp),
                contentPadding = PaddingValues(
                    horizontal = 14.dp,
                    vertical = 0.dp
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                ,
                onClick = {}
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(9.dp)
                ){
                    Icon(
                        painter = painterResource(R.drawable.ic_search),
                        contentDescription = null,
                        modifier = Modifier.size(19.dp)
                    )
                    Text(
                        stringResource(id = R.string.search_tickets),
                        style = ManropeText,
                        fontSize = 14.sp
                    )
                }
            }
        }
    }
}