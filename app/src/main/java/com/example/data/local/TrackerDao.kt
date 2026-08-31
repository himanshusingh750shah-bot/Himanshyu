package com.example.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface TrackerDao {

    // --- Relapses ---
    @Query("SELECT * FROM relapse_entries ORDER BY timestamp DESC")
    fun getAllRelapses(): Flow<List<RelapseEntry>>

    @Query("SELECT * FROM relapse_entries WHERE timestamp >= :startTime AND timestamp <= :endTime ORDER BY timestamp ASC")
    fun getRelapsesBetween(startTime: Long, endTime: Long): Flow<List<RelapseEntry>>

    @Query("SELECT * FROM relapse_entries WHERE timestamp >= :startTime AND timestamp <= :endTime ORDER BY timestamp ASC")
    suspend fun getRelapsesBetweenSync(startTime: Long, endTime: Long): List<RelapseEntry>

    @Query("SELECT * FROM relapse_entries ORDER BY timestamp DESC LIMIT 1")
    fun getLatestRelapse(): Flow<RelapseEntry?>

    @Query("SELECT * FROM relapse_entries ORDER BY timestamp DESC LIMIT 1")
    suspend fun getLatestRelapseSync(): RelapseEntry?

    @Query("SELECT COUNT(*) FROM relapse_entries")
    fun getTotalRelapsesCount(): Flow<Int>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRelapse(entry: RelapseEntry): Long

    @Update
    suspend fun updateRelapse(entry: RelapseEntry)

    @Delete
    suspend fun deleteRelapse(entry: RelapseEntry)

    @Query("DELETE FROM relapse_entries WHERE id = :id")
    suspend fun deleteRelapseById(id: Long)

    // --- Urge Entries ---
    @Query("SELECT * FROM urge_entries ORDER BY timestamp DESC")
    fun getAllUrgeLogs(): Flow<List<UrgeEntry>>

    @Query("SELECT COUNT(*) FROM urge_entries WHERE overcome = 1")
    fun getOvercomeUrgesCount(): Flow<Int>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUrge(entry: UrgeEntry): Long

    // --- Daily Check-ins ---
    @Query("SELECT * FROM daily_checkins ORDER BY timestamp DESC")
    fun getAllCheckIns(): Flow<List<DailyCheckIn>>

    @Query("SELECT * FROM daily_checkins WHERE dateKey = :dateKey LIMIT 1")
    fun getCheckInByDate(dateKey: String): Flow<DailyCheckIn?>

    @Query("SELECT * FROM daily_checkins WHERE dateKey = :dateKey LIMIT 1")
    suspend fun getCheckInByDateSync(dateKey: String): DailyCheckIn?

    @Query("SELECT * FROM daily_checkins WHERE timestamp >= :startTime AND timestamp <= :endTime")
    fun getCheckInsBetween(startTime: Long, endTime: Long): Flow<List<DailyCheckIn>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOrUpdateCheckIn(checkIn: DailyCheckIn)
}
