package com.example.mobilestore.data

import androidx.annotation.DrawableRes
import com.example.mobilestore.R

data class ShopItem(
    val id: Int,
    val name: String,
    val description: String,
    val price: Double,
    val category: String,
    @DrawableRes val imageRes: Int,
    val badge: String = ""
)

val sampleItems = listOf(
    ShopItem(1,  "Nike Air Max 90",  "Classic running shoe",      99.99,  "Shoes",       R.drawable.shoe1,   "New"),
    ShopItem(2,  "Air Max Pre-Day",  "Heritage Nike runner",      137.50, "Shoes",       R.drawable.shoe2,   ""),
    ShopItem(3,  "Creter Impact",    "Lifestyle sneaker",         99.58,  "Shoes",       R.drawable.shoe3,   "Sale"),
    ShopItem(4,  "Sport Hoodie",     "Warm & breathable",         59.99,  "Clothing",    R.drawable.hoodie,  ""),
    ShopItem(5,  "Running Shorts",   "Lightweight performance",   34.99,  "Clothing",    R.drawable.shorts,  ""),
    ShopItem(6,  "Water Bottle",     "1L insulated stainless",    24.99,  "Accessories", R.drawable.bottle,  ""),
    ShopItem(7,  "Gym Bag",          "Large capacity duffel",     49.99,  "Accessories", R.drawable.bag,     "New"),
    ShopItem(8,  "Wireless Earbuds", "Sport fit, sweat-proof",    79.99,  "Electronics", R.drawable.earbuds, ""),
    ShopItem(9,  "Smartwatch",       "Fitness & health tracking", 199.99, "Electronics", R.drawable.watch,   "New"),
    ShopItem(10, "Yoga Mat",         "Non-slip, 6mm thick",       39.99,  "Fitness",     R.drawable.yogamat, ""),
)