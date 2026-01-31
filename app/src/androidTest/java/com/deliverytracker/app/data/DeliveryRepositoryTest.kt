package com.deliverytracker.app.data

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.deliverytracker.app.repository.DeliveryRepository
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import java.util.Calendar

@RunWith(AndroidJUnit4::class)
class DeliveryRepositoryTest {

    private lateinit var db: DeliveryDatabase
    private lateinit var repo: DeliveryRepository

    @Before
    fun setup() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        db = Room.inMemoryDatabaseBuilder(context, DeliveryDatabase::class.java)
            .allowMainThreadQueries()
            .build()
        repo = DeliveryRepository(db.deliveryDao())
    }

    @After
    fun tearDown() {
        db.close()
    }

    @Test
    fun insertAndGetAll_orderByDateDesc() = runBlocking {
        val cal = Calendar.getInstance()
        cal.set(2025, Calendar.JANUARY, 15, 0, 0, 0)
        cal.set(Calendar.MILLISECOND, 0)
        val t1 = cal.timeInMillis
        cal.set(2025, Calendar.JANUARY, 20, 0, 0, 0)
        cal.set(Calendar.MILLISECOND, 0)
        val t2 = cal.timeInMillis

        repo.insert(DeliveryRecord(platform = Platform.BAEMIN, dateMillis = t1, incomeWon = 10000, distanceKm = 5.0, deliveryCount = 3))
        repo.insert(DeliveryRecord(platform = Platform.COUPANG, dateMillis = t2, incomeWon = 15000, distanceKm = 7.0, deliveryCount = 5))

        val list = repo.allRecordsOrderedByDate().first()
        assertEquals(2, list.size)
        assertEquals(t2, list[0].dateMillis)
        assertEquals(15000, list[0].incomeWon)
        assertEquals(t1, list[1].dateMillis)
    }

    @Test
    fun getTotalIncomeBetween_sumCorrect() = runBlocking {
        val cal = Calendar.getInstance()
        cal.set(2025, Calendar.JANUARY, 10, 12, 0, 0)
        cal.set(Calendar.MILLISECOND, 0)
        val inside = cal.timeInMillis
        cal.set(2025, Calendar.JANUARY, 1, 0, 0, 0)
        cal.set(Calendar.MILLISECOND, 0)
        val start = cal.timeInMillis
        cal.set(2025, Calendar.JANUARY, 31, 23, 59, 59)
        cal.set(Calendar.MILLISECOND, 999)
        val end = cal.timeInMillis

        repo.insert(DeliveryRecord(platform = Platform.BAEMIN, dateMillis = inside, incomeWon = 20000, distanceKm = 10.0, deliveryCount = 4))
        val total = repo.getTotalIncomeBetween(start, end)
        assertEquals(20000, total)
    }

    @Test
    fun getTotalDistanceBetween_sumCorrect() = runBlocking {
        val now = System.currentTimeMillis()
        repo.insert(DeliveryRecord(platform = Platform.BAEMIN, dateMillis = now, incomeWon = 0, distanceKm = 3.5, deliveryCount = 1))
        repo.insert(DeliveryRecord(platform = Platform.COUPANG, dateMillis = now, incomeWon = 0, distanceKm = 2.5, deliveryCount = 1))
        val from = now - 86400000
        val to = now + 86400000
        val total = repo.getTotalDistanceBetween(from, to)
        assertEquals(6.0, total, 0.001)
    }

    @Test
    fun delete_removesRecord() = runBlocking {
        val now = System.currentTimeMillis()
        val r = DeliveryRecord(platform = Platform.BAEMIN, dateMillis = now, incomeWon = 5000, distanceKm = 2.0, deliveryCount = 1)
        val id = repo.insert(r)
        val record = r.copy(id = id)
        val listBefore = repo.allRecordsOrderedByDate().first()
        assertEquals(1, listBefore.size)
        repo.delete(record)
        val listAfter = repo.allRecordsOrderedByDate().first()
        assertEquals(0, listAfter.size)
    }
}
