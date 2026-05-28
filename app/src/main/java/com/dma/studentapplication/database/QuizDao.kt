package com.dma.studentapplication.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.dma.studentapplication.model.QuizResultEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface QuizDao {
    @Insert
    suspend fun insertResult(result: QuizResultEntity)

    @Query("SELECT * FROM quiz_results ORDER BY timestamp DESC")
    fun getAllResults(): Flow<List<QuizResultEntity>>

    @Query("SELECT * FROM quiz_results WHERE topic = :topic ORDER BY timestamp DESC")
    fun getResultsByTopic(topic: String): Flow<List<QuizResultEntity>>

    @Query("SELECT * FROM quiz_results WHERE id = :id")
    suspend fun getResultById(id: Int): QuizResultEntity?
}
