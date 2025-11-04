package com.example.commerceapp.presentation.auth

import android.widget.Toast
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
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.commerceapp.R
import com.example.commerceapp.domain.auth.AuthViewModel
import com.example.commerceapp.domain.auth.LoginUiState
import com.example.commerceapp.presentation.auth.components.AuthTextField
import com.example.commerceapp.ui.theme.CommerceAppTheme
import com.example.commerceapp.ui.theme.Primary
import com.example.commerceapp.ui.theme.PrimaryGray

@Composable
fun SignInScreen(
    navController: NavController,
    viewModel: AuthViewModel
){
    val state by viewModel.state.collectAsState()
    var mail by remember{ mutableStateOf("") }
    var password by remember{ mutableStateOf("") }
    var remember by remember{ mutableStateOf(false) }
    var passColor = if (password.length != 5){
        PrimaryGray
    }else{
        Color.Red
    }
    val context = LocalContext.current
    CommerceAppTheme(){
        Scaffold { paddingValues ->
            Box(modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
                .background(Color.White)){
                when(state){
                    is LoginUiState.Idle -> {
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

                            Box(modifier = Modifier
                                .padding(horizontal = 35.dp)
                                .fillMaxWidth()){
                                AuthTextField(
                                    painter = painterResource(R.drawable.ic_person),
                                    value = mail,
                                    onValueChange = {
                                        mail = it
                                    },
                                    hint = "Your mail / Phone number",
                                    color = PrimaryGray
                                )
                            }

                            Box(modifier = Modifier
                                .padding(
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
                                    hint = "Password",
                                    visualTransformation = PasswordVisualTransformation(),
                                    color = passColor
                                )
                            }
                            Text(modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    navController.navigate("forgotPass")
                                }
                                .padding(end = 35.dp, top = 2.dp),
                                text = "Forgot password?",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = Primary,
                                textAlign = TextAlign.End)

                            Row(
                                modifier = Modifier
                                    .padding(start = 30.dp)
                                    .fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Checkbox(
                                    checked = remember,
                                    onCheckedChange = {
                                        remember = it
                                    }
                                )
                                Text(
                                    modifier = Modifier.padding(bottom = 8.dp),
                                    text = "Remember Me",
                                    color = PrimaryGray,
                                    fontSize = 14.sp
                                )
                            }

                            Box(modifier = Modifier
                                .padding(horizontal = 35.dp)
                                .fillMaxWidth()
                                .clickable {
                                    viewModel.login(userName = mail, password = password)
                                }
                                .background(
                                    color = Primary,
                                    shape = RoundedCornerShape(5.dp)
                                ),
                                contentAlignment = Alignment.Center){
                                Text(
                                    text = "Login",
                                    fontSize = 18.sp,
                                    color = Color.White,
                                    modifier = Modifier.padding(vertical = 15.dp)
                                )
                            }
                            Spacer(Modifier.height(51.dp))
                            Row(modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 35.dp),
                                verticalAlignment = Alignment.CenterVertically) {
                                HorizontalDivider(modifier = Modifier.weight(1f))
                                Text(
                                    text = "OR",
                                    modifier = Modifier.padding(horizontal = 25.dp),
                                    color = PrimaryGray,
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                HorizontalDivider(modifier = Modifier.weight(1f))
                            }
                            Column(
                                modifier = Modifier
                                    .padding(top = 42.dp, start = 114.dp, end = 114.dp)
                                    .fillMaxWidth(),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(text = "Login using",
                                    fontSize = 15.sp)
                                Spacer(Modifier.height(20.dp))
                                Row(horizontalArrangement = Arrangement.SpaceBetween,
                                    modifier = Modifier.fillMaxWidth()) {
                                    Image(
                                        painter = painterResource(R.drawable.ic_apple),
                                        contentDescription = ""
                                    )
                                    Image(
                                        painter = painterResource(R.drawable.ic_facebook),
                                        contentDescription = ""
                                    )
                                    Image(
                                        painter = painterResource(R.drawable.ic_google),
                                        contentDescription = ""
                                    )
                                }
                            }
                            Spacer(Modifier.height(62.dp))
                            Row {
                                Text(text = "Don't have a account?",
                                    color = PrimaryGray,)
                                Text(
                                    modifier = Modifier
                                        .padding(start = 5.dp)
                                        .clickable {
                                            navController.navigate("signup")
                                        },
                                    text = "Register",
                                    color = Primary,
                                    fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                    is LoginUiState.Loading -> {
                        CircularProgressIndicator()
                    }
                    is LoginUiState.Error -> {
                        Column {
                            Text(
                                text = "❌ Error: ${(state as LoginUiState.Error).message}",
                                color = Color.Red
                            )
                            Spacer(Modifier.height(12.dp))
                            Button(onClick = { viewModel.login(mail, password) }) {
                                Text("Retry")
                            }
                        }
                    }
                    is LoginUiState.Success -> {
                        Toast.makeText(context, "Success", Toast.LENGTH_SHORT).show()
                    }
                }
            }
        }
    }
}