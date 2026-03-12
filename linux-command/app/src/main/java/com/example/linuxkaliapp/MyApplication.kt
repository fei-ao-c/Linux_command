package com.example.linuxkaliapp

import android.app.Application
import com.example.linuxkaliapp.data.AppDatabase
import com.example.linuxkaliapp.data.RecordRepository

class MyApplication : Application() {
    val database by lazy { AppDatabase.getDatabase(this) }
    val repository by lazy { RecordRepository(database.recordDao()) }
}
