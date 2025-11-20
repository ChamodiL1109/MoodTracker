package com.example.moodtracker.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface MoodDao {
    // This is the method your ViewModel is looking for
    @Query("SELECT * FROM mood_table ORDER BY date DESC")
    fun getAllMoods(): Flow<List<MoodEntryEntity>>

    @Insert
    suspend fun insert(entry: MoodEntryEntity)

    @Delete
    suspend fun delete(entry: MoodEntryEntity)

    @Update
    suspend fun update(entry: MoodEntryEntity)

    @Query("SELECT * FROM mood_table WHERE id = :id")
    fun getMoodById(id: Int): Flow<MoodEntryEntity>
}
    