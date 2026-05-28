package com.dma.studentapplication.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dma.studentapplication.QuizResult
import com.dma.studentapplication.ui.theme.Amber
import com.dma.studentapplication.ui.theme.CorrectGreen
import com.dma.studentapplication.ui.theme.DarkBg
import com.dma.studentapplication.ui.theme.DarkCard
import com.dma.studentapplication.ui.theme.NeonGreen
import com.dma.studentapplication.ui.theme.TextPrimary
import com.dma.studentapplication.ui.theme.TextSecondary
import com.dma.studentapplication.ui.theme.WrongRed

private fun String.isAndroidAsset() =
    startsWith("activity") || startsWith("jetpack") || startsWith("kotlin") || startsWith("viewmodel")

private fun formatTime(seconds: Int): String {
    val m = seconds / 60
    val s = seconds % 60
    return "%02d:%02d".format(m, s)
}

private data class GradeInfo(val label: String, val emoji: String, val color: Color)

private fun gradeFor(score: Int, total: Int): GradeInfo {
    val pct = score.toFloat() / total
    return when {
        pct == 1f  -> GradeInfo("PERFECT!",        "🏆", CorrectGreen)
        pct >= 0.8f -> GradeInfo("EXCELLENT!",      "⚡", CorrectGreen)
        pct >= 0.6f -> GradeInfo("GOOD WORK!",      "💪", Amber)
        pct >= 0.4f -> GradeInfo("ALMOST THERE",    "🔥", Amber)
        else        -> GradeInfo("KEEP GOING!",     "📚", WrongRed)
    }
}

@Composable
fun FinishScreen(
    results: List<QuizResult>,
    assetName: String = "",
    durationSeconds: Int = 0,
    onRestart: () -> Unit
) {
    val score = results.count { it.selectedIndex == it.question.correctAnswerIndex }
    val total = results.size
    val accentColor = if (assetName.isAndroidAsset()) NeonGreen else Amber
    val grade = gradeFor(score, total)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBg)
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(32.dp))

        // ── Score ring ────────────────────────────────────────
        Box(
            modifier = Modifier.size(140.dp),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator(
                progress = { score.toFloat() / total.coerceAtLeast(1) },
                modifier = Modifier.size(140.dp),
                color = grade.color,
                trackColor = grade.color.copy(alpha = 0.10f),
                strokeWidth = 9.dp
            )
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "$score",
                    fontSize = 44.sp,
                    fontWeight = FontWeight.Black,
                    color = grade.color,
                    lineHeight = 44.sp
                )
                Text(
                    text = "of $total",
                    fontSize = 13.sp,
                    color = TextSecondary,
                    fontWeight = FontWeight.Medium
                )
            }
        }

        Spacer(Modifier.height(16.dp))

        // ── Grade label ───────────────────────────────────────
        Text(
            text = "${grade.emoji}  ${grade.label}",
            fontSize = 22.sp,
            fontWeight = FontWeight.Black,
            color = grade.color,
            letterSpacing = 1.sp
        )

        Spacer(Modifier.height(4.dp))

        Text(
            text = "QUIZ COMPLETE",
            fontSize = 12.sp,
            color = TextSecondary,
            letterSpacing = 3.sp
        )

        Spacer(Modifier.height(20.dp))

        // ── Score / Time stat strip ───────────────────────────
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(DarkCard, RoundedCornerShape(14.dp))
                .padding(horizontal = 24.dp, vertical = 14.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "SCORE",
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextSecondary,
                    letterSpacing = 1.5.sp
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    text = "$score / $total",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Black,
                    color = grade.color
                )
            }
            Box(
                modifier = Modifier
                    .width(1.dp)
                    .height(32.dp)
                    .background(TextSecondary.copy(alpha = 0.2f))
            )
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "TIME",
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextSecondary,
                    letterSpacing = 1.5.sp
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    text = formatTime(durationSeconds),
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Black,
                    color = accentColor
                )
            }
        }

        Spacer(Modifier.height(20.dp))

        // ── Result breakdown ──────────────────────────────────
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(results) { result ->
                val isCorrect = result.selectedIndex == result.question.correctAnswerIndex
                ResultItem(result = result, isCorrect = isCorrect)
            }
            item { Spacer(Modifier.height(8.dp)) }
        }

        Spacer(Modifier.height(16.dp))

        // ── Restart button ────────────────────────────────────
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(accentColor)
                .clickable { onRestart() },
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "TRY AGAIN",
                fontSize = 16.sp,
                fontWeight = FontWeight.Black,
                color = Color.White,
                letterSpacing = 2.sp
            )
        }

        Spacer(Modifier.height(20.dp))
    }
}

@Composable
private fun ResultItem(result: QuizResult, isCorrect: Boolean) {
    val borderColor = if (isCorrect) CorrectGreen else WrongRed

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(DarkCard, RoundedCornerShape(12.dp))
    ) {
        // Left accent bar only — white card keeps all text readable
        Box(
            modifier = Modifier
                .width(4.dp)
                .height(if (isCorrect) 68.dp else 92.dp)
                .background(
                    borderColor,
                    RoundedCornerShape(topStart = 12.dp, bottomStart = 12.dp)
                )
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 14.dp, vertical = 11.dp)
        ) {
            Text(
                text = result.question.questionText,
                fontWeight = FontWeight.SemiBold,
                fontSize = 13.sp,
                color = TextPrimary,
                lineHeight = 19.sp
            )
            Spacer(Modifier.height(5.dp))
            Text(
                text = "✓  ${result.question.options[result.question.correctAnswerIndex]}",
                fontSize = 12.sp,
                color = CorrectGreen,
                fontWeight = FontWeight.Medium
            )
            if (!isCorrect) {
                Spacer(Modifier.height(2.dp))
                Text(
                    text = "✗  ${result.question.options[result.selectedIndex]}",
                    fontSize = 12.sp,
                    color = WrongRed,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}
