package com.dma.studentapplication.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.List
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dma.studentapplication.model.QuizResultEntity
import com.dma.studentapplication.ui.theme.Amber
import com.dma.studentapplication.ui.theme.DarkBg
import com.dma.studentapplication.ui.theme.DarkCard
import com.dma.studentapplication.ui.theme.DarkElevated
import com.dma.studentapplication.ui.theme.NeonGreen
import com.dma.studentapplication.ui.theme.NeonGreenContainer
import com.dma.studentapplication.ui.theme.TextPrimary
import com.dma.studentapplication.ui.theme.TextSecondary
import com.dma.studentapplication.ui.theme.WrongRed
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

internal fun String.toTopicDisplayName(): String = when (replace(".json", "")) {
    "pl"        -> "Premier League"
    "ucl"       -> "Champions League"
    "worldcup"  -> "World Cup"
    "sarcastic" -> "Haha League"
    else -> replace(".json", "").replace("_", " ")
        .split(" ").joinToString(" ") { w -> w.replaceFirstChar { it.uppercase() } }
}

@Composable
fun HistoryScreen(
    historyItems: List<QuizResultEntity>,
    selectedTopic: String?,
    onTopicSelected: (String?) -> Unit,
    onItemClick: (QuizResultEntity) -> Unit,
    onBackClick: () -> Unit
) {
    val dateFormat = remember { SimpleDateFormat("dd MMM yyyy, HH:mm", Locale.getDefault()) }
    val topics = listOf("All", "Activity & Intent", "Jetpack Compose", "Kotlin", "ViewModel & Room",
        "Premier League", "Champions League", "World Cup", "Haha League")
    var showFilterMenu by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBg)
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(20.dp))

        // ── Header row ─────────────────────────────────────────
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Back",
                modifier = Modifier
                    .size(22.dp)
                    .clickable { onBackClick() },
                tint = NeonGreen
            )

            Spacer(Modifier.width(14.dp))

            Text(
                text = "HISTORY",
                fontSize = 22.sp,
                fontWeight = FontWeight.Black,
                color = TextPrimary,
                letterSpacing = 2.sp,
                modifier = Modifier.weight(1f)
            )

            Box {
                IconButton(onClick = { showFilterMenu = true }) {
                    Icon(
                        imageVector = Icons.Default.List,
                        contentDescription = "Filter",
                        tint = TextSecondary,
                        modifier = Modifier.size(22.dp)
                    )
                }
                DropdownMenu(
                    expanded = showFilterMenu,
                    onDismissRequest = { showFilterMenu = false },
                    modifier = Modifier.background(DarkCard)
                ) {
                    topics.forEach { topic ->
                        val isSelected = (topic == "All" && selectedTopic == null) || topic == selectedTopic
                        DropdownMenuItem(
                            text = {
                                Text(
                                    text = topic,
                                    color = if (isSelected) NeonGreen else TextPrimary,
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                    fontSize = 14.sp
                                )
                            },
                            onClick = {
                                onTopicSelected(if (topic == "All") null else topic)
                                showFilterMenu = false
                            }
                        )
                    }
                }
            }
        }

        Spacer(Modifier.height(8.dp))

        if (selectedTopic != null) {
            Box(
                modifier = Modifier
                    .background(NeonGreenContainer, RoundedCornerShape(6.dp))
                    .padding(horizontal = 10.dp, vertical = 3.dp)
                    .align(Alignment.Start)
            ) {
                Text(
                    text = selectedTopic.uppercase(),
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    color = NeonGreen,
                    letterSpacing = 1.sp
                )
            }
            Spacer(Modifier.height(8.dp))
        }

        Spacer(Modifier.height(12.dp))

        // ── List or empty state ─────────────────────────────────
        if (historyItems.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(text = "📋", fontSize = 40.sp)
                    Spacer(Modifier.height(12.dp))
                    Text(
                        text = if (selectedTopic == null) "No history yet" else "No history for $selectedTopic",
                        color = TextSecondary,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                contentPadding = PaddingValues(bottom = 16.dp)
            ) {
                items(historyItems) { item ->
                    HistoryItem(
                        item = item,
                        formattedDate = dateFormat.format(Date(item.timestamp)),
                        onClick = { onItemClick(item) }
                    )
                }
            }
        }
    }
}

@Composable
fun HistoryItem(
    item: QuizResultEntity,
    formattedDate: String,
    onClick: () -> Unit
) {
    val pct = item.score.toFloat() / item.totalQuestions.coerceAtLeast(1)
    val scoreColor = when {
        pct >= 0.8f -> NeonGreen
        pct >= 0.5f -> Amber
        else        -> WrongRed
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = DarkCard)
    ) {
        Row(
            modifier = Modifier
                .padding(horizontal = 18.dp, vertical = 14.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = item.topic.toTopicDisplayName().uppercase(),
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary,
                    letterSpacing = 0.5.sp
                )
                Spacer(Modifier.height(3.dp))
                Text(
                    text = formattedDate,
                    fontSize = 12.sp,
                    color = TextSecondary
                )
            }

            Surface(
                color = DarkElevated,
                shape = RoundedCornerShape(10.dp)
            ) {
                Text(
                    text = "${item.score}/${item.totalQuestions}",
                    color = scoreColor,
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
                    fontWeight = FontWeight.Black,
                    fontSize = 15.sp
                )
            }
        }
    }
}
