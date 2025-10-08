package com.filkom.mycv2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.filkom.mycv2.screen.DaftarScreen
import com.filkom.mycv2.screen.DetailScreen
import com.filkom.mycv2.screen.LoginScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val darkGold = darkColorScheme(
                primary = Color(0xFFFFD700),
                onPrimary = Color.Black,
                background = Color.Black,
                onBackground = Color(0xFFFFD700),
                surface = Color(0xFF1C1C1C),
                onSurface = Color.White
            )
            MaterialTheme(colorScheme = darkGold) {
                val nav = rememberNavController()
                Surface(Modifier) {
                    NavHost(navController = nav, startDestination = "login") {
                        composable("login")  { LoginScreen(nav) }
                        composable("daftar") { DaftarScreen(nav) }
                        composable(
                            route = "detail?nim={nim}&nama={nama}&email={email}&alamat={alamat}",
                            arguments = listOf(
                                navArgument("nim")    { type = NavType.StringType; defaultValue = "" },
                                navArgument("nama")   { type = NavType.StringType; defaultValue = "" },
                                navArgument("email")  { type = NavType.StringType; defaultValue = "" },
                                navArgument("alamat") { type = NavType.StringType; defaultValue = "" },
                            )
                        ) { back ->
                            DetailScreen(
                                nim    = back.arguments?.getString("nim").orEmpty(),
                                nama   = back.arguments?.getString("nama").orEmpty(),
                                email  = back.arguments?.getString("email").orEmpty(),
                                alamat = back.arguments?.getString("alamat").orEmpty()
                            )
                        }
                    }
                }
            }
        }
    }
}
