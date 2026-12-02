package com.example.front.presentation.view.homeScreen.common.searchRouteCard

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.front.R
import com.example.front.ui.theme.*

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun SearchRouteCard(
    notice: String
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(
                elevation = 18.dp,
                shape = RoundedCornerShape(24.dp),
                spotColor = Color(0x1A1F1417))
            .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.95f), RoundedCornerShape(24.dp))
            .border(1.dp, MaterialTheme.appColors.line, RoundedCornerShape(24.dp))
            .padding(14.dp)
    ) {
        Box{
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        color = MaterialTheme.appColors.soft,
                        shape = RoundedCornerShape(16.dp)
                    ),
            ) {
                StationDropdown(
                    label = "Откуда",
                    value = "Санкт-Петербург",
                    stations = emptyList(),
                    isFrom = true,
                    onChange = {}
                )
                StationDropdown(
                    label = "Куда",
                    value = "Москва",
                    stations = emptyList(),
                    isFrom = false,
                    onChange = {}
                )
            }
            Canvas(
                modifier = Modifier
                    .offset(
                        x = 19.dp,
                        y = 40.dp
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

            Box(
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .padding(end = 8.dp)
                    .size(44.dp)
                    .border(1.dp, MaterialTheme.appColors.line, CircleShape)
                    .background(
                        color = MaterialTheme.colorScheme.surface,
                        shape = CircleShape
                    )
                    .clickable(onClick = {}),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_swap),
                    contentDescription = null,
                    modifier = Modifier.size(20.dp),
                    tint = MaterialTheme.appColors.accent
                )
            }
        }
        Spacer(Modifier.height(8.dp))
        DateField(
            dateIso = "2026-12-02",
            onChange = {}
        )
        if (notice.isNotEmpty()) {
            Spacer(Modifier.height(12.dp))
            Text(notice, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.appColors.accent)
        }
        Spacer(Modifier.height(8.dp))
        val enabled = true
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 52.dp)
                .then(if (enabled) Modifier.shadow(10.dp, shape = RoundedCornerShape(16.dp), spotColor = RedShadowSoft) else Modifier)
                .background(if (enabled) Red else ButtonDisabledBg, shape = RoundedCornerShape(16.dp))
                .clickable(enabled = enabled, onClick = {})
                .padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_search),
                contentDescription = null,
                modifier = Modifier.size(20.dp),
                tint = Color.White
            )
            Text(
                "Найти билеты",
                style = MaterialTheme.typography.labelLarge,
                color = Color.White
            )
        }
    }
}
