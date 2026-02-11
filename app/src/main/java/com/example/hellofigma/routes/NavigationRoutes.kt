package com.example.hellofigma.routes

sealed class Screen(val route: String) {
    object Opening : Screen("opening")
    object Login : Screen("login")
    object Register : Screen("register")
    object Home : Screen("home")
    object Minimarket : Screen("minimarket")
    object PersonalInfo : Screen("personal_info")
    object StatsPlan : Screen("stats")
    object Results : Screen("results")
    object ProgTrack : Screen("progress")
    object DarkSpots : Screen("dark_spots")
    object Acne : Screen("acne")
    object Eczema : Screen("eczema")
    object Wrinkles : Screen("wrinkles")
    object Camera : Screen("camera")
    object Settings : Screen("settings")
    object Search : Screen("search")
    object Chatbot : Screen("chatbot")
    object Wishlist : Screen("wishlist")
    object WebViewer : Screen("webviewer")
}