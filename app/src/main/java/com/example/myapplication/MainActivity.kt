package com.example.myapplication

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyApplicationTheme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    val navController = rememberNavController()
                    
                    NavHost(navController = navController, startDestination = "login") {
                        composable("login") {
                            LoginScreen(
                                onLoginClick = { email, password ->
                                    Toast.makeText(
                                        this@MainActivity,
                                        "Logging in $email",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                },
                                onSignUpClick = {
                                    navController.navigate("signup")
                                },
                                onForgotPasswordClick = {
                                    Toast.makeText(
                                        this@MainActivity,
                                        "Forgot Password Clicked",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                }
                            )
                        }
                        composable("signup") {
                            SignUpScreen(
                                onBackToLogin = {
                                    navController.popBackStack()
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}
