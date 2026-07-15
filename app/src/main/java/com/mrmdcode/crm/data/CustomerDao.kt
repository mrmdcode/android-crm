package com.mrmdcode.crm.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface CustomerDao {

    @Query("SELECT * FROM customers ORDER BY fullName COLLATE NOCASE ASC")
    fun getAll(): Flow<List<Customer>>

    @Query(
        """
        SELECT * FROM customers
        WHERE fullName LIKE '%' || :query || '%'
           OR phone LIKE '%' || :query || '%'
           OR company LIKE '%' || :query || '%'
        ORDER BY fullName COLLATE NOCASE ASC
        """
    )
    fun search(query: String): Flow<List<Customer>>

    @Query("SELECT * FROM customers WHERE id = :id")
    fun getById(id: Long): Flow<Customer?>

    @Insert
    suspend fun insert(customer: Customer): Long

    @Update
    suspend fun update(customer: Customer)

    @Delete
    suspend fun delete(customer: Customer)
}
