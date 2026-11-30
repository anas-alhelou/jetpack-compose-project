package com.anas_tech.jetpackcomposeproject.screens.tabs

import androidx.compose.foundation.Image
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
import androidx.compose.material3.CardDefaults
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.anas_tech.jetpackcomposeproject.model.Product
import com.anas_tech.jetpackcomposeproject.model.ProductDB
import com.anas_tech.jetpackcomposeproject.ui.theme.Poppins

@Composable
fun FavoriteScreen(
    contentPadding: PaddingValues
)
{

    val favorites = remember {
        mutableStateListOf<Product>().apply {
            addAll(ProductDB.allProducts.filter { it.isFavorite })
        }
    }

    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = Modifier
            .fillMaxSize()
            .padding(contentPadding),
        contentPadding = PaddingValues(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    )
    {
        itemsIndexed(favorites) { index, product ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(4.dp),
                colors = CardDefaults.cardColors(Color.White)
            )
            {
                Column(Modifier.fillMaxWidth()) {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(128.dp),
                        shape = RoundedCornerShape(4.dp)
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
                                Box(Modifier.weight(1f))
                                Card(
                                    modifier = Modifier.size(32.dp),
                                    colors = CardDefaults.cardColors(Color.White),
                                    shape = RoundedCornerShape(16.dp)
                                )
                                {
                                    Box(
                                        modifier = Modifier.fillMaxSize(),
                                        contentAlignment = Alignment.Center
                                    )
                                    {
                                        IconButton(
                                            onClick = {
                                                    product.isFavorite = !product.isFavorite
                                                    favorites.remove(product)
                                            }
                                        ) {
                                            Icon(
                                                imageVector = if (product.isFavorite)
                                                    Icons.Default.Favorite
                                                else
                                                    Icons.Default.FavoriteBorder,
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
                    Box(Modifier.height(6.dp))
                    Text(
                        text = product.brand,
                        fontSize = 12.sp,
                        fontFamily = Poppins,
                        modifier = Modifier.padding(start = 12.dp, end = 12.dp),
                        color = Color.Black,
                        fontWeight = FontWeight.W500
                    )
                    Box(Modifier.height(6.dp))
                    Row(
                        modifier = Modifier
                            .fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    )
                    {
                        Box(Modifier.width(12.dp))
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
                        Box(Modifier.width(12.dp))

                    }
                    Box(Modifier.height(10.dp))

                }
            }
        }
    }
}
