package com.anas_tech.jetpackcomposeproject.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.anas_tech.jetpackcomposeproject.R
import com.anas_tech.jetpackcomposeproject.model.ProductDB
import com.anas_tech.jetpackcomposeproject.screens.tabs.CartScreen
import com.anas_tech.jetpackcomposeproject.screens.tabs.CategoriesScreen
import com.anas_tech.jetpackcomposeproject.screens.tabs.FavoriteScreen
import com.anas_tech.jetpackcomposeproject.screens.tabs.HomeScreen
import com.anas_tech.jetpackcomposeproject.screens.tabs.ProfileScreen
import com.anas_tech.jetpackcomposeproject.ui.theme.Poppins

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(navController: NavController) {
    var favorites = ProductDB.favoriteProducts
    var itemSelected by remember { mutableStateOf(0) }
    Scaffold(
        topBar = {
            when (itemSelected) {
                0 -> TopAppBar(
                    title = {
                        Text(
                            "Good morning",
                            fontSize = 18.sp,
                            fontFamily = Poppins,
                            modifier = Modifier.padding(horizontal = 16.dp),
                            color = Color.Black,
                            fontWeight = FontWeight.W700
                        )
                    },
                    actions = {
                        Row {
                            Icon(Icons.Default.Search, null, tint = Color(0xFF9B9B9B))
                            Box(Modifier.width(16.dp))
                            Icon(Icons.Default.Notifications, null, tint = Color(0xFF9B9B9B))
                            Box(Modifier.width(16.dp))
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Color(0xFFF6F6F6)
                    )
                )

                1 -> CenterAlignedTopAppBar(
                    title = {
                        Text(
                            "Categories",
                            fontSize = 18.sp,
                            fontFamily = Poppins,
                            modifier = Modifier.padding(horizontal = 16.dp),
                            color = Color.Black,
                            fontWeight = FontWeight.W700
                        )
                    },
                    actions = {
                        Row {
                            Icon(
                                Icons.Default.Search,
                                null,
                                tint = Color(0xFF9B9B9B),
                                modifier = Modifier.size(28.dp)
                            )
                            Box(Modifier.width(16.dp))
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Color(0xFFF6F6F6)
                    )
                )

                2 -> CenterAlignedTopAppBar(
                    title = {
                        Text(
                            "Cart",
                            fontSize = 18.sp,
                            fontFamily = Poppins,
                            modifier = Modifier.padding(horizontal = 16.dp),
                            color = Color.Black,
                            fontWeight = FontWeight.W700
                        )
                    },

                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Color(0xFFF6F6F6)
                    )
                )

                3 -> CenterAlignedTopAppBar(
                    title = {
                        Text(
                            "Favorite",
                            fontSize = 18.sp,
                            fontFamily = Poppins,
                            modifier = Modifier.padding(horizontal = 16.dp),
                            color = Color.Black,
                            fontWeight = FontWeight.W700
                        )
                    },
                    actions = {
                        Row {
                            Icon(
                                Icons.Default.Search,
                                null,
                                tint = Color(0xFF9B9B9B),
                                modifier = Modifier.size(28.dp)
                            )
                            Box(Modifier.width(16.dp))
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Color(0xFFF6F6F6)
                    )
                )

                4 -> CenterAlignedTopAppBar(
                    title = {
                        Text(
                            "Account",
                            fontSize = 18.sp,
                            fontFamily = Poppins,
                            modifier = Modifier.padding(horizontal = 16.dp),
                            color = Color.Black,
                            fontWeight = FontWeight.W700
                        )
                    },

                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Color(0xFFF6F6F6)
                    )
                )

            }
        },
        bottomBar = {
            NavigationBar(
                contentColor = Color.Red
            ) {
                NavigationBarItem(
                    icon = {
                        Icon(
                            if (itemSelected == 0)
                                painterResource(R.drawable.baseline_home_24)
                            else painterResource(R.drawable.outline_home_24),
                            contentDescription = null
                        )
                    },
                    label = { Text("") },
                    onClick = { itemSelected = 0 },
                    selected = itemSelected == 0,
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color(0xFFAD2629),
                        unselectedIconColor = Color(0xFF9B9B9B),
                        indicatorColor = Color.Transparent
                    )
                )

                NavigationBarItem(
                    icon = {
                        Icon(
                            if (itemSelected == 1)
                                painterResource(R.drawable.round_grid_view_24)
                            else
                                painterResource(R.drawable.outline_grid_view_24),
                            null,
                            )
                    },
                    label = { Text("") },
                    onClick = { itemSelected = 1 },
                    selected = itemSelected == 1,
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color(0xFFAD2629),
                        unselectedIconColor = Color(0xFF9B9B9B),
                        indicatorColor = Color.Transparent
                    )
                )
                NavigationBarItem(
                    icon = {
                        Icon(
                            if (itemSelected == 2)
                                painterResource(R.drawable.baseline_shopping_cart_24)
                            else painterResource(R.drawable.outline_shopping_cart_24),
                            contentDescription = null
                        )
                    },
                    label = { Text("") },
                    onClick = { itemSelected = 2 },
                    selected = itemSelected == 2,
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color(0xFFAD2629),
                        unselectedIconColor = Color(0xFF9B9B9B),
                        indicatorColor = Color.Transparent
                    )
                )
                NavigationBarItem(
                    icon = {
                        Icon(
                            if (itemSelected == 3)
                                painterResource(R.drawable.baseline_favorite_24)
                            else painterResource(R.drawable.baseline_favorite_border_24),
                            contentDescription = null
                        )
                    },
                    label = { Text("") },
                    onClick = { itemSelected = 3 },
                    selected = itemSelected == 3,
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color(0xFFAD2629),
                        unselectedIconColor = Color(0xFF9B9B9B),
                        indicatorColor = Color.Transparent
                    )
                )
                NavigationBarItem(
                    icon = {
                        Icon(
                            if (itemSelected == 4)
                                painterResource(R.drawable.baseline_person_24)
                            else painterResource(R.drawable.outline_person_24),
                            contentDescription = null
                        )
                    },
                    label = { Text("") },
                    onClick = { itemSelected = 4 },
                    selected = itemSelected == 4,
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color(0xFFAD2629),
                        unselectedIconColor = Color(0xFF9B9B9B),
                        indicatorColor = Color.Transparent
                    )
                )
            }
        },
        containerColor = Color(0xFFF6F6F6)
    ) { contentPadding ->
        when (itemSelected) {
            0 -> HomeScreen(contentPadding, navController, )
            1 -> CategoriesScreen(contentPadding,navController)
            2 -> CartScreen(contentPadding,navController)
            3 -> FavoriteScreen(contentPadding, )
            4 -> ProfileScreen(contentPadding, navController)
        }
    }
}






