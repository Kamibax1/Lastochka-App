package com.example.front.presentation.view.homeScreen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Hub
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.front.R
import com.example.front.ui.theme.LastochkaPreview
import com.example.front.ui.theme.LastochkaTheme
import com.example.front.ui.theme.ThemePreviews
import com.example.front.ui.theme.TitleApp

@ThemePreviews
@Composable
fun Pr() {
    LastochkaTheme {
        HomeScreen()
    }
}

@Composable
fun HomeScreen() {
    Scaffold(
        topBar = {
            HeadBoard()
        },

        bottomBar = {
            BottomNav()
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(innerPadding)
        ) {
            //Navigation(navController = navController)
        }
    }
}

@Composable
fun HeadBoard() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(24.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            stringResource(id = R.string.app_title),
            color = MaterialTheme.colorScheme.onSurface,
            style = TitleApp
        )
        Button(
            onClick = {}
        ) {
            Text(stringResource(id = R.string.sign_in))
        }
    }
}

@Composable
fun BottomNav() {
//    val items = listOf(
//    )

    NavigationBar(
        tonalElevation = 8.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        NavigationBarItem(
            icon = {
                Icon(
                    Icons.Outlined.Hub,
                    contentDescription = null,
                    modifier = Modifier.size(24.dp)
                )
            },
            label = { Text(" ") },
            selected = false,
            onClick = { },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = Color.White,
                selectedTextColor = Color.White,
                indicatorColor = Color.Transparent
            )
        )
    }
}