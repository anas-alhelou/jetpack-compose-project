package com.anas_tech.jetpackcomposeproject.screens

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.anas_tech.jetpackcomposeproject.R
import com.anas_tech.jetpackcomposeproject.ui.theme.Poppins
import kotlinx.coroutines.launch

@Composable
fun LoginScreen(navController: NavController) {
    var phoneTextField by remember { mutableStateOf("") }
    val context = LocalContext.current

    Column(
        Modifier
            .fillMaxSize()
            .background(Color(0xFFCFD0C3)),
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(250.dp),
            elevation = CardDefaults.elevatedCardElevation(
            )
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        color = Color.Transparent,
                    )
            ) {
                Image(
                    painterResource(R.drawable.img_login),
                    null,
                    Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop,
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            brush = Brush.verticalGradient(
                                listOf<Color>(
                                    Color.Transparent, Color.Transparent, Color(0xFFCFD0C3)

                                )
                            )
                        )
                )
            }
        }
        Box(Modifier.height(18.dp))
        Text(
            "Your Phone number",
            fontSize = 14.sp,
            fontFamily = Poppins,
            modifier = Modifier.padding(horizontal = 16.dp),
            color = Color.Black,
            fontWeight = FontWeight.W400
        )
        Box(Modifier.height(8.dp))
        OutlinedTextField(
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            ),
            value = phoneTextField,
            onValueChange = { value -> phoneTextField = value },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color.Transparent,
                unfocusedBorderColor = Color.Transparent,
                disabledBorderColor = Color.Transparent,
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White
            ),
            shape = RoundedCornerShape(6.dp),
            prefix = {
                Text(
                    "+970",
                    fontSize = 12.sp,
                    fontFamily = Poppins,
                    color = Color.Black,
                    fontWeight = FontWeight.W500,
                    modifier = Modifier.padding(end = 16.dp)
                )
            },
            placeholder = {
                Text(
                    "Enter Your Phone number",
                    fontSize = 12.sp,
                    fontFamily = Poppins,
                    color = Color(0x80000000),
                    fontWeight = FontWeight.W500,
                )
            }


        )
        Box(Modifier.height(16.dp))
        Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
            Text(
                "Sign in with  Email",
                fontSize = 12.sp,
                fontFamily = Poppins,
                color = Color(0xFFAD2629),
                fontWeight = FontWeight.W500
            )
        }
        Box(Modifier.height(24.dp))
        Button(
            onClick = {
            if (phoneTextField.length < 10) {
                    Toast.makeText(context, "Phone number must be at least 10 digits long", Toast.LENGTH_SHORT).show()
            } else {
                navController.navigate("main_screen")
            }
        },
            content = {
                Text(
                    "login",
                    fontSize = 16.sp,
                    fontFamily = Poppins,
                    color = Color.White,
                    fontWeight = FontWeight.W500
                )
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .padding(horizontal = 16.dp),
            shape = RoundedCornerShape(6.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFAD2629)
            )
        )
        Box(Modifier.height(18.dp))
        Text(
            buildAnnotatedString {
                append("By clicking login you agree to our ")

                withStyle(
                    style = SpanStyle(
                        color = Color.Blue,
                    )
                ) {
                    append("terms & conditions")
                }
                append(" and ")
                withStyle(
                    style = SpanStyle(
                        color = Color.Blue,
                    )
                ) {
                    append("privacy policy")
                }
            },
            modifier = Modifier.padding(horizontal = 16.dp),

            )
        Box(Modifier.height(32.dp))
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            HorizontalDivider(
                Modifier
                    .weight(1f)
                    .height(2.dp), color = Color.White
            )
            Text(
                "OR",
                fontSize = 14.sp,
                fontFamily = Poppins,
                modifier = Modifier.padding(horizontal = 7.dp),
                color = Color.Black,
                fontWeight = FontWeight.W400
            )
            HorizontalDivider(
                Modifier
                    .weight(1f)
                    .height(2.dp), color = Color.White
            )
        }
        Box(Modifier.height(90.dp))
        Row(Modifier.fillMaxWidth()) {
            Box(Modifier.weight(1f))
            Card(
                Modifier.size(48.dp), shape = RoundedCornerShape(24.dp), CardDefaults.cardColors(
                    containerColor = Color.White
                ), elevation = CardDefaults.elevatedCardElevation(10.dp)
            ) {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Image(painterResource(R.drawable.google), null, Modifier.size(24.dp))
                }
            }
            Box(Modifier.width(33.dp))
            Card(
                Modifier.size(48.dp), shape = RoundedCornerShape(24.dp), CardDefaults.cardColors(
                    containerColor = Color.White
                ), elevation = CardDefaults.elevatedCardElevation(10.dp)
            ) {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Image(painterResource(R.drawable.facebook), null, Modifier.size(24.dp))
                }
            }
            Box(Modifier.width(33.dp))
            Card(
                Modifier.size(48.dp), shape = RoundedCornerShape(24.dp), CardDefaults.cardColors(
                    containerColor = Color.White
                ), elevation = CardDefaults.elevatedCardElevation(10.dp)
            ) {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Image(painterResource(R.drawable.twitter), null, Modifier.size(24.dp))
                }
            }
            Box(Modifier.weight(1f))
        }

    }
}
