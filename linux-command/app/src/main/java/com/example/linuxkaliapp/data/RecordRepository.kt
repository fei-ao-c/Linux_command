package com.example.linuxkaliapp.data

import com.example.linuxkaliapp.model.Record
import kotlinx.coroutines.flow.Flow

class RecordRepository(private val recordDao: RecordDao) {
    val allRecords: Flow<List<Record>> = recordDao.getAllRecords()

    suspend fun getRecordById(id: Long): Record? {
        return recordDao.getRecordById(id)
    }

    suspend fun insert(record: Record): Long {
        return recordDao.insertRecord(record)
    }

    suspend fun update(record: Record) {
        recordDao.updateRecord(record)
    }

    suspend fun delete(record: Record) {
        recordDao.deleteRecord(record)
    }

    suspend fun deleteById(id: Long) {
        recordDao.deleteRecordById(id)
    }

    fun searchRecords(query: String): Flow<List<Record>> {
        return recordDao.searchRecords(query)
    }
}
