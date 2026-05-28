package com.dma.studentapplication.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.dma.studentapplication.QuizResult
import com.dma.studentapplication.model.QuizResultEntity
import com.dma.studentapplication.model.UserAnswer
import com.dma.studentapplication.repository.QuizRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

class QuizViewModel(private val repository: QuizRepository) : ViewModel() {

    val allHistory: StateFlow<List<QuizResultEntity>> = repository.getAllResults()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())



        
    fun saveQuizResult(topic: String, results: List<QuizResult>) {
        viewModelScope.launch {
            val userAnswers = results.map { result ->
                UserAnswer(
                    question = result.question.questionText,
                    selectedAnswer = result.question.options[result.selectedIndex],
                    correctAnswer = result.question.options[result.question.correctAnswerIndex],
                    isCorrect = result.selectedIndex == result.question.correctAnswerIndex
                )
            }

            val score = userAnswers.count { it.isCorrect }
            val answersJson = Json.encodeToString(userAnswers)

            val entity = QuizResultEntity(
                topic = topic,
                timestamp = System.currentTimeMillis(),
                score = score,
                totalQuestions = results.size,
                answersJson = answersJson
            )
            repository.insertResult(entity)
        }
    }
}

class QuizViewModelFactory(private val repository: QuizRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(QuizViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return QuizViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
