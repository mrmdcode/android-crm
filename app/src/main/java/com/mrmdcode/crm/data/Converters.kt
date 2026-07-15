package com.mrmdcode.crm.data

import androidx.room.TypeConverter

class Converters {
    @TypeConverter
    fun fromStatus(status: CustomerStatus): String = status.name

    @TypeConverter
    fun toStatus(value: String): CustomerStatus = CustomerStatus.valueOf(value)
}
