package com.deliverytracker.app.data

import androidx.room.TypeConverter

class Converters {

    @TypeConverter
    fun fromPlatform(value: Platform): String = value.name

    @TypeConverter
    fun toPlatform(value: String): Platform = Platform.valueOf(value)
}
