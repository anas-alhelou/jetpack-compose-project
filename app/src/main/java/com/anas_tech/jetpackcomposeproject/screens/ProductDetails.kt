package com.anas_tech.jetpackcomposeproject.screens

import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddShoppingCart
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowForwardIos
import androidx.compose.material.icons.filled.ArrowRight
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.anas_tech.jetpackcomposeproject.R
import com.anas_tech.jetpackcomposeproject.model.ProductDB
import com.anas_tech.jetpackcomposeproject.ui.theme.Poppins

@Composable
fun ProductDetails(navController: NavController) {

    var isFavorite by remember { mutableStateOf(false) }
    var countSelected by remember { mutableStateOf(0) }
    var showDialog = remember { mutableStateOf(false) }

    val context = LocalContext.current

    Scaffold(
    ) { contentPadding ->
        Column(
            Modifier
                .padding(contentPadding)
                .background(Color.White)
        ) {
            Card(
                Modifier
                    .fillMaxWidth()
                    .height(250.dp),
                colors = CardDefaults.cardColors(Color(0xFFfff4f8))
            )
            {
                Box(
                    Modifier
                        .fillMaxSize(),
                    contentAlignment = Alignment.Center,
                )
                {
                    Image(
                        painterResource(ProductDB.productDetails!!.image),
                        null,
                        Modifier
                            .width(230.dp)
                            .height(214.dp),
                        contentScale = ContentScale.Fit
                    )
                    Box(
                        Modifier
                            .fillMaxSize()
                            .padding(16.dp),
                        contentAlignment = Alignment.TopEnd
                    )

                    {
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
                                    onClick = { isFavorite = !isFavorite }
                                ) {
                                    Icon(
                                        imageVector = if (isFavorite)
                                            Icons.Default.Favorite
                                        else
                                            Icons.Default.FavoriteBorder,
                                        contentDescription = null,
                                        tint = if (isFavorite)
                                            Color.Red
                                        else
                                            Color(0xFF464447),
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            }
                        }
                    }
                    Box(
                        Modifier
                            .fillMaxSize(),
                        contentAlignment = Alignment.TopStart
                    )
                    {
                        IconButton(
                            onClick = {
                                navController.popBackStack()
                            }
                        ) {
                            Icon(Icons.Default.ArrowBack, null, tint = Color.Gray)
                        }
                    }

                    Box(
                        Modifier
                            .fillMaxWidth()
                            .height(250.dp),
                        contentAlignment = Alignment.BottomCenter,
                    ) {
                        Card(
                            Modifier
                                .height(20.dp)
                                .fillMaxWidth(),
                            shape = RoundedCornerShape(topEnd = 10.dp, topStart = 10.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = Color.White
                            )
                        ) { }
                    }
                }
            }

            Card(
                Modifier
                    .fillMaxWidth()
                    .height(10.dp),
                shape = RoundedCornerShape(10.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) { }

            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            )
            {
                Box(Modifier.width(16.dp))
                Text(
                    text = "$10",
                    fontSize = 14.sp,
                    fontFamily = Poppins,
                    color = Color(0xFFAD2629),
                    fontWeight = FontWeight.W600
                )

                Box(Modifier.weight(1f))

                Button(
                    modifier = Modifier.size(24.dp),
                    onClick = {
                        if (countSelected > 0) {
                            countSelected--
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
                    text = countSelected.toString(),
                    fontSize = 14.sp,
                    fontFamily = Poppins,
                    color = Color.Black,
                    fontWeight = FontWeight.W600
                )
                Box(Modifier.width(6.dp))
                Button(
                    modifier = Modifier.size(24.dp),
                    onClick = {
                        countSelected++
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
                Box(Modifier.width(16.dp))
            }

            Box(Modifier.height(9.dp))

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                ),
                border = BorderStroke(1.dp, Color.LightGray)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                )
                {

                    Icon(
                        imageVector = Icons.Default.Star,
                        contentDescription = null,
                        tint = Color(0xFFFFC120),
                    )

                    Spacer(modifier = Modifier.width(8.dp))


                    Text(
                        text = "4.8",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.width(4.dp))

                    Text(
                        text = "|",
                        color = Color.Gray
                    )

                    Spacer(modifier = Modifier.width(4.dp))

                    Text(
                        text = "50 Orders",
                        color = Color.Gray
                    )

                    Spacer(modifier = Modifier.weight(1f))

                    Icon(
                        modifier = Modifier.size(14.dp),
                        imageVector = Icons.Default.ArrowForwardIos,
                        contentDescription = null,
                        tint = Color.Gray,
                    )
                }
            }

            HorizontalDivider(Modifier.padding(horizontal = 16.dp))

            Box(Modifier.height(28.dp))

            Text(
                "1. Applicable : 100~240V working voltage, suitable for all the countries in the world.\n" +
                        "2. Painless: Adjustable optimal energy level according to the skin tolerance. Providing the gentle treatment painlessly and easily , without hurting the skin. The LED light clear shows the energy level.\n" +
                        "3. Fast and big treatment area : wavelength ＞510um,3 cm⊃2; spot size not too big or neither too small for any",
                modifier = Modifier.padding(start = 16.dp, end = 16.dp, bottom = 20.dp),
                lineHeight = 28.sp,
                fontSize = 14.sp,
                fontFamily = Poppins,

                )

        }

    }

    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.BottomCenter) {
        Card(
            shape = RoundedCornerShape(topEnd = 30.dp, topStart = 30.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            ),
            border = BorderStroke(width = 1.dp, color = Color(0xFFD8D8D8))
        ) {
            Row(
                Modifier
                    .padding(top = 16.dp, start = 16.dp, end = 16.dp, bottom = 52.dp)
                    .fillMaxWidth()
                    .height(48.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Icon(Icons.Default.AddShoppingCart, null, tint = Color(0xFFAD2629))
                Box(Modifier.width(16.dp))
                Button(
                    onClick = {
                        showDialog.value = true
                    },
                    Modifier
                        .weight(1f)
                        .height(48.dp),
                    shape = RoundedCornerShape(6.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFAD2629)
                    ),
                    content = {
                        Text(
                            "Buy now",
                            fontWeight = FontWeight.W500,
                            fontFamily = Poppins,
                            fontSize = 16.sp,
                            color = Color.White,

                            )
                    }
                )
            }
        }
    }
    if (showDialog.value) {
        AlertDialog(
            onDismissRequest = {
                showDialog.value = false
            },
            title = {
                Text("Purchase Confirmation")
            },
            text = {
                Text("Do you want to buy this item?")
            },
            confirmButton = {
                TextButton(onClick = {
                    showDialog.value = false
                    ProductDB.cartProducts.add(ProductDB.productDetails!!)
                    Toast.makeText(
                        context,
                        "Product added to cart successfully!",
                        Toast.LENGTH_SHORT
                    ).show()

                }) {
                    Text("Yes")
                }
            },
            dismissButton = {
                TextButton(onClick = {
                    showDialog.value = false
                }) {
                    Text("Cancel")

                }
            }
        )
    }

}
