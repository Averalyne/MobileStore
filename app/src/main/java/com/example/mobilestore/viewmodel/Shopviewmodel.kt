package com.example.mobilestore.viewmodel

import androidx.lifecycle.ViewModel
import androidx.compose.runtime.mutableStateMapOf
import com.example.mobilestore.data.ShopItem

class ShopViewModel : ViewModel() {
    private val _cart = mutableStateMapOf<Int, Int>()
    val cart: Map<Int, Int> get() = _cart

    fun addToCart(item: ShopItem) {
        _cart[item.id] = (_cart[item.id] ?: 0) + 1
    }

    fun removeFromCart(item: ShopItem) {
        val current = _cart[item.id] ?: return
        if (current <= 1) _cart.remove(item.id)
        else _cart[item.id] = current - 1
    }

    fun getQuantity(item: ShopItem): Int = _cart[item.id] ?: 0

    fun cartTotal(items: List<ShopItem>): Double {
        return items.sumOf { item -> item.price * (_cart[item.id] ?: 0) }
    }

    fun cartItemCount(): Int = _cart.values.sum()

    fun clearCart() = _cart.clear()
}