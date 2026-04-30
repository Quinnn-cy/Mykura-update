package com.quincy.mykura.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.quincy.mykura.ui.theme.screens.campuses.CampusesScreen
import com.quincy.mykura.ui.theme.screens.login.LoginScreen
import com.quincy.mykura.ui.theme.screens.signup.SignupScreen
import com.quincy.mykura.ui.theme.screens.splash.SplashScreen

@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    startDestination: String = ROUTE_SPLASH
) {
    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        composable(ROUTE_SPLASH) {
            SplashScreen(navController = navController)
        }
        composable(ROUTE_LOGIN) {
             LoginScreen(navController = navController)
        }
        composable(ROUTE_SIGNUP) {
             SignupScreen(navController = navController)
        }
        composable(ROUTE_GET_STARTED) {
            // GetStartedScreen(navController = navController)
        }
        composable(ROUTE_CANDIDATES) {
            // CandidatesScreen(navController = navController)
        }
        composable(ROUTE_ELECTION) {
            // ElectionScreen(navController = navController)
        }
        composable(ROUTE_CAMPUSES) {
             CampusesScreen(navController = navController)
        }
    }
}
