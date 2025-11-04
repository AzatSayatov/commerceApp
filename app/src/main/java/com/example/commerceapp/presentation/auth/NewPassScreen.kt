package com.example.commerceapp.presentation.auth

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Checkbox
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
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
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.commerceapp.R
import com.example.commerceapp.presentation.auth.components.AuthTextField
import com.example.commerceapp.ui.theme.CommerceAppTheme
import com.example.commerceapp.ui.theme.Primary
import com.example.commerceapp.ui.theme.PrimaryGray

@Composable
fun NewPassScreen(
    navController: NavController
){
    var mail by remember{ mutableStateOf("") }
    var password by remember{ mutableStateOf("") }
    var remember by remember{ mutableStateOf(false) }
    var passColor = if (password.length != 5){
        PrimaryGray
    }else{
        Color.Red
    }
    CommerceAppTheme(){
        Scaffold { paddingValues ->
            Box(modifier = Modifier.padding(paddingValues)
                .fillMaxSize()
                .background(Color.White)){
                Column(modifier = Modifier
                    .fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally) {
                    Image(
                        modifier = Modifier.padding(top = 42.dp),
                        painter = painterResource(R.drawable.ic_app),
                        contentDescription = "")
                    Text(text = "Welcome back to E-Com!",
                        fontSize = 18.sp,
                        color = Primary,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(top = 26.dp))

                    Text(text = "Sign in to continue",
                        fontSize = 18.sp,
                        color = PrimaryGray)
                    if (password.length != 5){
                        Spacer(modifier = Modifier.height(52.dp))
                    }else{
                        Text(text = "Incorrect Password",
                            fontSize = 12.sp,
                            color = Color.Red,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(vertical = 17.dp))
                    }

                    Box(modifier = Modifier.padding(horizontal = 35.dp)
                        .fillMaxWidth()){
                        AuthTextField(
                            painter = painterResource(R.drawable.ic_password),
                            value = mail,
                            onValueChange = {
                                mail = it
                            },
                            hint = "Password",
                            color = PrimaryGray
                        )
                    }

                    Box(modifier = Modifier.padding(
                        horizontal = 35.dp,
                        vertical = 8.dp
                    )
                        .fillMaxWidth()){
                        AuthTextField(
                            painter = painterResource(R.drawable.ic_password),
                            value = password,
                            onValueChange = {
                                password = it
                            },
                            hint = "Confirm Password",
                            visualTransformation = PasswordVisualTransformation(),
                            color = passColor
                        )
                    }

                    Box(modifier = Modifier.padding(horizontal = 35.dp)
                        .fillMaxWidth()
                        .clickable{
                            navController.navigate("otp")
                        }
                        .background(
                            color = Primary,
                            shape = RoundedCornerShape(5.dp)),
                        contentAlignment = Alignment.Center){
                        Text(
                            text = "Send Verification",
                            fontSize = 18.sp,
                            color = Color.White,
                            modifier = Modifier.padding(vertical = 15.dp)
                        )
                    }
                }
            }
        }
    }
}