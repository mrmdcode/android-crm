package com.mrmdcode.crm.ui.navigation

sealed class Destination(val route: String) {
    data object CustomerList : Destination("customer_list")
    data object AddCustomer : Destination("customer_add")

    data object CustomerDetail : Destination("customer_detail/{customerId}") {
        fun createRoute(customerId: Long) = "customer_detail/$customerId"
    }

    data object EditCustomer : Destination("customer_edit/{customerId}") {
        fun createRoute(customerId: Long) = "customer_edit/$customerId"
    }
}
