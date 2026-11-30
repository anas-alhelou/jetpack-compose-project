package com.anas_tech.jetpackcomposeproject.screens.tabs

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.anas_tech.jetpackcomposeproject.R
import com.anas_tech.jetpackcomposeproject.model.CategoryItem
import com.anas_tech.jetpackcomposeproject.model.Product
import com.anas_tech.jetpackcomposeproject.model.ProductDB
import com.anas_tech.jetpackcomposeproject.ui.theme.Poppins

@Composable
fun CategoriesScreen(contentPadding: PaddingValues, navController: NavController)
{

    val categories = listOf(
        CategoryItem(R.drawable.categories_img1, "Skin creams"),
        CategoryItem(R.drawable.categories_img2, "Nail products"),
        CategoryItem(R.drawable.categories_img3, "Perfume"),
        CategoryItem(R.drawable.categories_img4, "Skin care Tools"),
        CategoryItem(R.drawable.categories_img5, "Makeup"),
        CategoryItem(R.drawable.categories_img6, "Hair care tools"),
        CategoryItem(R.drawable.categories_img7, "Hair care products"),
        CategoryItem(R.drawable.categories_img8, "Skin creams")
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(contentPadding)
            .background(Color.White)
    ) {
        Box(modifier = Modifier.height(24.dp))

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        )
        {
            items(categories) { category ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable(onClick = {
                            navController.navigate(
                                "category_items",
                            )
                            for (i in 0..10) {
                                ProductDB.CategoryItems.add(category)
                            }
                        })
                        .width(163.dp)
                        .height(144.dp),
                    shape = RoundedCornerShape(6.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.Transparent
                    )
                ) {
                    Box(modifier = Modifier.fillMaxSize()) {
                        Image(
                            painter = painterResource(category.image),
                            contentDescription = category.title,
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    brush = Brush.verticalGradient(
                                        colorStops = arrayOf(
                                            0.0f to Color.Transparent,
                                            1.0f to Color(0x99000000)
                                        )
                                    )
                                )
                        )

                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(bottom = 8.dp),
                            contentAlignment = Alignment.BottomCenter
                        ) {
                            Text(
                                text = category.title,
                                fontSize = 14.sp,
                                fontFamily = Poppins,
                                color = Color.White,
                                fontWeight = FontWeight.W400
                            )
                        }
                    }
                }
            }
        }
    }
}
