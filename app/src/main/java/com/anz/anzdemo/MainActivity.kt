package com.anz.anzdemo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.anz.anzdemo.domain.User
import com.anz.anzdemo.feature.users.UserDetailScreen
import com.anz.anzdemo.feature.users.UserListScreen
import com.anz.anzdemo.feature.users.UserViewModel
import com.anz.anzdemo.ui.theme.ANZDemoTheme
import org.koin.androidx.compose.koinViewModel
import com.google.gson.Gson

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ANZDemoTheme {
                AppNavigation()
            }
        }
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val gson = Gson()

    NavHost(navController = navController, startDestination = "userList") {
        composable("userList") {
            val viewModel: UserViewModel = koinViewModel()
            UserListScreen(
                viewModel = viewModel,
                onUserClick = { user ->
                    val userJson = gson.toJson(user)
                    navController.navigate("userDetail/$userJson")
                }
            )
        }
        composable("userDetail/{userJson}") { backStackEntry ->
            val userJson = backStackEntry.arguments?.getString("userJson")
            val user = gson.fromJson(userJson, User::class.java)
            UserDetailScreen(
                user = user,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
