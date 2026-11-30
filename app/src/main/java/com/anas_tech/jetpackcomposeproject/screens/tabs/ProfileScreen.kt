package com.anas_tech.jetpackcomposeproject.screens.tabs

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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.anas_tech.jetpackcomposeproject.R
import com.anas_tech.jetpackcomposeproject.model.ProductDB
import com.anas_tech.jetpackcomposeproject.ui.theme.Poppins

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(contentPadding: PaddingValues, navController: NavController) {
    val sheetState = rememberModalBottomSheetState()
    var showSheet by remember { mutableStateOf(false) }
    var tfName by remember { mutableStateOf("Anas Al-Hilo") }
    var tfPhone by remember { mutableStateOf("+972592336785") }
    var tfEmail by remember { mutableStateOf("anas.sh.alhilo@gmail.com") }
    var showDialog by remember { mutableStateOf(false) }

    Column(
        Modifier
            .fillMaxSize()
            .padding(contentPadding)
            .background(Color.White)
    ) {

        Box(Modifier.height(36.dp))

        Row(Modifier.fillMaxWidth()) {

            Box(Modifier.width(28.dp))

            Box(
                modifier = Modifier
                    .size(80.dp),
                contentAlignment = Alignment.Center
            ) {

                Card(
                    Modifier
                        .size(80.dp), shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFAD2629))
                )
                {
                    Image(painterResource(R.drawable.img_profile), null)
                }

                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.BottomEnd) {
                    Card(
                        Modifier.size(26.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFAD2629))

                    ) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier.fillMaxSize()
                        ) {
                            Icon(
                                painterResource(R.drawable.baseline_camera_alt_24),
                                null,
                                tint = Color.White,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }
                }
            }

            Column(
                Modifier
                    .height(80.dp)
                    .padding(start = 8.dp),
                verticalArrangement = Arrangement.SpaceBetween
            )
            {


                Text(
                    tfName,
                    fontSize = 14.sp,
                    fontFamily = Poppins,
                    color = Color.Black,
                    fontWeight = FontWeight.W400
                )
                Text(
                    tfPhone,
                    fontSize = 14.sp,
                    fontFamily = Poppins,
                    color = Color.Gray,
                    fontWeight = FontWeight.W400,
                )

                Row(
                    Modifier
                        .fillMaxWidth()
                        .padding(end = 33.dp)
                        .height(22.dp),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        tfEmail,
                        fontSize = 14.sp,
                        fontFamily = Poppins,
                        color = Color.Gray,
                        fontWeight = FontWeight.W400
                    )
                    Box(Modifier.weight(1f))
                    IconButton(
                        onClick = {
                            showSheet = true
                        },
                        content = { Icon(Icons.Default.Edit, null, tint = Color(0xFF063BFA)) })

                }

            }
        }
        Box(Modifier.height(24.dp))

        HorizontalDivider(Modifier.padding(horizontal = 16.dp))

        Box(Modifier.height(24.dp))

        ListItem(
            modifier = Modifier.clickable(onClick = {navController.navigate("orders_screen")}).padding(end = 24.dp),
            colors = ListItemDefaults.colors(
                containerColor = Color.White
            ), headlineContent = {
                Text(
                    "My order",
                    fontSize = 14.sp,
                    fontFamily = Poppins,
                    color = Color.Black,
                    fontWeight = FontWeight.W400
                )
            },
            leadingContent = {
                Icon(
                    painterResource(R.drawable.outline_task_24),
                    contentDescription = null
                )
            },

            trailingContent = {
                Text(
                    (ProductDB.orders?.size?.toString() ?: "0"),
                    fontSize = 14.sp,
                    fontFamily = Poppins,
                    color = Color(0xFFAD2629),
                    fontWeight = FontWeight.W600
                )
            }
        )
        ListItem(
            colors = ListItemDefaults.colors(
                containerColor = Color.White
            ),
            headlineContent = {
                Text(
                    "payment mathod",
                    fontSize = 14.sp,
                    fontFamily = Poppins,
                    color = Color.Black,
                    fontWeight = FontWeight.W400
                )
            },
            leadingContent = {
                Icon(
                    painterResource(R.drawable.outline_monetization_on_24),
                    contentDescription = null
                )
            },
        )
        ListItem(
            colors = ListItemDefaults.colors(
                containerColor = Color.White
            ),
            headlineContent = {
                Text(
                    "shipping address ",
                    fontSize = 14.sp,
                    fontFamily = Poppins,
                    color = Color.Black,
                    fontWeight = FontWeight.W400
                )
            },
            leadingContent = {
                Icon(
                    painterResource(R.drawable.outline_location_on_24),
                    contentDescription = null
                )
            },

            )
        HorizontalDivider(Modifier.padding(horizontal = 16.dp))
        ListItem(
            colors = ListItemDefaults.colors(
                containerColor = Color.White
            ),
            headlineContent = {
                Text(
                    "FQA",
                    fontSize = 14.sp,
                    fontFamily = Poppins,
                    color = Color.Black,
                    fontWeight = FontWeight.W400
                )
            },
            leadingContent = {
                Icon(
                    painterResource(R.drawable.outline_info_24),
                    contentDescription = null
                )
            },

            )
        ListItem(
            colors = ListItemDefaults.colors(
                containerColor = Color.White
            ),
            headlineContent = {
                Text(
                    "invite friends",
                    fontSize = 14.sp,
                    fontFamily = Poppins,
                    color = Color.Black,
                    fontWeight = FontWeight.W400
                )
            },
            leadingContent = {
                Icon(
                    painterResource(R.drawable.outline_person_add_24),
                    contentDescription = null
                )
            },

            )
        ListItem(
            colors = ListItemDefaults.colors(
                containerColor = Color.White
            ),
            headlineContent = {
                Text(
                    "Settings",
                    fontSize = 14.sp,
                    fontFamily = Poppins,
                    color = Color.Black,
                    fontWeight = FontWeight.W400
                )
            },
            leadingContent = {
                Icon(
                    painterResource(R.drawable.outline_settings_24),
                    contentDescription = null
                )
            },

            )

        HorizontalDivider(Modifier.padding(horizontal = 16.dp))

        Box(Modifier.height(24.dp))

        ListItem(
            modifier = Modifier.clickable {
                showDialog = true
            },
            colors = ListItemDefaults.colors(
                containerColor = Color.White
            ),
            headlineContent = {
                Text(
                    "Logout",
                    fontSize = 14.sp,
                    fontFamily = Poppins,
                    color = Color.Black,
                    fontWeight = FontWeight.W400
                )
            },
            leadingContent = {
                Icon(
                    painterResource(R.drawable.outline_logout_24),
                    contentDescription = null
                )
            },

            )


    }
    if (showSheet) {
        ModalBottomSheet(
            onDismissRequest = {
                showSheet = false
            },
            sheetState = sheetState
        ) {
            Column(
                Modifier
                    .fillMaxWidth()
                    .height(700.dp)
                    .padding(horizontal = 16.dp),


                ) {
                Box(Modifier.height(28.dp))
                Text(
                    "Your Name",
                    fontWeight = FontWeight.W400,
                    fontSize = 14.sp,
                    fontFamily = Poppins,
                    color = Color.Black
                )
                Box(Modifier.height(10.dp))
                OutlinedTextField(
                    value = tfName,
                    onValueChange = { value -> tfName = value },
                    modifier = Modifier
                        .fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color.Transparent,
                        unfocusedBorderColor = Color.Transparent,
                        disabledBorderColor = Color.Transparent,
                        focusedContainerColor = Color(0xFFfaf8f3),
                        unfocusedContainerColor = Color(0xFFfaf8f3)
                    ),
                    shape = RoundedCornerShape(6.dp),
                    placeholder =
                        {
                            Text(
                                "Name",
                                fontSize = 12.sp,
                                fontFamily = Poppins,
                                color = Color.Black,
                                fontWeight = FontWeight.W500,
                            )
                        }
                )


                Box(Modifier.height(24.dp))
                Text(
                    "Your Phone number",
                    fontWeight = FontWeight.W400,
                    fontSize = 14.sp,
                    fontFamily = Poppins,
                    color = Color.Black
                )
                Box(Modifier.height(10.dp))
                OutlinedTextField(
                    value = tfPhone,
                    onValueChange = { value -> tfPhone = value },
                    modifier = Modifier
                        .fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color.Transparent,
                        unfocusedBorderColor = Color.Transparent,
                        disabledBorderColor = Color.Transparent,
                        focusedContainerColor = Color(0xFFfaf8f3),
                        unfocusedContainerColor = Color(0xFFfaf8f3)
                    ),
                    shape = RoundedCornerShape(6.dp),
                    placeholder =
                        {
                            Text(
                                "Phone",
                                fontSize = 12.sp,
                                fontFamily = Poppins,
                                color = Color.Black,
                                fontWeight = FontWeight.W500,
                            )
                        }
                )

                Box(Modifier.height(24.dp))
                Text(
                    "Your Email Address",
                    fontWeight = FontWeight.W400,
                    fontSize = 14.sp,
                    fontFamily = Poppins,
                    color = Color.Black
                )
                Box(Modifier.height(10.dp))
                OutlinedTextField(
                    value = tfEmail,
                    onValueChange = { value -> tfEmail = value },
                    modifier = Modifier
                        .fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color.Transparent,
                        unfocusedBorderColor = Color.Transparent,
                        disabledBorderColor = Color.Transparent,
                        focusedContainerColor = Color(0xFFfaf8f3),
                        unfocusedContainerColor = Color(0xFFfaf8f3)
                    ),
                    shape = RoundedCornerShape(6.dp),
                    placeholder =
                        {
                            Text(
                                "Email",
                                fontSize = 12.sp,
                                fontFamily = Poppins,
                                color = Color.Black,
                                fontWeight = FontWeight.W500,
                            )
                        }
                )
                Box(Modifier.height(28.dp))

                Button(
                    onClick = {
                        showSheet = false
                    }, content = {
                        Text(
                            "Done",
                            fontSize = 16.sp,
                            fontFamily = Poppins,
                            color = Color.White,
                            fontWeight = FontWeight.W500
                        )
                    }, modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp),
                    shape = RoundedCornerShape(6.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFAD2629)
                    )
                )

            }
        }
    }

    if (showDialog) {
        AlertDialog(
            onDismissRequest = {
                showDialog = false
            },
            title = {
                Text("Logout")
            },
            text = {
                Text("Are you sure you want to logout?")
            },
            confirmButton = {
                TextButton(onClick = {
                    showDialog = false
                    navController.navigate("login_screen")

                }) {
                    Text("Yes")
                }
            },
            dismissButton = {
                TextButton(onClick = {
                    showDialog = false
                }) {
                    Text("Cancel")
                }
            }
        )
    }
}
