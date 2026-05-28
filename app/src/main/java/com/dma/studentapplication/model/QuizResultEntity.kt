package com.dma.studentapplication.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "quiz_results")
data class QuizResultEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val topic: String,
    val timestamp: Long,
    val score: Int,
    val totalQuestions: Int,
    val answersJson: String
)
