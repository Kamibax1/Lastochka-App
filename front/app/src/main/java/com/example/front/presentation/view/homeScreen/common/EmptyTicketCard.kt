package com.example.front.presentation.view.homeScreen.common

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.front.R
import com.example.front.ui.theme.RedTint10
import com.example.front.ui.theme.appColors

@Composable
fun EmptyTicketCard(
    authenticated: Boolean,
    onAction: () -> Unit
) {
    val app = MaterialTheme.appColors
    val shape = RoundedCornerShape(22.dp)
    Column(
        modifier = Modifier.fillMaxWidth()
            .background(MaterialTheme.colorScheme.surface, shape)
            .border(1.dp, app.line, shape)
            .padding(20.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Box(Modifier.size(46.dp).background(RedTint10, RoundedCornerShape(16.dp)), contentAlignment = Alignment.Center) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_ticket),
                    contentDescription = null,
                    modifier = Modifier.size(22.dp),
                    tint = app.accent
                )
            }
            Column {
                Text("Впереди — новые поездки", style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(4.dp))
                Text(
                    text = if (authenticated) "Самое время выбрать маршрут." else "Войдите, чтобы видеть свои билеты.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = app.muted,
                )
            }
        }
        Spacer(Modifier.height(12.dp))
        Row(
            Modifier.heightIn(min = 44.dp).clickable(onClick = onAction),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            Text(
                text = if (authenticated) "Выбрать поездку" else "Войти в профиль",
                style = MaterialTheme.typography.titleSmall,
                color = app.accent,
            )
            Icon(
                painter = painterResource(id = R.drawable.ic_chevron),
                contentDescription = null,
                modifier = Modifier.size(16.dp),
                tint = app.accent
            )
        }
    }
}