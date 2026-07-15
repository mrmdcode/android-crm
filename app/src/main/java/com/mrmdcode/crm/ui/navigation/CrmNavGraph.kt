package com.mrmdcode.crm.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.mrmdcode.crm.CrmApplication
import com.mrmdcode.crm.ui.screens.detail.CustomerDetailScreen
import com.mrmdcode.crm.ui.screens.edit.AddEditCustomerScreen
import com.mrmdcode.crm.ui.screens.list.CustomerListScreen

@Composable
fun CrmNavGraph(application: CrmApplication) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Destination.CustomerList.route) {
        composable(Destination.CustomerList.route) {
            CustomerListScreen(
                application = application,
                onCustomerClick = { id ->
                    navController.navigate(Destination.CustomerDetail.createRoute(id))
                },
                onAddClick = {
                    navController.navigate(Destination.AddCustomer.route)
                }
            )
        }
        composable(Destination.AddCustomer.route) {
            AddEditCustomerScreen(
                application = application,
                customerId = null,
                onDone = { navController.popBackStack() },
                onCancel = { navController.popBackStack() }
            )
        }
        composable(
            route = Destination.CustomerDetail.route,
            arguments = listOf(navArgument("customerId") { type = NavType.LongType })
        ) { backStackEntry ->
            val customerId = backStackEntry.arguments?.getLong("customerId") ?: 0L
            CustomerDetailScreen(
                application = application,
                customerId = customerId,
                onEditClick = { navController.navigate(Destination.EditCustomer.createRoute(customerId)) },
                onDeleted = { navController.popBackStack() },
                onBack = { navController.popBackStack() }
            )
        }
        composable(
            route = Destination.EditCustomer.route,
            arguments = listOf(navArgument("customerId") { type = NavType.LongType })
        ) { backStackEntry ->
            val customerId = backStackEntry.arguments?.getLong("customerId") ?: 0L
            AddEditCustomerScreen(
                application = application,
                customerId = customerId,
                onDone = { navController.popBackStack() },
                onCancel = { navController.popBackStack() }
            )
        }
    }
}
