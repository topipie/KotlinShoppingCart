package com.example.shoppingcart.model

class ShoppingCartModel {

    val coffeePrice = 5.0
    val milkPrice = 1.5

    fun validateCount(count: Int): Int {
        return count.coerceAtLeast(0)
    }

    fun calculateSubTotal (
        coffeeCount:Int,
        milkCount:Int,
    ): Double {
        return coffeeCount * coffeePrice + milkCount * milkPrice
    }

    fun getDeliveryPrice(option: String): Double {
        return when (option) {
            "Nouto" -> 0.0
            "Toimitus" -> 4.9
            "Pikatoimitus" -> 9.9
            else -> 0.0
        }
    }

    fun calculateTotal(
        coffeeCount: Int,
        milkCount: Int,
        deliveryOption: String
    ): Double {
        return calculateSubTotal(
            coffeeCount,
            milkCount
        ) + getDeliveryPrice(deliveryOption)
    }
}