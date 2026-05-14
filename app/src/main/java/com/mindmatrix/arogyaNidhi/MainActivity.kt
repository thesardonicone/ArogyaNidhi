package com.mindmatrix.arogyaNidhi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.*
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.hilt.navigation.compose.hiltViewModel
import com.mindmatrix.arogyaNidhi.ui.Screen
import com.mindmatrix.arogyaNidhi.ui.screens.*
import com.mindmatrix.arogyaNidhi.ui.theme.ArogyaNidhiTheme
import com.mindmatrix.arogyaNidhi.viewmodel.QuizViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ArogyaNidhiTheme {
                ArogyaNidhiNavHost()
            }
        }
    }
}

@Composable
fun ArogyaNidhiNavHost() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Screen.Splash.route) {
        composable(Screen.Splash.route) {
            SplashScreen(onFinished = {
                navController.navigate(Screen.Home.route) {
                    popUpTo(Screen.Splash.route) { inclusive = true }
                }
            })
        }

        composable(Screen.Home.route) {
            HomeScreen(
                onStartQuiz = { navController.navigate(Screen.Quiz.route) },
                onViewSchemes = { navController.navigate(Screen.AllSchemes.route) },
                onFindHospitals = { navController.navigate(Screen.Hospitals.route) }
            )
        }

        composable(Screen.Quiz.route) {
            // ✅ Get the backstack entry for "quiz" route
            val quizEntry = remember(it) {
                navController.getBackStackEntry(Screen.Quiz.route)
            }
            val viewModel: QuizViewModel = hiltViewModel(quizEntry)

            QuizScreen(
                onResult = {
                    navController.navigate(Screen.Result.route) {
                        popUpTo(Screen.Quiz.route) { inclusive = false }
                    }
                },
                onBack = { navController.popBackStack() },
                viewModel = viewModel
            )
        }

        composable(Screen.Result.route) {
            // ✅ Reuse the SAME ViewModel instance from the quiz backstack entry
            val quizEntry = remember(it) {
                navController.getBackStackEntry(Screen.Quiz.route)
            }
            val viewModel: QuizViewModel = hiltViewModel(quizEntry)

            ResultScreen(
                onRetake = {
                    navController.navigate(Screen.Quiz.route) {
                        popUpTo(Screen.Result.route) { inclusive = true }
                    }
                },
                onViewHospitals = { navController.navigate(Screen.Hospitals.route) },
                viewModel = viewModel
            )
        }

        composable(Screen.Hospitals.route) {
            HospitalScreen(onBack = { navController.popBackStack() })
        }

        composable(Screen.AllSchemes.route) {
            AllSchemesScreen(onBack = { navController.popBackStack() })
        }
    }
}
