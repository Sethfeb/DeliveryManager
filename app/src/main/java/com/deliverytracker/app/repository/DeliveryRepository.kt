package com.deliverytracker.app.repository

import com.deliverytracker.app.data.DeliveryDao
import com.deliverytracker.app.data.DeliveryRecord
import com.deliverytracker.app.data.Platform
import com.deliverytracker.app.data.PlatformSumRow
import kotlinx.coroutines.flow.Flow

class DeliveryRepository(private val dao: DeliveryDao) {

    fun allRecordsOrderedByDate(): Flow<List<DeliveryRecord>> =
        dao.getAllOrderedByDate()

    fun recordsBetween(fromMillis: Long, toMillis: Long): Flow<List<DeliveryRecord>> =
        dao.getBetweenDates(fromMillis, toMillis)

    suspend fun insert(record: DeliveryRecord): Long = dao.insert(record)

    suspend fun delete(record: DeliveryRecord) = dao.delete(record)

    suspend fun getTotalIncomeBetween(fromMillis: Long, toMillis: Long): Int =
        dao.getTotalIncomeBetween(fromMillis, toMillis)

    suspend fun getTotalDistanceBetween(fromMillis: Long, toMillis: Long): Double =
        dao.getTotalDistanceBetween(fromMillis, toMillis)

    suspend fun getTotalCountBetween(fromMillis: Long, toMillis: Long): Int =
        dao.getTotalCountBetween(fromMillis, toMillis)

    suspend fun getIncomeByPlatformBetween(fromMillis: Long, toMillis: Long): List<PlatformSumRow> =
        dao.getIncomeByPlatformBetween(fromMillis, toMillis)
}
