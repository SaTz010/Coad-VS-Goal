package com.dma.studentapplication.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dma.studentapplication.R
import com.dma.studentapplication.ui.theme.Amber
import com.dma.studentapplication.ui.theme.DarkBg
import com.dma.studentapplication.ui.theme.DarkCard
import com.dma.studentapplication.ui.theme.DarkElevated
import com.dma.studentapplication.ui.theme.NeonGreen
import com.dma.studentapplication.ui.theme.OutlineSubtle
import com.dma.studentapplication.ui.theme.TextMuted
import com.dma.studentapplication.ui.theme.TextPrimary
import com.dma.studentapplication.ui.theme.TextSecondary

@Composable
fun WelcomeScreen(onGetStarted: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBg)
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(horizontal = 28.dp, vertical = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {

        // ── Title ─────────────────────────────────────────────
        Column(modifier = Modifier.fillMaxWidth()) {
            Text(
                text = "CODE",
                fontSize = 68.sp,
                fontWeight = FontWeight.Black,
                color = NeonGreen,
                letterSpacing = (-2).sp,
                lineHeight = 68.sp,
                textAlign = TextAlign.Start,
                modifier = Modifier.fillMaxWidth()
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                HorizontalDivider(
                    modifier = Modifier.weight(1f),
                    color = OutlineSubtle,
                    thickness = 1.dp
                )
                Text(
                    text = "  vs  ",
                    fontSize = 13.sp,
                    fontStyle = FontStyle.Italic,
                    color = TextSecondary,
                    letterSpacing = 2.sp
                )
                HorizontalDivider(
                    modifier = Modifier.weight(1f),
                    color = OutlineSubtle,
                    thickness = 1.dp
                )
            }

            Text(
                text = "GOAL",
                fontSize = 68.sp,
                fontWeight = FontWeight.Black,
                color = Amber,
                letterSpacing = (-2).sp,
                lineHeight = 68.sp,
                textAlign = TextAlign.End,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(12.dp))

            Text(
                text = "Debug your brain  ·  Score some goals",
                fontSize = 13.sp,
                color = TextSecondary,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        }

        // ── Characters ────────────────────────────────────────
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            BattleCharacter(
                imageRes = R.drawable.mrandriod,
                label = "ANDROID",
                accentColor = NeonGreen,
                modifier = Modifier.offset(y = (-16).dp)
            )

            Box(
                modifier = Modifier
                    .size(52.dp)
                    .background(DarkElevated, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "VS",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Black,
                    color = TextPrimary
                )
            }

            BattleCharacter(
                imageRes = R.drawable.mrfootball,
                label = "FOOTBALL",
                accentColor = Amber,
                modifier = Modifier.offset(y = 16.dp)
            )
        }

        // ── CTA ───────────────────────────────────────────────
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxWidth()
        ) {
            Button(
                onClick = onGetStarted,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = NeonGreen,
                    contentColor = Color.White
                )
            ) {
                Text(
                    text = "START THE CHALLENGE",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Black,
                    letterSpacing = 1.sp
                )
                Spacer(Modifier.width(8.dp))
                Icon(
                    Icons.Default.PlayArrow,
                    contentDescription = null,
                    modifier = Modifier.size(20.dp)
                )
            }

            Spacer(Modifier.height(20.dp))

            Text(
                text = "DESIGNED BY SANSKAR TIWARI",
                fontSize = 10.sp,
                color = TextMuted,
                letterSpacing = 3.sp
            )
        }
    }
}

@Composable
fun BattleCharacter(
    imageRes: Int,
    label: String,
    accentColor: Color,
    modifier: Modifier = Modifier
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
    ) {
        Surface(
            modifier = Modifier.size(110.dp),
            shape = RoundedCornerShape(26.dp),
            color = DarkCard,
            border = BorderStroke(1.5.dp, accentColor.copy(alpha = 0.5f)),
            shadowElevation = 0.dp
        ) {
            Image(
                painter = painterResource(id = imageRes),
                contentDescription = label,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(12.dp),
                contentScale = ContentScale.Fit
            )
        }
        Spacer(Modifier.height(10.dp))
        Text(
            text = label,
            color = accentColor,
            fontWeight = FontWeight.Bold,
            fontSize = 12.sp,
            letterSpacing = 2.sp
        )
    }
}
