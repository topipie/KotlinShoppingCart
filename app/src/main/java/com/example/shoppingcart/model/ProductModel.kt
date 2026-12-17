package com.example.shoppingcart.model

class ProductModel {
    suspend fun getProducts(): List<Product>{
        //delay(3000)
        return RetrofitClient.api.getProducts()

    }
}