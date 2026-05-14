package com.mindmatrix.arogyaNidhi.ui

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Home : Screen("home")
    object Quiz : Screen("quiz")
    object Result : Screen("result")
    object SchemeDetail : Screen("scheme_detail/{schemeId}") {
        fun createRoute(schemeId: String) = "scheme_detail/$schemeId"
    }
    object Hospitals : Screen("hospitals")
    object AllSchemes : Screen("all_schemes")
}
