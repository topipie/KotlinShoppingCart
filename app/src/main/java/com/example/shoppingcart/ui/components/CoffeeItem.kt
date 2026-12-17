package com.example.shoppingcart.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp

@Composable
fun CoffeeItem(
    price: Double,
    coffeeCount: Int,onCoffeeCountChange: (Int) -> Unit
) {

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(text = "Kahvi %.2f €".format(price))
        Text(text = "Määrä: $coffeeCount")
        Button(onClick = {
            onCoffeeCountChange(coffeeCount+1)
        }) {
            Text (text = "+")
        }
        Button(onClick = {
            onCoffeeCountChange(coffeeCount-1)
        },
            enabled = coffeeCount > 0
        ) {
            Text (text = "-")
        }
    }
}