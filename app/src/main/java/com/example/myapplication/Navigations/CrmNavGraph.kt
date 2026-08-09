package com.example.myapplication.Navigations

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.company.crm.navigation.Screen
import com.company.crm.navigation.bottomNavItems

@Composable
fun ComposableCrmMainContainer(
    navController: NavHostController = rememberNavController()
) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val showBottomBar = bottomNavItems.any { it.route == currentRoute }

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NavigationBar {
                    bottomNavItems.forEach { screen ->
                        NavigationBarItem(
                            icon = {
                                Icon(
                                    imageVector = screen.icon!!,
                                    contentDescription = screen.title
                                )
                            },
                            label = { Text(screen.title!!) },
                            selected = currentRoute == screen.route,
                            onClick = {
                                navController.navigate(screen.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        CrmNavGraph(
            navController = navController,
            modifier = Modifier.padding(innerPadding)
        )
    }
}

@Composable
fun CrmNavGraph(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Dashboard.route,
        modifier = modifier
    ) {
        composable(Screen.Dashboard.route) {
            Surface { Text("Dashboard Screen", modifier = Modifier.padding(16.dp)) }
        }

        composable(Screen.Contacts.route) {
            Surface { Text("Contact List Screen", modifier = Modifier.padding(16.dp)) }
        }

        composable(
            route = Screen.ContactDetail.route,
            arguments = listOf(navArgument("contactId") { type = NavType.StringType })
        ) { backStackEntry ->
            val contactId = backStackEntry.arguments?.getString("contactId") ?: ""
            Surface { Text("Contact Detail for $contactId", modifier = Modifier.padding(16.dp)) }
        }

        composable(Screen.Leads.route) {
            Surface { Text("Lead Board Screen", modifier = Modifier.padding(16.dp)) }
        }

        composable(Screen.AddLead.route) {
            Surface { Text("Add Lead Screen", modifier = Modifier.padding(16.dp)) }
        }

        composable(Screen.Deals.route) {
            Surface { Text("Deal Kanban Screen", modifier = Modifier.padding(16.dp)) }
        }
    }
}
