package com.company.crm.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Person
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(val route: String, val title: String? = null, val icon: ImageVector? = null) {
    object Dashboard : Screen("dashboard", "Dashboard", Icons.Default.Home)
    object Contacts : Screen("contacts", "Contacts", Icons.Default.Person)
    object Leads : Screen("leads", "Leads", Icons.Default.List)
    object Deals : Screen("deals", "Deals", Icons.Default.AccountBox)


    object ContactDetail : Screen("contact_detail/{contactId}") {
        fun createRoute(contactId: String) = "contact_detail/$contactId"
    }
    object AddLead : Screen("add_lead")
}

val bottomNavItems = listOf(
    Screen.Dashboard,
    Screen.Contacts,
    Screen.Leads,
    Screen.Deals
)