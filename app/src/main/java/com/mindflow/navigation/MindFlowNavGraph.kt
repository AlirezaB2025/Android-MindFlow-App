package com.mindflow.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.mindflow.presentation.auth.LoginScreen
import com.mindflow.presentation.auth.RegisterScreen
import com.mindflow.presentation.crisis.CrisisScreen
import com.mindflow.presentation.main.MainScaffold
import com.mindflow.presentation.onboarding.OnboardingScreen
import com.mindflow.presentation.splash.SplashScreen

@Composable
fun MindFlowNavGraph(
    modifier: Modifier = Modifier,
) {
    val navController = rememberNavController()

    NavHost(
        modifier = modifier,
        navController = navController,
        startDestination = Routes.Splash,
    ) {
        composable(Routes.Splash) {
            SplashScreen(
                onNavigate = { route ->
                    navController.navigate(route) {
                        popUpTo(Routes.Splash) { inclusive = true }
                    }
                },
            )
        }

        composable(Routes.Onboarding) {
            OnboardingScreen(
                onFinished = {
                    navController.navigate(Routes.Login) {
                        popUpTo(Routes.Onboarding) { inclusive = true }
                    }
                },
            )
        }

        composable(Routes.Login) {
            LoginScreen(
                onGoToRegister = { navController.navigate(Routes.Register) },
                onLoggedIn = {
                    navController.navigate(Routes.Main) {
                        popUpTo(Routes.Login) { inclusive = true }
                    }
                },
            )
        }

        composable(Routes.Register) {
            RegisterScreen(
                onGoToLogin = { navController.popBackStack() },
                onRegistered = {
                    navController.navigate(Routes.Main) {
                        popUpTo(Routes.Register) { inclusive = true }
                    }
                },
            )
        }

        composable(Routes.Main) {
            MainScaffold(
                onOpenCrisis = { navController.navigate(Routes.Crisis) },
            )
        }

        composable(Routes.Crisis) {
            CrisisScreen(onBack = { navController.popBackStack() })
        }
    }
}

