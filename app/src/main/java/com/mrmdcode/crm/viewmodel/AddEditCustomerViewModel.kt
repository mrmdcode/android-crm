package com.mrmdcode.crm.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.mrmdcode.crm.data.Customer
import com.mrmdcode.crm.data.CustomerRepository
import com.mrmdcode.crm.data.CustomerStatus
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class CustomerFormState(
    val id: Long = 0,
    val fullName: String = "",
    val phone: String = "",
    val email: String = "",
    val company: String = "",
    val address: String = "",
    val notes: String = "",
    val status: CustomerStatus = CustomerStatus.LEAD,
    val nameError: Boolean = false,
    val phoneError: Boolean = false,
    val isEditMode: Boolean = false,
    val isLoading: Boolean = false,
    val isSaved: Boolean = false
)

class AddEditCustomerViewModel(
    private val repository: CustomerRepository,
    private val customerId: Long?
) : ViewModel() {

    private val _uiState = MutableStateFlow(CustomerFormState(isEditMode = customerId != null))
    val uiState: StateFlow<CustomerFormState> = _uiState.asStateFlow()

    init {
        val id = customerId
        if (id != null) {
            viewModelScope.launch {
                repository.getCustomer(id).collect { customer ->
                    customer?.let {
                        _uiState.value = _uiState.value.copy(
                            id = it.id,
                            fullName = it.fullName,
                            phone = it.phone,
                            email = it.email,
                            company = it.company,
                            address = it.address,
                            notes = it.notes,
                            status = it.status
                        )
                    }
                }
            }
        }
    }

    fun onFullNameChange(value: String) {
        _uiState.value = _uiState.value.copy(fullName = value, nameError = false)
    }

    fun onPhoneChange(value: String) {
        _uiState.value = _uiState.value.copy(phone = value, phoneError = false)
    }

    fun onEmailChange(value: String) {
        _uiState.value = _uiState.value.copy(email = value)
    }

    fun onCompanyChange(value: String) {
        _uiState.value = _uiState.value.copy(company = value)
    }

    fun onAddressChange(value: String) {
        _uiState.value = _uiState.value.copy(address = value)
    }

    fun onNotesChange(value: String) {
        _uiState.value = _uiState.value.copy(notes = value)
    }

    fun onStatusChange(value: CustomerStatus) {
        _uiState.value = _uiState.value.copy(status = value)
    }

    fun save() {
        val state = _uiState.value
        val nameError = state.fullName.isBlank()
        val phoneError = state.phone.isBlank()
        if (nameError || phoneError) {
            _uiState.value = state.copy(nameError = nameError, phoneError = phoneError)
            return
        }

        viewModelScope.launch {
            _uiState.value = state.copy(isLoading = true)
            val customer = Customer(
                id = state.id,
                fullName = state.fullName.trim(),
                phone = state.phone.trim(),
                email = state.email.trim(),
                company = state.company.trim(),
                address = state.address.trim(),
                notes = state.notes.trim(),
                status = state.status
            )
            if (state.isEditMode) {
                repository.updateCustomer(customer)
            } else {
                repository.addCustomer(customer)
            }
            _uiState.value = _uiState.value.copy(isLoading = false, isSaved = true)
        }
    }

    class Factory(
        private val repository: CustomerRepository,
        private val customerId: Long?
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T =
            AddEditCustomerViewModel(repository, customerId) as T
    }
}
