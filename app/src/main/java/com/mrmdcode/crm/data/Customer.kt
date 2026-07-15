package com.mrmdcode.crm.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "customers")
data class Customer(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val fullName: String,
    val phone: String,
    val email: String = "",
    val company: String = "",
    val address: String = "",
    val notes: String = "",
    val status: CustomerStatus = CustomerStatus.LEAD,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)
