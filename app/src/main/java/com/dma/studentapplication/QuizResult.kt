package com.dma.studentapplication

import com.dma.studentapplication.model.Question

data class QuizResult(
    val question: Question,
    val selectedIndex: Int
)
