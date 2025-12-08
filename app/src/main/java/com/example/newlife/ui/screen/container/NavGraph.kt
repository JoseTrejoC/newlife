package com.example.newlife.ui.screen.container

sealed class NavGraph(val route: String) {
    data object Login : NavGraph("login_screen")
    data object Register : NavGraph("register_screen")
    data object Recover : NavGraph("recover_screen")
    data object Main : NavGraph("main_screen")
}
