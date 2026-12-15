package com.princeai.app.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.princeai.app.ui.screens.ChatScreen
import com.princeai.app.ui.screens.HomeScreen
import com.princeai.app.ui.screens.ModulesScreen
import com.princeai.app.ui.screens.SettingsScreen
import com.princeai.app.ui.screens.SplashScreen
import com.princeai.app.ui.theme.PrinceColors

private const val SPLASH = "splash"

enum class Tab(val route: String, val label: String, val icon: ImageVector) {
    Home("home", "Home", Icons.Filled.Home),
    Chat("chat", "Chat", Icons.Filled.Chat),
    Modules("modules", "Modules", Icons.Filled.Psychology),
    Settings("settings", "Settings", Icons.Filled.Settings)
}

@Composable
fun AppNav() {
    val nav = rememberNavController()
    val entry by nav.currentBackStackEntryAsState()
    val current = entry?.destination?.route

    Scaffold(
        containerColor = PrinceColors.Black,
        bottomBar = {
            if (current != null && current != SPLASH) {
                NavigationBar(containerColor = PrinceColors.Navy) {
                    Tab.values().forEach { tab ->
                        NavigationBarItem(
                            selected = current == tab.route,
                            onClick = {
                                nav.navigate(tab.route) {
                                    popUpTo(nav.graph.findStartDestination().id) { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = { Icon(tab.icon, contentDescription = tab.label) },
                            label = { Text(tab.label) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = PrinceColors.Black,
                                indicatorColor = PrinceColors.Neon,
                                unselectedIconColor = PrinceColors.Muted,
                                selectedTextColor = PrinceColors.Neon,
                                unselectedTextColor = PrinceColors.Muted
                            )
                        )
                    }
                }
            }
        }
    ) { padding ->
        NavHost(
            navController = nav,
            startDestination = SPLASH,
            modifier = Modifier.padding(padding)
        ) {
            composable(SPLASH) {
                SplashScreen(onDone = {
                    nav.navigate(Tab.Home.route) { popUpTo(SPLASH) { inclusive = true } }
                })
            }
            composable(Tab.Home.route) { HomeScreen() }
            composable(Tab.Chat.route) { ChatScreen() }
            composable(Tab.Modules.route) { ModulesScreen() }
            composable(Tab.Settings.route) { SettingsScreen() }
        }
    }
}
