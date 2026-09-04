package com.pricefinder.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.pricefinder.app.ui.PriceFinderApp
import com.pricefinder.app.ui.theme.PriceFinderTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        setContent {
            PriceFinderTheme {
                PriceFinderApp()
            }
        }
    }
}
