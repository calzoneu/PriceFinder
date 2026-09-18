package com.pricefinder.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import coil.Coil
import coil.ImageLoader
import com.pricefinder.app.ui.PriceFinderApp
import com.pricefinder.app.ui.theme.PriceFinderTheme
import okhttp3.OkHttpClient

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        Coil.setImageLoader(photoLoader())
        setContent {
            PriceFinderTheme {
                PriceFinderApp()
            }
        }
    }

    private fun photoLoader(): ImageLoader =
        ImageLoader.Builder(this)
            .okHttpClient {
                OkHttpClient.Builder()
                    .addInterceptor { chain ->
                        chain.proceed(
                            chain.request().newBuilder()
                                .header("User-Agent", "PriceFinder/1.0 (Android sample app)")
                                .build()
                        )
                    }
                    .build()
            }
            .crossfade(true)
            .build()
}
