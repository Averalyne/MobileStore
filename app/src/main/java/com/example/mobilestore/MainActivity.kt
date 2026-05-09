package com.example.mobilestore

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.runtime.*
import com.example.mobilestore.ui.theme.CartScreen
import com.example.mobilestore.ui.theme.MobileStoreTheme
import com.example.mobilestore.ui.theme.ShopScreen
import com.example.mobilestore.ui.theme.SplashScreen
import com.example.mobilestore.viewmodel.ShopViewModel

class MainActivity : ComponentActivity() {

    private val viewModel: ShopViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MobileStoreTheme {
                MobileStoreApp(viewModel)
            }
        }
    }
}

@Composable
fun MobileStoreApp(viewModel: ShopViewModel) {
    var currentScreen by remember { mutableStateOf("splash") }

    when (currentScreen) {
        "splash" -> SplashScreen(
            onGetStarted = { currentScreen = "shop" }
        )
        "shop" -> ShopScreen(
            viewModel = viewModel,
            onNavigateToCart = { currentScreen = "cart" }
        )
        "cart" -> CartScreen(
            viewModel = viewModel,
            onNavigateBack = { currentScreen = "shop" }
        )
    }
}