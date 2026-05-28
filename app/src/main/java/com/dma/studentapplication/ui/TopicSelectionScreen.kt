package com.dma.studentapplication.ui

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dma.studentapplication.ui.theme.Amber
import com.dma.studentapplication.ui.theme.AmberContainer
import com.dma.studentapplication.ui.theme.DarkBg
import com.dma.studentapplication.ui.theme.DarkCard
import com.dma.studentapplication.ui.theme.DarkElevated
import com.dma.studentapplication.ui.theme.NeonGreen
import com.dma.studentapplication.ui.theme.NeonGreenContainer
import com.dma.studentapplication.ui.theme.OutlineSubtle
import com.dma.studentapplication.ui.theme.TextPrimary
import com.dma.studentapplication.ui.theme.TextSecondary

data class TopicItemData(
    val title: String,
    val asset: String,
    val description: String
)

@Composable
fun AndroidTopicScreen(
    onTopicClick: (String) -> Unit,
    onHistoryClick: () -> Unit,
    onBackClick: () -> Unit
) {
    TopicSelectionScreen(
        title = "ANDROID",
        isAndroid = true,
        topics = listOf(
            TopicItemData("Activity & Intent", "activity_&_intent.json", "Navigate between screens using Activities and Intents."),
            TopicItemData("Jetpack Compose", "jetpack_compose.json", "Build modern Android UI with composables, state, and layouts."),
            TopicItemData("Kotlin", "kotlin.json", "Practice Kotlin fundamentals used in Android development."),
            TopicItemData("ViewModel & Room", "viewmodel_&_room.json", "Manage UI state with ViewModel and persist data with Room.")
        ),
        onTopicClick = onTopicClick,
        onHistoryClick = onHistoryClick,
        onBackClick = onBackClick
    )
}

@Composable
fun FootballTopicScreen(
    onTopicClick: (String) -> Unit,
    onHistoryClick: () -> Unit,
    onBackClick: () -> Unit
) {
    TopicSelectionScreen(
        title = "FOOTBALL",
        isAndroid = false,
        topics = listOf(
            TopicItemData("Premier League", "pl.json", "Clubs, players, and records from England's top flight."),
            TopicItemData("Champions League", "ucl.json", "Europe's biggest club competition and its history."),
            TopicItemData("World Cup", "worldcup.json", "FIFA World Cup: teams, winners, and iconic moments."),
            TopicItemData("Haha League", "sarcastic.json", "A sarcastic deep-dive into football's funniest absurdities.")
        ),
        onTopicClick = onTopicClick,
        onHistoryClick = onHistoryClick,
        onBackClick = onBackClick
    )
}

@Composable
fun TopicSelectionScreen(
    title: String,
    isAndroid: Boolean,
    topics: List<TopicItemData>,
    onTopicClick: (String) -> Unit,
    onHistoryClick: () -> Unit,
    onBackClick: () -> Unit
) {
    val accentColor = if (isAndroid) NeonGreen else Amber
    val containerColor = if (isAndroid) NeonGreenContainer else AmberContainer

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

        // ── Top navigation row ────────────────────────────────
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Icon(
                Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Back",
                tint = accentColor,
                modifier = Modifier
                    .size(24.dp)
                    .clickable { onBackClick() }
            )

            Box(
                modifier = Modifier
                    .background(containerColor, RoundedCornerShape(8.dp))
                    .padding(horizontal = 12.dp, vertical = 4.dp)
            ) {
                Text(
                    text = title,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Black,
                    color = accentColor,
                    letterSpacing = 2.sp
                )
            }
        }

        Spacer(Modifier.height(36.dp))

        // ── Page heading ──────────────────────────────────────
        Column(modifier = Modifier.fillMaxWidth()) {
            Text(
                text = "SELECT A",
                fontSize = 11.sp,
                fontWeight = FontWeight.Medium,
                color = TextSecondary,
                letterSpacing = 4.sp
            )
            Text(
                text = "TOPIC",
                fontSize = 48.sp,
                fontWeight = FontWeight.Black,
                color = TextPrimary,
                letterSpacing = (-1).sp,
                lineHeight = 48.sp
            )
            Spacer(Modifier.height(6.dp))
            HorizontalDivider(color = OutlineSubtle, thickness = 1.dp)
            Spacer(Modifier.height(8.dp))
            Text(
                text = "${topics.size} TOPICS AVAILABLE",
                fontSize = 11.sp,
                fontWeight = FontWeight.Medium,
                color = TextSecondary,
                letterSpacing = 2.sp
            )
        }

        Spacer(Modifier.height(28.dp))

        // ── Topic list ────────────────────────────────────────
        topics.forEach { topic ->
            TopicItem(
                title = topic.title,
                description = topic.description,
                accentColor = accentColor,
                onClick = { onTopicClick(topic.asset) }
            )
            Spacer(Modifier.height(12.dp))
        }

        Spacer(Modifier.weight(1f))

        // ── History button ────────────────────────────────────
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
                .clickable { onHistoryClick() },
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = Color.Transparent),
            border = BorderStroke(1.dp, accentColor.copy(alpha = 0.35f))
        ) {
            Row(
                modifier = Modifier.fillMaxSize(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Icon(
                    Icons.Default.DateRange,
                    contentDescription = null,
                    tint = accentColor,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(Modifier.width(8.dp))
                Text(
                    text = "VIEW HISTORY",
                    color = accentColor,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.sp
                )
            }
        }

        Spacer(Modifier.height(20.dp))
    }
}

@Composable
fun TopicItem(
    title: String,
    description: String? = null,
    accentColor: Color = NeonGreen,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = DarkCard),
        border = BorderStroke(1.dp, accentColor.copy(alpha = 0.15f))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Left accent bar
            Box(
                modifier = Modifier
                    .width(3.dp)
                    .height(36.dp)
                    .background(accentColor, RoundedCornerShape(2.dp))
            )

            Spacer(Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    color = TextPrimary,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
                if (!description.isNullOrBlank()) {
                    Spacer(Modifier.height(3.dp))
                    Text(
                        text = description,
                        color = TextSecondary,
                        fontSize = 12.sp,
                        lineHeight = 17.sp,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            Spacer(Modifier.width(12.dp))
            Icon(
                Icons.AutoMirrored.Filled.ArrowForward,
                contentDescription = null,
                tint = accentColor.copy(alpha = 0.5f),
                modifier = Modifier.size(18.dp)
            )
        }
    }
}
