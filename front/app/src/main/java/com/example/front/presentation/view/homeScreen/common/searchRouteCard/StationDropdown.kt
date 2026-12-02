package com.example.front.presentation.view.homeScreen.common.searchRouteCard

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.front.ui.theme.appColors

@Composable
fun StationDropdown(
    label: String,
    value: String,
    stations: List<String>,
    isFrom: Boolean,
    onChange: (String) -> Unit
) {
    val baseCircleModifier = Modifier
        .offset(
            x = 15.dp,
            y = 30.dp
        )
        .size(9.dp)
        .border(
            width = 2.dp,
            color = MaterialTheme.colorScheme.primary,
            shape = CircleShape
        )

    val toCircleModifier = baseCircleModifier
        .background(
            color = MaterialTheme.colorScheme.primary,
            shape = CircleShape
        )
    var expanded by remember { mutableStateOf(false) }
    Box{
        Row{
            Column(
                Modifier
                    .fillMaxWidth()
                    .clickable { expanded = true }
                    .padding(
                        start = 38.dp,
                        top = 12.dp,
                        end = 54.dp,
                        bottom = 10.dp
                    )
            ) {
                Text(
                    label,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.appColors.muted,
                    modifier = Modifier.padding(bottom = 2.dp)
                )
                Text(
                    value,
                    style = MaterialTheme.typography.titleSmall,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.padding(2.dp)
                )
            }
            DropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false },
                modifier = Modifier.background(MaterialTheme.colorScheme.surface),
            ) {
                stations.forEach { s ->
                    DropdownMenuItem(
                        text = {
                            Text(
                                s,
                                style = MaterialTheme.typography.titleSmall,
                                color = if (s == value) MaterialTheme.appColors.accent else MaterialTheme.colorScheme.onSurface,
                            )
                        },
                        onClick = { onChange(s); expanded = false },
                    )
                }
            }
        }
        Box(if (isFrom) baseCircleModifier else toCircleModifier)
    }
}