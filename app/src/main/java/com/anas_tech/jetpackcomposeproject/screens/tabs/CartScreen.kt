package com.anas_tech.jetpackcomposeproject.screens.tabs

import android.widget.Toast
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
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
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
import com.anas_tech.jetpackcomposeproject.ui.theme.Poppins
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.anas_tech.jetpackcomposeproject.R
import com.anas_tech.jetpackcomposeproject.model.ProductDB


@Composable
fun CartScreen(contentPadding: PaddingValues, navController: NavController) {

    var subTotal by remember { mutableStateOf(0.0) }
    val context = LocalContext.current

    var products = ProductDB.cartProducts

    Column(
        Modifier
            .fillMaxSize()
            .padding(contentPadding)
    ) {
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentPadding = PaddingValues(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        )
        {
            itemsIndexed(products) { index, product ->
                Card(
                    modifier = Modifier.weight(1f),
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
                                    ) {
                                        Box(
                                            modifier = Modifier.fillMaxSize(),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            IconButton(
                                                onClick = {
                                                    products[index] = product.copy(
                                                        isFavorite = !product.isFavorite
                                                    )
                                                }
                                            ) {
                                                IconButton(onClick = {
                                                    products.remove(product)
                                                }, content = {
                                                    Icon(
                                                        Icons.Default.Close,
                                                        null,
                                                        tint = Color(0xFFAD2629)
                                                    )
                                                })
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        Box(Modifier.height(10.dp))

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

                        Box(Modifier.height(10.dp))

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

                            Button(
                                modifier = Modifier.size(24.dp),
                                onClick = {
                                    if (product.countSelected > 0) {
                                        product.countSelected-= 1
                                        subTotal -= product.newPrice
                                    }
                                },
                                contentPadding = PaddingValues(0.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Color(0xFFd69394)
                                ),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Text(
                                    text = "-",
                                    color = Color.White,
                                    fontSize = 20.sp,
                                )
                            }
                            Box(Modifier.width(6.dp))

                            Text(
                                text = product.countSelected.toString(),
                                fontSize = 14.sp,
                                fontFamily = Poppins,
                                color = Color(0xFFd69394),
                                fontWeight = FontWeight.W600
                            )
                            Box(Modifier.width(6.dp))
                            Button(
                                modifier = Modifier.size(24.dp),
                                onClick = {
                                    product.countSelected += 1
                                    subTotal += product.newPrice
                                },
                                contentPadding = PaddingValues(0.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Color(0xFFAD2629)
                                ),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Text(
                                    text = "+",
                                    color = Color.White,
                                    fontSize = 20.sp,
                                )
                            }
                            Box(Modifier.width(6.dp))

                        }
                        Box(Modifier.height(10.dp))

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
                                text = "Buy now",
                                fontSize = 14.sp,
                                fontFamily = Poppins,
                                color = Color(0xFFAD2629),
                                fontWeight = FontWeight.W500
                            )

                            Box(Modifier.weight(1f))

                            Icon(Icons.Default.Info, null, tint = Color.Black)
                        }


                    }
                }
            }
        }
        Box(Modifier.height(20.dp))

        HorizontalDivider(Modifier.padding(horizontal = 16.dp))
        Box(Modifier.height(12.dp))

        Row(
            Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        ) {
            Text(
                text = "SubTotal",
                fontSize = 12.sp,
                fontFamily = Poppins,
                color = Color.Black,
                fontWeight = FontWeight.W500
            )
            Box(Modifier.weight(1f))
            Text(
                text = subTotal.toString(),
                fontSize = 12.sp,
                fontFamily = Poppins,
                color = Color.Black,
                fontWeight = FontWeight.W600
            )
        }
        Box(Modifier.height(12.dp))

        Button(
            onClick = {
                ProductDB.orders.addAll(ProductDB.cartProducts)
                Toast.makeText(context, "Order placed successfully!", Toast.LENGTH_SHORT).show()

            }, content = {
                Text(
                    "Buy now",
                    fontSize = 16.sp,
                    fontFamily = Poppins,
                    color = Color.White,
                    fontWeight = FontWeight.W500
                )
            }, modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .padding(horizontal = 16.dp),
            shape = RoundedCornerShape(6.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFAD2629)
            )
        )

        Box(Modifier.height(18.dp))

    }
}
