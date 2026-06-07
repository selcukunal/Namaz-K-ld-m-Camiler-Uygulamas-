package com.example.data

import kotlinx.coroutines.flow.Flow

class PrayerRepository(private val prayerDao: PrayerDao) {
    val allLogs: Flow<List<PrayerLog>> = prayerDao.getAllLogs()

    fun getLogsForMosque(mosqueName: String): Flow<List<PrayerLog>> = prayerDao.getLogsForMosque(mosqueName)

    suspend fun insert(log: PrayerLog) {
        prayerDao.insertLog(log)
    }

    suspend fun deleteById(id: Int) {
        prayerDao.deleteLogById(id)
    }

    suspend fun clearAll() {
        prayerDao.deleteAllLogs()
    }
}
