package com.mrmdcode.crm.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.mrmdcode.crm.data.Customer
import com.mrmdcode.crm.data.CustomerRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class CustomerDetailViewModel(
    private val repository: CustomerRepository,
    customerId: Long
) : ViewModel() {

    val customer: StateFlow<Customer?> = repository.getCustomer(customerId)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    fun deleteCustomer(customer: Customer, onDeleted: () -> Unit) {
        viewModelScope.launch {
            repository.deleteCustomer(customer)
            onDeleted()
        }
    }

    class Factory(
        private val repository: CustomerRepository,
        private val customerId: Long
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T =
            CustomerDetailViewModel(repository, customerId) as T
    }
}
