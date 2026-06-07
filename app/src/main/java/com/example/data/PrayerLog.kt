package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "prayer_logs")
data class PrayerLog(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val mosqueName: String,
    val prayerName: String, // "Sabah", "Öğle", "İkindi", "Akşam", "Yatsı", "Cuma"
    val timestamp: Long = System.currentTimeMillis(),
    val isCongregational: Boolean = false,
    val notes: String = ""
)
