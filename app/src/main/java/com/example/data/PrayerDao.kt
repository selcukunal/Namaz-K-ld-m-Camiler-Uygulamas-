package com.example.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface PrayerDao {
    @Query("SELECT * FROM prayer_logs ORDER BY timestamp DESC")
    fun getAllLogs(): Flow<List<PrayerLog>>

    @Query("SELECT * FROM prayer_logs WHERE mosqueName = :mosqueName ORDER BY timestamp DESC")
    fun getLogsForMosque(mosqueName: String): Flow<List<PrayerLog>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLog(log: PrayerLog)

    @Query("DELETE FROM prayer_logs WHERE id = :id")
    suspend fun deleteLogById(id: Int)

    @Query("DELETE FROM prayer_logs")
    suspend fun deleteAllLogs()
}
