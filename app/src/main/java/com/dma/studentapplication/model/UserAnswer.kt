package com.dma.studentapplication.model

import kotlinx.serialization.Serializable

@Serializable
data class UserAnswer(
    val question: String,
    val selectedAnswer: String,
    val correctAnswer: String, // Added this field
    val isCorrect: Boolean
)
