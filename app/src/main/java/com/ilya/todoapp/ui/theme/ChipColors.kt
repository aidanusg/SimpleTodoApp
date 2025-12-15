package com.ilya.todoapp.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

@Immutable
data class ChipColors(
    val orangeBg: Color,
    val orangeText: Color,
    val grayBg: Color,
    val grayText: Color,
    val redBg: Color,
    val redText: Color
)

internal val DarkChipColors = ChipColors(
    orangeBg = ChipOrangeBg,
    orangeText = ChipOrangeText,
    grayBg = ChipGrayBg,
    grayText = ChipGrayText,
    redBg = ChipRedBg,
    redText = ChipRedText
)

internal val LightChipColors = ChipColors(
    orangeBg = LightChipOrangeBg,
    orangeText = LightChipOrangeText,
    grayBg = LightChipGrayBg,
    grayText = LightChipGrayText,
    redBg = LightChipRedBg,
    redText = LightChipRedText
)

internal val LocalChipColors = staticCompositionLocalOf { DarkChipColors }

val MaterialTheme.chipColors: ChipColors
    @Composable
    @ReadOnlyComposable
    get() = LocalChipColors.current