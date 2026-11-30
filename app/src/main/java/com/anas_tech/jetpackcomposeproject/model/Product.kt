package com.anas_tech.jetpackcomposeproject.model

data class Product(
    val itemIndex: Int,
    val image: Int,
    val discountText: String,
    val title: String,
    val brand: String,
    val oldPrice: Double,
    var newPrice: Double,
    val count: Int,
    var countSelected: Int,
    var isFavorite: Boolean = false
) {

    constructor(image: Int, title: String) : this(
        image = image,
        discountText = "",
        title = title,
        brand = "",
        oldPrice = 0.0,
        newPrice = 0.0,
        count = 0,
        countSelected = 0,
        isFavorite = false,
        itemIndex = 0,

    )
}
