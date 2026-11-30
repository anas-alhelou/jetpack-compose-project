package com.anas_tech.jetpackcomposeproject.model

import androidx.compose.runtime.mutableStateListOf
import com.anas_tech.jetpackcomposeproject.R

object ProductDB {
    val allProducts = mutableStateListOf(
        Product(
            itemIndex = 0,
            image = R.drawable.home_img_cat1,
            discountText = "%20",
            title = "Device Laser Hair Removal",
            brand = "Qmele",
            oldPrice = 20.0,
            newPrice = 18.0,
            count = 70,
            isFavorite = false,
            countSelected = 0
        ),
        Product(
            itemIndex = 1,
            image = R.drawable.home_img_cat2,
            discountText = "%33",
            title = "Device Laser Hair Removal",
            brand = "Qmele",
            oldPrice = 15.0,
            newPrice = 10.0,
            count = 50,
            isFavorite = false,
            countSelected = 0
        ),
        Product(
            itemIndex = 2,
            image = R.drawable.home_img_cat3,
            discountText = "%50",
            title = "Cherry Darling",
            brand = "Makeup",
            oldPrice = 30.0,
            newPrice = 15.0,
            count = 25,
            isFavorite = false,
            countSelected = 0
        ),
        Product(
            itemIndex = 3,
            image = R.drawable.home_img_cat4,
            discountText = "%33",
            title = "Makeup Brush Set",
            brand = "Beauty",
            oldPrice = 24.0,
            newPrice = 16.0,
            count = 40,
            isFavorite = false,
            countSelected = 0
        )
    )
    var CategoryItems = mutableStateListOf<CategoryItem>()
    val favoriteProducts = mutableStateListOf<Product>()
    val cartProducts = mutableStateListOf<Product>()
    val orders = mutableStateListOf<Product>()
    var productDetails : Product? = null



}
