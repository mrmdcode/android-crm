package com.mrmdcode.crm

import android.app.Application
import com.mrmdcode.crm.data.AppDatabase
import com.mrmdcode.crm.data.CustomerRepository

class CrmApplication : Application() {

    private val database by lazy { AppDatabase.getInstance(this) }
    val repository by lazy { CustomerRepository(database.customerDao()) }
}
