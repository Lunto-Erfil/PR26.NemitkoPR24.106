package com.example.pr26nemitkopr24106

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.pr26nemitkopr24106.navigation.AppNavigation
import com.example.pr26nemitkopr24106.ui.theme.OechTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            OechTheme {
                AppNavigation()
            }
        }
    }
}
