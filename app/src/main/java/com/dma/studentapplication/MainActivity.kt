package com.dma.studentapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import com.dma.studentapplication.database.AppDatabase
import com.dma.studentapplication.model.QuizResultEntity
import com.dma.studentapplication.repository.QuizRepository
import com.dma.studentapplication.ui.AndroidTopicScreen
import com.dma.studentapplication.ui.FinishScreen
import com.dma.studentapplication.ui.HistoryDetailScreen
import com.dma.studentapplication.ui.HistoryScreen
import com.dma.studentapplication.ui.MainCategoryScreen
import com.dma.studentapplication.ui.FootballTopicScreen
import com.dma.studentapplication.ui.QuestionScreen
import com.dma.studentapplication.ui.WelcomeScreen
import com.dma.studentapplication.ui.theme.DarkBg
import com.dma.studentapplication.ui.theme.StudentApplicationTheme
import com.dma.studentapplication.viewmodel.QuizViewModel
import com.dma.studentapplication.viewmodel.QuizViewModelFactory

private fun String.toTopicDisplayName(): String = when (replace(".json", "")) {
    "pl"        -> "Premier League"
    "ucl"       -> "Champions League"
    "worldcup"  -> "World Cup"
    "sarcastic" -> "Haha League"
    else -> replace(".json", "").replace("_", " ")
        .split(" ").joinToString(" ") { w -> w.replaceFirstChar { it.uppercase() } }
}

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            StudentApplicationTheme {
                var currentScreen by remember { mutableStateOf("welcome") }
                var selectedAsset by remember { mutableStateOf("") }
                var quizResults by remember { mutableStateOf<List<QuizResult>>(emptyList()) }
                var quizDurationSeconds by remember { mutableStateOf(0) }
                var selectedHistoryItem by remember { mutableStateOf<QuizResultEntity?>(null) }
                
                // Set up ViewModel
                val context = LocalContext.current
                val database = remember { AppDatabase.getDatabase(context) }
                val repository = remember { QuizRepository(database.quizDao()) }
                val quizViewModel: QuizViewModel = viewModel(factory = QuizViewModelFactory(repository))

                // Handle Back Button
                BackHandler(enabled = currentScreen != "welcome") {
                    when (currentScreen) {
                        "main_category" -> currentScreen = "welcome"
                        "android_topics" -> currentScreen = "main_category"
                        "football_topics" -> currentScreen = "main_category"
                        "history" -> {
                            // Go back to the topics screen that led here
                            currentScreen = if (selectedAsset.contains("json")) "android_topics" else "android_topics" // Default fallback
                        }
                        "history_detail" -> currentScreen = "history"
                        "question" -> {
                            currentScreen = if (selectedAsset.startsWith("activity") || selectedAsset.startsWith("jetpack") || selectedAsset.startsWith("kotlin") || selectedAsset.startsWith("viewmodel")) "android_topics" else "football_topics"
                        }
                        "finish" -> {
                            currentScreen = if (selectedAsset.startsWith("activity") || selectedAsset.startsWith("jetpack") || selectedAsset.startsWith("kotlin") || selectedAsset.startsWith("viewmodel")) "android_topics" else "football_topics"
                        }
                        else -> currentScreen = "welcome"
                    }
                }

                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = DarkBg
                ) {
                    when (currentScreen) {
                        "welcome" -> {
                            WelcomeScreen(onGetStarted = { currentScreen = "main_category" })
                        }
                        "main_category" -> {
                            MainCategoryScreen(
                                onAndroidClick = { currentScreen = "android_topics" },
                                onFootballClick = { currentScreen = "football_topics" }
                            )
                        }
                        "android_topics" -> {
                            AndroidTopicScreen(
                                onTopicClick = { assetName ->
                                    selectedAsset = assetName
                                    currentScreen = "question"
                                },
                                onHistoryClick = {
                                    currentScreen = "history"
                                },
                                onBackClick = { currentScreen = "main_category" }
                            )
                        }
                        "football_topics" -> {
                            FootballTopicScreen(
                                onTopicClick = { assetName ->
                                    selectedAsset = assetName
                                    currentScreen = "question"
                                },
                                onHistoryClick = {
                                    currentScreen = "history"
                                },
                                onBackClick = { currentScreen = "main_category" }
                            )
                        }
                        "question" -> {
                            QuestionScreen(
                                assetName = selectedAsset,
                                onFinish = { results, duration ->
                                    quizResults = results
                                    quizDurationSeconds = duration
                                    // Save result to DB
                                    quizViewModel.saveQuizResult(selectedAsset, results)
                                    currentScreen = "finish"
                                }
                            )
                        }
                        "finish" -> {
                            FinishScreen(
                                results = quizResults,
                                assetName = selectedAsset,
                                durationSeconds = quizDurationSeconds,
                                onRestart = {
                                    quizResults = emptyList()
                                    currentScreen = if (selectedAsset.startsWith("activity") || selectedAsset.startsWith("jetpack") || selectedAsset.startsWith("kotlin") || selectedAsset.startsWith("viewmodel")) "android_topics" else "football_topics"
                                }
                            )
                        }
                        "history" -> {
                            val historyItems by quizViewModel.allHistory.collectAsState()
                            var selectedTopicFilter by remember { mutableStateOf<String?>(null) }
                            
                            val filteredHistory = if (selectedTopicFilter == null) {
                                historyItems
                            } else {
                                historyItems.filter {
                                    it.topic.toTopicDisplayName()
                                        .equals(selectedTopicFilter, ignoreCase = true)
                                }
                            }

                            HistoryScreen(
                                historyItems = filteredHistory,
                                selectedTopic = selectedTopicFilter,
                                onTopicSelected = { selectedTopicFilter = it },
                                onItemClick = { item ->
                                    selectedHistoryItem = item
                                    currentScreen = "history_detail"
                                },
                                onBackClick = { 
                                    currentScreen = if (selectedAsset.startsWith("activity") || selectedAsset.startsWith("jetpack") || selectedAsset.startsWith("kotlin") || selectedAsset.startsWith("viewmodel")) "android_topics" else "football_topics"
                                }
                            )
                        }
                        "history_detail" -> {
                            HistoryDetailScreen(
                                quizResult = selectedHistoryItem,
                                onBackClick = { currentScreen = "history" }
                            )
                        }
                    }
                }
            }
        }
    }
}
