package com.dma.studentapplication.ui

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dma.studentapplication.R
import com.dma.studentapplication.QuizResult
import com.dma.studentapplication.model.Question
import com.dma.studentapplication.model.QuestionList
import com.dma.studentapplication.ui.theme.Amber
import com.dma.studentapplication.ui.theme.AmberContainer
import com.dma.studentapplication.ui.theme.DarkBg
import com.dma.studentapplication.ui.theme.DarkCard
import com.dma.studentapplication.ui.theme.DarkElevated
import com.dma.studentapplication.ui.theme.NeonGreen
import com.dma.studentapplication.ui.theme.NeonGreenContainer
import com.dma.studentapplication.ui.theme.TextPrimary
import com.dma.studentapplication.ui.theme.TextSecondary
import kotlinx.coroutines.delay
import kotlinx.serialization.json.Json

private fun String.isAndroidAsset() =
    startsWith("activity") || startsWith("jetpack") || startsWith("kotlin") || startsWith("viewmodel")

private fun formatTime(seconds: Int): String {
    val m = seconds / 60
    val s = seconds % 60
    return "%02d:%02d".format(m, s)
}

private fun String.trophyDrawableRes(): Int? = when {
    startsWith("pl")        -> R.drawable.pl
    startsWith("ucl")       -> R.drawable.ucl
    startsWith("worldcup")  -> R.drawable.wc
    startsWith("sarcastic") -> R.drawable.haha
    else                    -> null
}

@Composable
fun QuestionScreen(assetName: String, onFinish: (List<QuizResult>, Int) -> Unit) {
    val context = LocalContext.current
    var questionList by remember { mutableStateOf<List<Question>>(emptyList()) }
    var currentQuestionIndex by remember { mutableStateOf(0) }
    var selectedAnswerIndex by remember { mutableStateOf<Int?>(null) }
    val results = remember { mutableStateListOf<QuizResult>() }
    
    
    var elapsedSeconds by remember { mutableStateOf(0) }




    var showTrophy by remember { mutableStateOf(false) }
    var capturedTime by remember { mutableStateOf(0) }

    val accentColor = if (assetName.isAndroidAsset()) NeonGreen else Amber
    val accentContainer = if (assetName.isAndroidAsset()) NeonGreenContainer else AmberContainer

    LaunchedEffect(assetName) {
        val jsonString = context.assets.open(assetName).bufferedReader().use { it.readText() }
        val decoded = Json.decodeFromString<QuestionList>(jsonString)
        questionList = decoded.questions.shuffled().take(10)
        results.clear()
        elapsedSeconds = 0
        while (true) {
            delay(1000L)
            elapsedSeconds++
        }
    }

    if (questionList.isEmpty()) return

    val currentQuestion = questionList[currentQuestionIndex]
    val animatedProgress by animateFloatAsState(
        targetValue = (currentQuestionIndex + 1).toFloat() / questionList.size.toFloat(),
        animationSpec = tween(400),
        label = "progress"
    )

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

        // ── Progress header ───────────────────────────────────
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Question ${currentQuestionIndex + 1} of ${questionList.size}",
                fontSize = 13.sp,
                color = TextSecondary,
                fontWeight = FontWeight.Medium
            )
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = formatTime(elapsedSeconds),
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = accentColor
                )
                Box(
                    modifier = Modifier
                        .background(accentContainer, RoundedCornerShape(6.dp))
                        .padding(horizontal = 10.dp, vertical = 3.dp)
                ) {
                    Text(
                        text = "${((currentQuestionIndex + 1) * 100 / questionList.size)}%",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = accentColor
                    )
                }
            }
        }

        Spacer(Modifier.height(10.dp))

        LinearProgressIndicator(
            progress = { animatedProgress },
            modifier = Modifier
                .fillMaxWidth()
                .height(3.dp)
                .clip(RoundedCornerShape(2.dp)),
            color = accentColor,
            trackColor = accentColor.copy(alpha = 0.12f)
        )

        Spacer(Modifier.height(28.dp))

        // ── Question card ─────────────────────────────────────
        QuestionCard(
            question = currentQuestion,
            selectedAnswerIndex = selectedAnswerIndex,
            accentColor = accentColor,
            accentContainer = accentContainer,
            onAnswerSelected = { selectedAnswerIndex = it }
        )

        Spacer(Modifier.weight(1f))

        // ── Next / Finish button ──────────────────────────────
        val isAnswered = selectedAnswerIndex != null
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp)
                .clip(RoundedCornerShape(14.dp))
                .background(if (isAnswered) accentColor else DarkElevated)
                .clickable(enabled = isAnswered) {
                    selectedAnswerIndex?.let { index ->
                        results.add(QuizResult(currentQuestion, index))
                    }
                    if (currentQuestionIndex < questionList.size - 1) {
                        currentQuestionIndex++
                        selectedAnswerIndex = null
                    } else {
                        val finalResults = results.toList()
                        val isPerfect = finalResults.all {
                            it.selectedIndex == it.question.correctAnswerIndex
                        }
                        if (isPerfect && assetName.trophyDrawableRes() != null) {
                            capturedTime = elapsedSeconds
                            showTrophy = true
                        } else {
                            onFinish(finalResults, elapsedSeconds)
                        }
                    }
                },
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = if (currentQuestionIndex < questionList.size - 1) "NEXT" else "FINISH",
                fontSize = 15.sp,
                fontWeight = FontWeight.Black,
                color = if (isAnswered) Color.White else TextSecondary,
                letterSpacing = 2.sp
            )
        }

        Spacer(Modifier.height(24.dp))
    }

    if (showTrophy) {
        assetName.trophyDrawableRes()?.let { res ->
            TrophyOverlay(
                imageRes = res,
                accentColor = accentColor,
                onContinue = {
                    showTrophy = false
                    onFinish(results.toList(), capturedTime)
                }
            )
        }
    }
}

