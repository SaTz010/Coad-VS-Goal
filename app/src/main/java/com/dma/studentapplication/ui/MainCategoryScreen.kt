package com.dma.studentapplication.ui

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dma.studentapplication.R
import com.dma.studentapplication.ui.theme.Amber
import com.dma.studentapplication.ui.theme.AmberContainer
import com.dma.studentapplication.ui.theme.DarkBg
import com.dma.studentapplication.ui.theme.DarkCard
import com.dma.studentapplication.ui.theme.NeonGreen
import com.dma.studentapplication.ui.theme.NeonGreenContainer
import com.dma.studentapplication.ui.theme.OutlineSubtle
import com.dma.studentapplication.ui.theme.TextPrimary
import com.dma.studentapplication.ui.theme.TextSecondary

@Composable
fun MainCategoryScreen(onAndroidClick: () -> Unit, onFootballClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBg)
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(horizontal = 24.dp)
    ) {
        Spacer(Modifier.height(44.dp))

        // ── Header ────────────────────────────────────────────
        Column(modifier = Modifier.fillMaxWidth()) {
            Text(
                text = "CHOOSE YOUR",
                fontSize = 11.sp,
                fontWeight = FontWeight.Medium,
                color = TextSecondary,
                letterSpacing = 5.sp
            )
            Text(
                text = "SIDE",
                fontSize = 52.sp,
                fontWeight = FontWeight.Black,
                color = TextPrimary,
                letterSpacing = (-2).sp,
                lineHeight = 52.sp
            )
            Spacer(Modifier.height(6.dp))
            HorizontalDivider(color = OutlineSubtle, thickness = 1.dp)
        }

        Spacer(Modifier.height(36.dp))

        CategoryCard(
            number = "01",
            title = "ANDROID",
            subtitle = "Jetpack Compose · Kotlin · ViewModel",
            badge = "4 TOPICS",
            imageRes = R.drawable.mrandriod,
            accentColor = NeonGreen,
            containerColor = NeonGreenContainer,
            onClick = onAndroidClick
        )

        Spacer(Modifier.height(16.dp))

        CategoryCard(
            number = "02",
            title = "FOOTBALL",
            subtitle = "Premier League · UCL · World Cup",
            badge = "4 TOPICS",
            imageRes = R.drawable.mrfootball,
            accentColor = Amber,
            containerColor = AmberContainer,
            onClick = onFootballClick
        )
    }
}

@Composable
private fun CategoryCard(
    number: String,
    title: String,
    subtitle: String,
    badge: String,
    imageRes: Int,
    accentColor: Color,
    containerColor: Color,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(156.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = DarkCard),
        border = BorderStroke(1.dp, accentColor.copy(alpha = 0.2f))
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 22.dp, vertical = 18.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                // Number label
                Text(
                    text = number,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = accentColor.copy(alpha = 0.45f),
                    letterSpacing = 2.sp
                )
                Spacer(Modifier.height(1.dp))
                // Category title — large, tight tracking
                Text(
                    text = title,
                    fontSize = 34.sp,
                    fontWeight = FontWeight.Black,
                    color = accentColor,
                    letterSpacing = (-1).sp,
                    lineHeight = 34.sp
                )
                Spacer(Modifier.height(4.dp))
                // Subtitle
                Text(
                    text = subtitle,
                    fontSize = 11.sp,
                    color = TextSecondary,
                    lineHeight = 16.sp
                )
                Spacer(Modifier.height(10.dp))
                // Badge + arrow
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .background(containerColor, RoundedCornerShape(5.dp))
                            .padding(horizontal = 8.dp, vertical = 3.dp)
                    ) {
                        Text(
                            text = badge,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = accentColor,
                            letterSpacing = 1.sp
                        )
                    }
                    Icon(
                        Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = null,
                        tint = accentColor.copy(alpha = 0.45f),
                        modifier = Modifier.size(13.dp)
                    )
                }
            }

            Spacer(Modifier.width(8.dp))

            Image(
                painter = painterResource(id = imageRes),
                contentDescription = title,
                modifier = Modifier
                    .size(88.dp)
                    .padding(start = 8.dp),
                contentScale = ContentScale.Fit
            )
        }
    }
}
