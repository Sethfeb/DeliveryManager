package com.deliverytracker.app.data

import androidx.room.Entity
import androidx.room.PrimaryKey

/** 배달 플랫폼 구분 */
enum class Platform {
    BAEMIN,
    COUPANG
}

/**
 * 배달 기록 엔티티.
 * 수입(원), 이동거리(km), 배달 건수, 날짜, 플랫폼.
 */
@Entity(tableName = "delivery_records")
data class DeliveryRecord(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val platform: Platform,
    val dateMillis: Long,
    val incomeWon: Int,
    val distanceKm: Double,
    val deliveryCount: Int,
    val memo: String = ""
)
