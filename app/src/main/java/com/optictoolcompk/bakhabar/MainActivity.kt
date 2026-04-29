package com.optictoolcompk.bakhabar

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.optictoolcompk.bakhabar.practice.HomeScreenPractice
import com.optictoolcompk.bakhabar.ui.theme.BakhabarTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BakhabarTheme {
                HomeScreenPractice()
            }
        }
    }
}

