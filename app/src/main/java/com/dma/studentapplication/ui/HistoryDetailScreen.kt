package com.dma.studentapplication.ui

import androidx.compose.foundation.background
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
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dma.studentapplication.model.QuizResultEntity
import com.dma.studentapplication.model.UserAnswer
import com.dma.studentapplication.ui.theme.Amber
import com.dma.studentapplication.ui.theme.CorrectGreen
import com.dma.studentapplication.ui.theme.DarkBg
import com.dma.studentapplication.ui.theme.DarkCard
import com.dma.studentapplication.ui.theme.DividerLine
import com.dma.studentapplication.ui.theme.NeonGreen
import com.dma.studentapplication.ui.theme.NeonGreenContainer
import com.dma.studentapplication.ui.theme.OutlineSubtle
import com.dma.studentapplication.ui.theme.TextPrimary
import com.dma.studentapplication.ui.theme.TextSecondary
import com.dma.studentapplication.ui.theme.WrongRed
import kotlinx.serialization.json.Json
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun HistoryDetailScreen(
    quizResult: QuizResultEntity?,
    onBackClick: () -> Unit
) {
    val dateFormat = remember { SimpleDateFormat("dd MMM yyyy · HH:mm", Locale.getDefault()) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBg)
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(horizontal = 24.dp)
    ) {
        Spacer(Modifier.height(20.dp))

        // ── Header ────────────────────────────────────────────
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (quizResult != null) {
                val pct = quizResult.score.toFloat() / quizResult.totalQuestions.coerceAtLeast(1)
                val scoreColor = when {
                    pct >= 0.8f -> NeonGreen
                    pct >= 0.5f -> Amber
                    else        -> WrongRed
                }

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = quizResult.topic.toTopicDisplayName().uppercase(),
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Black,
                        color = TextPrimary,
                        letterSpacing = 1.sp
                    )
                    Spacer(Modifier.height(4.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .background(NeonGreenContainer, RoundedCornerShape(6.dp))
                                .padding(horizontal = 8.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = "${quizResult.score}/${quizResult.totalQuestions}",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Black,
                                color = scoreColor
                            )
                        }
                        Spacer(Modifier.width(8.dp))
                        Text(
                            text = dateFormat.format(Date(quizResult.timestamp)),
                            fontSize = 12.sp,
                            color = TextSecondary
                        )
                    }
                }
            }

            IconButton(onClick = onBackClick) {
                Icon(
                    imageVector = Icons.Default.Close,
                    contentDescription = "Close",
                    tint = TextSecondary,
                    modifier = Modifier.size(20.dp)
                )
            }
        }

        Spacer(Modifier.height(16.dp))
        HorizontalDivider(color = DividerLine, thickness = 1.dp)
        Spacer(Modifier.height(16.dp))

        // ── Answer list ───────────────────────────────────────
        if (quizResult != null) {
            val userAnswers = remember(quizResult.answersJson) {
                Json.decodeFromString<List<UserAnswer>>(quizResult.answersJson)
            }

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                contentPadding = PaddingValues(bottom = 20.dp)
            ) {
                items(userAnswers) { answer ->
                    DetailAnswerItem(answer = answer)
                }
            }
        }
    }
}

@Composable
private fun DetailAnswerItem(answer: UserAnswer) {
    val borderColor = if (answer.isCorrect) CorrectGreen else WrongRed

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(DarkCard, RoundedCornerShape(12.dp))
    ) {
        // Left accent bar only — no colored card background
        Box(
            modifier = Modifier
                .width(4.dp)
                .height(if (answer.isCorrect) 72.dp else 96.dp)
                .background(
                    borderColor,
                    RoundedCornerShape(topStart = 12.dp, bottomStart = 12.dp)
                )
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 14.dp, vertical = 12.dp)
        ) {
            // Status badge
            Box(
                modifier = Modifier
                    .background(
                        if (answer.isCorrect) CorrectGreen.copy(alpha = 0.1f)
                        else WrongRed.copy(alpha = 0.1f),
                        RoundedCornerShape(4.dp)
                    )
                    .padding(horizontal = 7.dp, vertical = 2.dp)
            ) {
                Text(
                    text = if (answer.isCorrect) "CORRECT" else "WRONG",
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    color = borderColor,
                    letterSpacing = 0.5.sp
                )
            }

            Spacer(Modifier.height(6.dp))

            // Question
            Text(
                text = answer.question,
                fontWeight = FontWeight.SemiBold,
                fontSize = 13.sp,
                color = TextPrimary,
                lineHeight = 19.sp
            )

            Spacer(Modifier.height(6.dp))

            // Correct answer — always in dark readable color
            Text(
                text = "✓  ${answer.correctAnswer}",
                fontSize = 12.sp,
                color = CorrectGreen,
                fontWeight = FontWeight.Medium
            )

            // Wrong answer — only show if incorrect
            if (!answer.isCorrect) {
                Spacer(Modifier.height(2.dp))
                Text(
                    text = "✗  ${answer.selectedAnswer}",
                    fontSize = 12.sp,
                    color = WrongRed,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}
