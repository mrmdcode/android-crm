package com.mrmdcode.crm.data

import kotlinx.coroutines.flow.Flow

class CustomerRepository(private val dao: CustomerDao) {

    fun getCustomers(query: String): Flow<List<Customer>> =
        if (query.isBlank()) dao.getAll() else dao.search(query.trim())

    fun getCustomer(id: Long): Flow<Customer?> = dao.getById(id)

    suspend fun addCustomer(customer: Customer): Long = dao.insert(customer)

    suspend fun updateCustomer(customer: Customer) =
        dao.update(customer.copy(updatedAt = System.currentTimeMillis()))

    suspend fun deleteCustomer(customer: Customer) = dao.delete(customer)
}
