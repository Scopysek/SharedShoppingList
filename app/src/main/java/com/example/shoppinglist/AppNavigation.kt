package com.example.shoppinglist


import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.shoppinglist.ui.LoginScreen
import com.example.shoppinglist.ui.SignUpScreen
import com.example.shoppinglist.ui.lists.ShoppingListScreen
import com.google.firebase.auth.FirebaseAuth

object Routes {
    const val LOGIN = "login"
    const val SIGNUP = "signup"
    const val HOME = "home"
}

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = if (FirebaseAuth.getInstance().currentUser != null) Routes.HOME else Routes.LOGIN
    ) {

        composable(Routes.LOGIN) {
            LoginScreen(
                onSignUpClick = {
                    navController.navigate(Routes.SIGNUP)
                },
                onLoginSuccess = {
                    navController.navigate(Routes.HOME) {
                        popUpTo(Routes.LOGIN) {
                            inclusive = true
                        }
                    }
                }
            )
        }

        composable(Routes.SIGNUP) {
            SignUpScreen(
                onSignInClick = {
                    navController.popBackStack()
                },
                onRegistrationSuccess = {
                    navController.navigate(Routes.HOME) {
                        popUpTo(Routes.LOGIN) {
                            inclusive = true
                        }
                    }
                }
            )
        }

        composable(Routes.HOME) {
            ShoppingListScreen(
                onLogout = {
                    FirebaseAuth.getInstance().signOut();

                    navController.navigate(Routes.LOGIN){
                            popUpTo(Routes.HOME) { inclusive = true }
                        }

                }
            )
        }
    }
}


