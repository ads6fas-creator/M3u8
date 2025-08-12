package com.example.m3ulinkmanager.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.*

@Entity(tableName = "m3u_links")
data class M3uLink(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val url: String,
    val expiryDate: Date
)
