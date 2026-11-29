package com.example.front

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge
import androidx.activity.compose.setContent
import com.example.front.presentation.view.homeScreen.HomeScreen
import com.example.front.ui.theme.LastochkaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        setContent {
            LastochkaTheme { HomeScreen() }
        }
    }
}
