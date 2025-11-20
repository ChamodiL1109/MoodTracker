package com.example.moodtracker

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.moodtracker.data.MoodDatabase
import com.example.moodtracker.data.MoodEntryEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map // This is the correct import for .map on Flows
import kotlinx.coroutines.launch

class MoodViewModel(application: Application) : AndroidViewModel(application) {

    // 1. Initialize the Database and DAO
    private val database = MoodDatabase.getDatabase(application)
    private val dao = database.moodDao()

    // 2. Expose the list of moods as a Flow
    val moodList: Flow<List<MoodEntryEntity>> = dao.getAllMoods()

    // 3. Insert a new mood
    fun insertMood(mood: String, note: String) {
        viewModelScope.launch {
            val entry = MoodEntryEntity(
                mood = mood,
                note = note,
                date = System.currentTimeMillis()
            )
            dao.insert(entry)
        }
    }

    // 4. Delete a mood
    fun deleteMood(entry: MoodEntryEntity) {
        viewModelScope.launch {
            dao.delete(entry)
        }
    }

    // 5. Get a specific mood by ID
    fun getMoodById(id: Int): Flow<MoodEntryEntity> {
        return dao.getMoodById(id)
    }

    // 6. Update an existing mood
    fun updateMood(mood: MoodEntryEntity) {
        viewModelScope.launch {
            dao.update(mood)
        }
    }

    // Calculate mood frequency for the last 7 days
    fun getWeeklyStats(): Flow<Map<String, Int>> {
        return moodList.map { list ->
            val sevenDaysAgo = System.currentTimeMillis() - (7L * 24 * 60 * 60 * 1000) // Added 'L' to ensure long calculation

            list.filter { it.date >= sevenDaysAgo }
                .groupingBy { it.mood }
                .eachCount()
        }
    }
}
