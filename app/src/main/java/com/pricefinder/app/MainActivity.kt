package com.pricefinder.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import android.app.Application
import coil.ImageLoaderFactory
import coil.ImageLoader
import com.pricefinder.app.ui.PriceFinderApp
import com.pricefinder.app.ui.theme.PriceFinderTheme
import okhttp3.OkHttpClient

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            PriceFinderTheme {
                PriceFinderApp()
            }
        }
    }
}

class PriceFinderApplication : Application(), ImageLoaderFactory {
    override fun newImageLoader(): ImageLoader =
        ImageLoader.Builder(this)
            .okHttpClient {
                OkHttpClient.Builder()
                    .callTimeout(12, java.util.concurrent.TimeUnit.SECONDS)
                    .addInterceptor { chain ->
                        chain.proceed(
                            chain.request().newBuilder()
                                .header("User-Agent", "PriceFinder/1.0 (Android sample app)")
                                .build()
                        )
                    }
                    .build()
            }
            .crossfade(false)
            .build()
}
