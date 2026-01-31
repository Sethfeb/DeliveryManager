package com.deliverytracker.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.deliverytracker.app.data.DeliveryRecord
import com.deliverytracker.app.data.Platform
import com.deliverytracker.app.data.PlatformSumRow
import com.deliverytracker.app.repository.DeliveryRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.Calendar

data class DashboardState(
    val totalIncome: Int = 0,
    val totalDistance: Double = 0.0,
    val totalCount: Int = 0,
    val byPlatform: List<PlatformSumRow> = emptyList(),
    val periodLabel: String = "이번 달"
)

class MainViewModel(private val repository: DeliveryRepository) : ViewModel() {

    val allRecords = repository.allRecordsOrderedByDate()

    private val _dashboardState = MutableStateFlow(DashboardState())
    val dashboardState: StateFlow<DashboardState> = _dashboardState.asStateFlow()

    init {
        loadDashboard()
    }

    fun loadDashboard() {
        viewModelScope.launch {
            val (start, end) = monthRange()
            val income = repository.getTotalIncomeBetween(start, end)
            val distance = repository.getTotalDistanceBetween(start, end)
            val count = repository.getTotalCountBetween(start, end)
            val byPlatform = repository.getIncomeByPlatformBetween(start, end)
            _dashboardState.update {
                it.copy(
                    totalIncome = income,
                    totalDistance = distance,
                    totalCount = count,
                    byPlatform = byPlatform
                )
            }
        }
    }

    private fun monthRange(): Pair<Long, Long> {
        val cal = Calendar.getInstance()
        cal.set(Calendar.DAY_OF_MONTH, 1)
        cal.set(Calendar.HOUR_OF_DAY, 0)
        cal.set(Calendar.MINUTE, 0)
        cal.set(Calendar.SECOND, 0)
        cal.set(Calendar.MILLISECOND, 0)
        val start = cal.timeInMillis
        cal.add(Calendar.MONTH, 1)
        cal.add(Calendar.MILLISECOND, -1)
        val end = cal.timeInMillis
        return start to end
    }

    fun addRecord(
        platform: Platform,
        dateMillis: Long,
        incomeWon: Int,
        distanceKm: Double,
        deliveryCount: Int,
        memo: String
    ) {
        viewModelScope.launch {
            repository.insert(
                DeliveryRecord(
                    platform = platform,
                    dateMillis = dateMillis,
                    incomeWon = incomeWon,
                    distanceKm = distanceKm,
                    deliveryCount = deliveryCount,
                    memo = memo
                )
            )
            loadDashboard()
        }
    }

    fun deleteRecord(record: DeliveryRecord) {
        viewModelScope.launch {
            repository.delete(record)
            loadDashboard()
        }
    }
}

class MainViewModelFactory(private val repository: DeliveryRepository) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass != MainViewModel::class.java) throw IllegalArgumentException("Unknown ViewModel")
        return MainViewModel(repository) as T
    }
}
