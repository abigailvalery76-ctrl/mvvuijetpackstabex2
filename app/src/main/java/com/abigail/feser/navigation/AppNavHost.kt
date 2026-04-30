package com.abigail.feser.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.SportsSoccer
import androidx.compose.material.icons.filled.Group
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.abigail.feser.ui.theme.screens.dashboard.DashboardScreen
import com.abigail.feser.ui.theme.screens.homescreen.Homescreen
import com.abigail.feser.ui.theme.screens.intentscreen.Intentscreen
import com.abigail.feser.ui.theme.screens.loginscreen.Loginscreen
import com.abigail.feser.ui.theme.screens.registrationscreen.Registerscreen
import com.abigail.feser.ui.theme.screens.splash.Splashscreen
import com.abigail.feser.ui.theme.screens.lists.CustomListScreen
import com.abigail.feser.ui.theme.screens.lists.SimpleListScreen
import com.abigail.feser.ui.theme.screens.history.HistoryScreen
import com.abigail.feser.ui.theme.screens.store.StoreScreen
import com.abigail.feser.ui.theme.screens.coaches.CoachScreen
import com.abigail.feser.ui.theme.screens.profiles.ProfileSelectionScreen
import com.abigail.feser.ui.theme.MufcBlack
import com.abigail.feser.ui.theme.MufcRed
import com.abigail.feser.ui.theme.MufcWhite
import com.abigail.feser.ui.theme.MufcYellow

sealed class BottomNavItem(val route: String, val icon: ImageVector, val label: String) {
    object Home : BottomNavItem(ROUTE_CONTACT, Icons.Default.Home, "Home")
    object Squad : BottomNavItem(ROUTE_SQUAD, Icons.Default.Group, "Squad")
    object Matches : BottomNavItem(ROUTE_MATCHES, Icons.Default.SportsSoccer, "Matches")
    object Store : BottomNavItem(ROUTE_STORE, Icons.Default.ShoppingCart, "Store")
}

@Composable
fun AppNavHost(modifier: Modifier = Modifier,
               navController: NavHostController = rememberNavController(),
               startDestination: String = ROUTE_SPLASH
) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    val showBottomBar = currentDestination?.route?.contains(ROUTE_CONTACT) == true || 
                       currentDestination?.route in listOf(ROUTE_SQUAD, ROUTE_MATCHES, ROUTE_STORE, ROUTE_HISTORY, ROUTE_COACHES)

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NavigationBar(
                    containerColor = MufcBlack,
                    contentColor = MufcWhite
                ) {
                    val items = listOf(
                        BottomNavItem.Home,
                        BottomNavItem.Squad,
                        BottomNavItem.Matches,
                        BottomNavItem.Store
                    )
                    items.forEach { item ->
                        NavigationBarItem(
                            icon = { Icon(item.icon, contentDescription = item.label) },
                            label = { Text(item.label) },
                            selected = currentDestination?.hierarchy?.any { it.route?.contains(item.route) == true } == true,
                            onClick = {
                                navController.navigate(item.route) {
                                    popUpTo(navController.graph.startDestinationId) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = MufcYellow,
                                selectedTextColor = MufcYellow,
                                unselectedIconColor = MufcWhite,
                                unselectedTextColor = MufcWhite,
                                indicatorColor = MufcRed
                            )
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            modifier = Modifier.padding(innerPadding),
            startDestination = startDestination
        ) {
            composable(ROUTE_HOME) {
                Homescreen(navController = navController)
            }
            composable(ROUTE_LOGIN) {
                Loginscreen(navController = navController)
            }
            composable(ROUTE_REGISTER) {
                Registerscreen(navController = navController)
            }
            composable(ROUTE_INTENT) {
                Intentscreen(navController = navController)
            }
            composable(ROUTE_SPLASH) {
                Splashscreen(navController = navController)
            }
            composable(ROUTE_PROFILES) {
                ProfileSelectionScreen(navController = navController)
            }
            composable(
                route = "$ROUTE_CONTACT/{name}",
                arguments = listOf(navArgument("name") { type = NavType.StringType })
            ) { backStackEntry ->
                val name = backStackEntry.arguments?.getString("name") ?: "Abigail"
                DashboardScreen(navController = navController, firstName = name)
            }
            composable(ROUTE_CONTACT) {
                DashboardScreen(navController = navController, firstName = "Abigail")
            }
            composable(ROUTE_ABOUT) {
                SimpleListScreen(navController = navController)
            }
            composable(ROUTE_ITEM) {
                CustomListScreen(navController = navController)
            }
            composable(ROUTE_HISTORY) {
                HistoryScreen(navController = navController)
            }
            composable(ROUTE_STORE) {
                StoreScreen(navController = navController)
            }
            composable(ROUTE_SQUAD) {
                SimpleListScreen(navController = navController)
            }
            composable(ROUTE_MATCHES) {
                CustomListScreen(navController = navController)
            }
            composable(ROUTE_COACHES) {
                CoachScreen(navController = navController)
            }
        }
    }
}
