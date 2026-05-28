package com.dma.studentapplication.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dma.studentapplication.model.QuizResultEntity
import com.dma.studentapplication.repository.QuizRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn

class HistoryViewModel(private val repository: QuizRepository) : ViewModel() {

    private val _filterTopic = MutableStateFlow<String?>(null)
    val filterTopic: StateFlow<String?> = _filterTopic

    @OptIn(ExperimentalCoroutinesApi::class)
    val historyItems: StateFlow<List<QuizResultEntity>> = _filterTopic
        .flatMapLatest { topic ->
            if (topic == null || topic == "All") {
                repository.getAllResults()
            } else {
                repository.getResultsByTopic(topic)
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun setFilterTopic(topic: String?) {
        _filterTopic.value = topic
    }
}
