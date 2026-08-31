package com.example

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.example.data.local.AppDatabase
import com.example.data.local.RelapseEntry
import com.example.data.repository.HabitRepository
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import java.util.Calendar

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

  private lateinit var db: AppDatabase
  private lateinit var repository: HabitRepository

  @Before
  fun setup() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    db = Room.inMemoryDatabaseBuilder(context, AppDatabase::class.java)
      .allowMainThreadQueries()
      .build()
    repository = HabitRepository(db.trackerDao())
  }

  @After
  fun tearDown() {
    db.close()
  }

  @Test
  fun `read string from context`() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val appName = context.getString(R.string.app_name)
    assertEquals("Sankalp", appName)
  }

  @Test
  fun `verify monthly relapse tracking and statistics`() = runBlocking {
    val cal = Calendar.getInstance()
    val year = cal.get(Calendar.YEAR)
    val month = cal.get(Calendar.MONTH)

    // Insert 2 slips in current month
    val slip1 = RelapseEntry(
      timestamp = cal.timeInMillis,
      trigger = "Late Night / Der Raat",
      location = "Bedroom",
      mood = "Bored",
      notes = "Phone on bed"
    )
    db.trackerDao().insertRelapse(slip1)

    val summary = repository.getMonthSummary(year, month).first()
    assertEquals(1, summary.totalRelapses)
    assertEquals(1, summary.triggerCounts["Late Night / Der Raat"])
    assertTrue(summary.cleanPercentage <= 100)
    assertNotNull(summary.title)
  }
}

