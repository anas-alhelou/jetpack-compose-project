package com.anas_tech.jetpackcomposeproject.screens.tabs

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.anas_tech.jetpackcomposeproject.R
import com.anas_tech.jetpackcomposeproject.model.Product
import com.anas_tech.jetpackcomposeproject.model.ProductDB
import com.anas_tech.jetpackcomposeproject.ui.theme.Poppins

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    contentPadding: PaddingValues,
    navController: NavController,
) {

    var products = ProductDB.allProducts
    var favorite = ProductDB.favoriteProducts

    val context = LocalContext.current

    var bool = null
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(contentPadding)
    )
    {
        Box(Modifier.height(18.dp))

        Image(
            painter = painterResource(R.drawable.home_img1),
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .height(166.dp)
                .background(Color.Red),
            contentScale = ContentScale.Crop
        )

        Box(Modifier.height(25.dp))

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        )
        {
            itemsIndexed(products) { index, product ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable(onClick = {
                            navController.navigate("product_details")
                            ProductDB.productDetails = product
                        }),
                    shape = RoundedCornerShape(4.dp),
                    colors = CardDefaults.cardColors(Color.White)
                )
                {
                    Column(Modifier.fillMaxWidth()) {
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(128.dp),
                            shape = RoundedCornerShape(4.dp),

                        ) {
                            Box(Modifier.fillMaxSize()) {
                                Image(
                                    painter = painterResource(product.image),
                                    contentDescription = null,
                                    modifier = Modifier.fillMaxSize(),
                                    contentScale = ContentScale.Crop
                                )

                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 8.dp, vertical = 8.dp),
                                    verticalAlignment = Alignment.Top
                                ) {
                                    Card(
                                        modifier = Modifier
                                            .width(36.dp)
                                            .height(20.dp),
                                        colors = CardDefaults.cardColors(Color(0xFFCE2621))
                                    ) {
                                        Box(
                                            modifier = Modifier.fillMaxSize(),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Text(
                                                text = product.discountText,
                                                fontSize = 12.sp,
                                                fontFamily = Poppins,
                                                color = Color.White,
                                                fontWeight = FontWeight.W400
                                            )
                                        }
                                    }

                                    Box(Modifier.weight(1f))

                                    Card(
                                        modifier = Modifier.size(32.dp),
                                        colors = CardDefaults.cardColors(Color.White),
                                        shape = RoundedCornerShape(16.dp)
                                    ) {
                                        Box(
                                            modifier = Modifier.fillMaxSize(),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            IconButton(
                                                onClick = {
                                                    val updatedProduct = product.copy(
                                                        isFavorite = !product.isFavorite
                                                    )
                                                    products[index] = updatedProduct

                                                    if (updatedProduct.isFavorite) {
                                                        favorite.add(updatedProduct)
                                                    } else {
                                                        favorite.removeIf { it.title == updatedProduct.title }
                                                    }
                                                }
                                            ) {
                                                Icon(
                                                    imageVector =
                                                        if (product.isFavorite) {
                                                            Icons.Default.Favorite
                                                        } else {
                                                            Icons.Default.FavoriteBorder
                                                        },
                                                    contentDescription = null,
                                                    tint = if (product.isFavorite)
                                                        Color.Red
                                                    else
                                                        Color(0xFF464447),
                                                    modifier = Modifier.size(18.dp)
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        Box(Modifier.height(12.dp))

                        Text(
                            text = product.title,
                            fontSize = 12.sp,
                            fontFamily = Poppins,
                            modifier = Modifier.padding(start = 12.dp, end = 12.dp),
                            color = Color.Black,
                            fontWeight = FontWeight.W400,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )

                        Text(
                            text = product.brand,
                            fontSize = 12.sp,
                            fontFamily = Poppins,
                            modifier = Modifier.padding(start = 12.dp, end = 12.dp),
                            color = Color.Black,
                            fontWeight = FontWeight.W500
                        )

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(
                                    top = 4.dp,
                                    start = 12.dp,
                                    end = 12.dp,
                                    bottom = 12.dp
                                ),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "$${product.oldPrice.toInt()}",
                                fontSize = 12.sp,
                                fontFamily = Poppins,
                                color = Color(0xFF818181),
                                fontWeight = FontWeight.W400,
                                textDecoration = TextDecoration.LineThrough
                            )

                            Box(Modifier.width(4.dp))

                            Text(
                                text = "$${product.newPrice.toInt()}",
                                fontSize = 14.sp,
                                fontFamily = Poppins,
                                color = Color(0xFFAD2629),
                                fontWeight = FontWeight.W600
                            )

                            Box(Modifier.weight(1f))

                            Text(
                                text = "${product.count} sold",
                                fontSize = 12.sp,
                                fontFamily = Poppins,
                                color = Color(0xFFBEBEBE),
                                fontWeight = FontWeight.W600
                            )
                        }
                    }
                }
            }
        }
    }
}
