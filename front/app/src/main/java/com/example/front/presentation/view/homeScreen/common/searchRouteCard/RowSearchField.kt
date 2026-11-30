package com.example.front.presentation.view.homeScreen.common.searchRouteCard

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.front.ui.theme.FieldCaptionText
import com.example.front.ui.theme.FieldStackText

@Composable
fun RowSearchField(
    fieldCaptionName: String,
    fieldRouteDotName: String,
    isFrom: Boolean
) {
    val baseCircleModifier = Modifier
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

    val toCircleModifier = baseCircleModifier
        .background(
            color = MaterialTheme.colorScheme.primary,
            shape = CircleShape
        )
    Box{
        Row{
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        start = 38.dp,
                        top = 12.dp,
                        end = 54.dp,
                        bottom = 10.dp
                    )
            ) {
                Text(
                    fieldCaptionName,
                    style = FieldCaptionText,
                    color = MaterialTheme.colorScheme.onSecondary,
                    modifier = Modifier.padding(bottom = 2.dp)
                )
                Text(
                    fieldRouteDotName,
                    style = FieldStackText,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(2.dp)
                )
            }
        }
        Box(if (isFrom) baseCircleModifier else toCircleModifier)
    }
}