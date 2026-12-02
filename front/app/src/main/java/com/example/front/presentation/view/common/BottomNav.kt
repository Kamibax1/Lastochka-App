package com.example.front.presentation.view.common

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.front.ui.theme.*
import com.example.front.R

@ThemePreviews
@Composable
fun pr(){
    LastochkaTheme {
        BottomBar(
            current = "home",
            onSelect = {}
        )
    }
}

data class BottomNavItem(
    val route: String,
    val label: String,
    val icon: Painter
)

@Composable
fun BottomBar(current: String, onSelect: (String) -> Unit) {
    val items = listOf(
        BottomNavItem(
            route = "home",
            label = "Главная",
            icon = painterResource(id = R.drawable.ic_home)
        ),
        BottomNavItem(
            route = "search",
            label = "Купить",
            icon = painterResource(id = R.drawable.ic_ticket)
        ),
        BottomNavItem(
            route = "profile",
            label = "Профиль",
            icon = painterResource(id = R.drawable.ic_user)
        )
    )
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surface)
    ) {
        HorizontalDivider(color = MaterialTheme.appColors.line)
        Row(
            Modifier.fillMaxWidth().navigationBarsPadding().height(84.dp).padding(horizontal = 24.dp),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            items.forEach { (key, label, icon) ->
                val active = current == key
                val tint = if (active) MaterialTheme.appColors.accent else MaterialTheme.appColors.muted
                Column(
                    Modifier.width(96.dp).heightIn(min = 64.dp).clickable { onSelect(key) }.padding(vertical = 6.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(4.dp, Alignment.CenterVertically),
                ) {
                    Box(
                        Modifier.size(width = 44.dp, height = 36.dp)
                            .background(if (active) RedTint10 else Color.Transparent, RoundedCornerShape(12.dp)),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            painter = icon,
                            contentDescription = null,
                            modifier = Modifier.size(22.dp),
                            tint = tint
                        )
                    }
                    Text(label, style = MaterialTheme.typography.labelMedium, color = tint)
                }
            }
        }
    }
}
