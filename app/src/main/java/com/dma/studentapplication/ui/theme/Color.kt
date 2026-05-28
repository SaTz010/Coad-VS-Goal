package com.dma.studentapplication.ui.theme

import androidx.compose.ui.graphics.Color

// ── Light Foundation ─────────────────────────────────────────
val DarkBg = Color(0xFFF9FAFB)        // app background (gray-50)
val DarkSurface = Color(0xFFFFFFFF)   // white surface
val DarkCard = Color(0xFFFFFFFF)      // white cards
val DarkElevated = Color(0xFFF3F4F6)  // chips, badges (gray-100)
val DarkHighlight = Color(0xFFE5E7EB) // dividers (gray-200)

// ── Code Side · Deep Green ───────────────────────────────────
val NeonGreen = Color(0xFF15803D)       // green-700 (readable on light)
val NeonGreenBright = Color(0xFF16A34A) // green-600
val NeonGreenDim = Color(0xFF166534)    // green-800
val NeonGreenContainer = Color(0xFFDCFCE7) // green-100
val NeonGreenGlow = Color(0x2815803D)

// ── Goal Side · Deep Amber ───────────────────────────────────
val Amber = Color(0xFFB45309)           // amber-700 (readable on light)
val AmberBright = Color(0xFFD97706)     // amber-600
val AmberDim = Color(0xFF92400E)        // amber-800
val AmberContainer = Color(0xFFFEF3C7)  // amber-100
val AmberGlow = Color(0x28B45309)

// ── Text ──────────────────────────────────────────────────────
val TextPrimary = Color(0xFF111827)    // gray-900
val TextSecondary = Color(0xFF6B7280)  // gray-500
val TextMuted = Color(0xFF9CA3AF)      // gray-400

// ── Feedback ─────────────────────────────────────────────────
val CorrectGreen = Color(0xFF15803D)
val CorrectContainer = Color(0xFFDCFCE7)
val WrongRed = Color(0xFFDC2626)
val WrongContainer = Color(0xFFFEE2E2)

// ── Structure ────────────────────────────────────────────────
val OutlineSubtle = Color(0xFFE5E7EB)  // gray-200
val DividerLine = Color(0xFFF3F4F6)    // gray-100

// ── Compatibility aliases ─────────────────────────────────────
val BackgroundColor = DarkBg
val SurfaceColor = DarkSurface

// ── Material 3 Role Tokens ───────────────────────────────────
val Primary = NeonGreen
val OnPrimaryColor = Color(0xFFFFFFFF)
val PrimaryContainerColor = NeonGreenContainer
val OnPrimaryContainerColor = NeonGreenDim

val Secondary = Amber
val OnSecondaryColor = Color(0xFFFFFFFF)
val SecondaryContainerColor = AmberContainer
val OnSecondaryContainerColor = AmberDim

val Accent = NeonGreenBright
val OnAccentColor = Color(0xFFFFFFFF)
val AccentContainerColor = NeonGreenContainer
val OnAccentContainerColor = NeonGreenDim

val OnBackgroundColor = TextPrimary
val OnSurfaceColor = TextPrimary
val SurfaceVariantColor = DarkElevated
val OnSurfaceVariantColor = TextSecondary
val OutlineColor = OutlineSubtle

val ErrorColor = WrongRed
val OnErrorColor = Color(0xFFFFFFFF)
val ErrorContainerColor = WrongContainer
val OnErrorContainerColor = WrongRed
