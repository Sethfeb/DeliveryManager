package com.deliverytracker.app.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface DeliveryDao {

    @Insert
    suspend fun insert(record: DeliveryRecord): Long

    @Delete
    suspend fun delete(record: DeliveryRecord)

    @Query("SELECT * FROM delivery_records ORDER BY dateMillis DESC, id DESC")
    fun getAllOrderedByDate(): Flow<List<DeliveryRecord>>

    @Query("SELECT * FROM delivery_records WHERE dateMillis BETWEEN :fromMillis AND :toMillis ORDER BY dateMillis DESC")
    fun getBetweenDates(fromMillis: Long, toMillis: Long): Flow<List<DeliveryRecord>>

    @Query("SELECT COALESCE(SUM(incomeWon), 0) FROM delivery_records WHERE dateMillis BETWEEN :fromMillis AND :toMillis")
    suspend fun getTotalIncomeBetween(fromMillis: Long, toMillis: Long): Int

    @Query("SELECT COALESCE(SUM(distanceKm), 0.0) FROM delivery_records WHERE dateMillis BETWEEN :fromMillis AND :toMillis")
    suspend fun getTotalDistanceBetween(fromMillis: Long, toMillis: Long): Double

    @Query("SELECT COALESCE(SUM(deliveryCount), 0) FROM delivery_records WHERE dateMillis BETWEEN :fromMillis AND :toMillis")
    suspend fun getTotalCountBetween(fromMillis: Long, toMillis: Long): Int

    @Query("SELECT platform as platformName, COALESCE(SUM(incomeWon), 0) as total FROM delivery_records WHERE dateMillis BETWEEN :fromMillis AND :toMillis GROUP BY platform")
    suspend fun getIncomeByPlatformBetween(fromMillis: Long, toMillis: Long): List<PlatformSumRow>
}

/** DAO 쿼리 결과용. platform은 DB에 문자열로 저장됨. */
data class PlatformSumRow(val platformName: String, val total: Int)
