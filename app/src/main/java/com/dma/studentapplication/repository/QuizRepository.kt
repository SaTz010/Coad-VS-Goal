package com.dma.studentapplication.repository

import com.dma.studentapplication.database.QuizDao
import com.dma.studentapplication.model.QuizResultEntity
import kotlinx.coroutines.flow.Flow

class QuizRepository(private val quizDao: QuizDao) {
    suspend fun insertResult(result: QuizResultEntity) {
        quizDao.insertResult(result)
    }

    fun getAllResults(): Flow<List<QuizResultEntity>> {
        return quizDao.getAllResults()
    }

    fun getResultsByTopic(topic: String): Flow<List<QuizResultEntity>> {
        return quizDao.getResultsByTopic(topic)
    }

    suspend fun getResultById(id: Int): QuizResultEntity? {
        return quizDao.getResultById(id)
    }
}
