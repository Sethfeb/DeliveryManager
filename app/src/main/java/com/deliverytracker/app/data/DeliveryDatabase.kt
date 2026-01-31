package com.deliverytracker.app.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters

@Database(entities = [DeliveryRecord::class], version = 1, exportSchema = false)
@TypeConverters(Converters::class)
abstract class DeliveryDatabase : RoomDatabase() {
    abstract fun deliveryDao(): DeliveryDao
}

object DatabaseProvider {

    @Volatile
    private var instance: DeliveryDatabase? = null

    fun get(context: Context): DeliveryDatabase {
        return instance ?: synchronized(this) {
            instance ?: Room.databaseBuilder(
                context.applicationContext,
                DeliveryDatabase::class.java,
                "delivery_tracker_db"
            ).build().also { instance = it }
        }
    }
}