@Composable
private fun TrophyOverlay(
    imageRes: Int,
    accentColor: Color,
    onContinue: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.88f)),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 36.dp)
        ) {
            Image(
                painter = painterResource(id = imageRes),
                contentDescription = "Trophy",
                modifier = Modifier.size(220.dp),
                contentScale = ContentScale.Fit
            )

            Spacer(Modifier.height(28.dp))

            Text(
                text = "PERFECT SCORE!",
                fontSize = 30.sp,
                fontWeight = FontWeight.Black,
                color = Color.White,
                letterSpacing = 2.sp,
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(8.dp))

            Text(
                text = "10 out of 10 — absolutely flawless.",
                fontSize = 14.sp,
                color = Color.White.copy(alpha = 0.65f),
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(40.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(accentColor)
                    .clickable { onContinue() },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "SEE MY RESULTS",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Black,
                    color = Color.White,
                    letterSpacing = 2.sp
                )
            }
        }
    }
}

@Composable
private fun QuestionCard(
    question: Question,
    selectedAnswerIndex: Int?,
    accentColor: Color,
    accentContainer: Color,
    onAnswerSelected: (Int) -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(DarkCard, RoundedCornerShape(16.dp))
                .padding(horizontal = 20.dp, vertical = 22.dp)
        ) {
            Text(
                text = question.questionText,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary,
                lineHeight = 27.sp
            )
        }

        Spacer(Modifier.height(16.dp))

        question.options.forEachIndexed { index, option ->
            AnswerItem(
                index = index,
                text = option,
                isSelected = selectedAnswerIndex == index,
                accentColor = accentColor,
                accentContainer = accentContainer,
                onClick = { onAnswerSelected(index) }
            )
            Spacer(Modifier.height(10.dp))
        }
    }
}

@Composable
fun AnswerItem(
    index: Int,
    text: String,
    isSelected: Boolean,
    accentColor: Color = NeonGreen,
    accentContainer: Color = NeonGreenContainer,
    onClick: () -> Unit
) {
    val label = listOf("A", "B", "C", "D").getOrElse(index) { "?" }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(if (isSelected) accentContainer else DarkCard)
            .clickable { onClick() }
            .padding(horizontal = 14.dp, vertical = 13.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(32.dp)
                .background(
                    if (isSelected) accentColor else DarkElevated,
                    CircleShape
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = label,
                fontSize = 12.sp,
                fontWeight = FontWeight.Black,
                color = if (isSelected) Color.White else TextSecondary
            )
        }

        Spacer(Modifier.width(12.dp))

        Text(
            text = text,
            fontSize = 14.sp,
            fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal,
            color = if (isSelected) accentColor else TextPrimary,
            lineHeight = 20.sp,
            modifier = Modifier.weight(1f)
        )
    }
}
