package com.example.commerceapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.commerceapp.domain.auth.AuthViewModel
import com.example.commerceapp.presentation.auth.ForgotPassScreen
import com.example.commerceapp.presentation.auth.NewPassScreen
import com.example.commerceapp.presentation.auth.OtpScreen
import com.example.commerceapp.presentation.auth.SignInScreen
import com.example.commerceapp.presentation.auth.SignUpScreen
import com.example.commerceapp.presentation.products.ListProduct
import com.example.commerceapp.presentation.products.ProductScreen
import com.example.commerceapp.ui.theme.CommerceAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CommerceAppTheme {
                val navController = rememberNavController()
                val authViewModel: AuthViewModel = viewModel()
                NavHost(navController = navController,
                    startDestination = "product") {
                    composable("signIn") { SignInScreen(navController,authViewModel) }
                    composable("signup") { SignUpScreen(navController) }
                    composable("forgotPass") { ForgotPassScreen(navController) }
                    composable("newPass") { NewPassScreen(navController) }
                    composable("otp") { OtpScreen(navController) }
                    composable("product") { ListProduct(navController = navController) }
                    composable("men_cat") { ProductScreen(navController = navController,
                        categoryName = "men's clothing") }
                    composable("women_cat") { ProductScreen(navController = navController,
                        categoryName = "women's clothing") }
                    composable("electronics") { ProductScreen(navController = navController,
                        categoryName = "electronics") }
                    composable("jewelry") { ProductScreen(navController = navController,
                        categoryName = "jewelery") }
                }
            }
        }
    }
}