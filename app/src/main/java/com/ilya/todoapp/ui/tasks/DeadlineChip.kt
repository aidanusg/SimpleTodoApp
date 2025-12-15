package com.ilya.todoapp.ui.tasks

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ilya.todoapp.ui.theme.ChipGrayBg
import com.ilya.todoapp.ui.theme.ChipGrayText
import com.ilya.todoapp.ui.theme.ChipOrangeBg
import com.ilya.todoapp.ui.theme.ChipOrangeText
import com.ilya.todoapp.ui.theme.ChipRedBg
import com.ilya.todoapp.ui.theme.ChipRedText
import com.ilya.todoapp.ui.theme.LocalChipColors
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DeadlineChip(
    deadline: Long,
    modifier: Modifier = Modifier
) {
    val now = System.currentTimeMillis()
    val daysDiff = ((deadline - now) / (1000 * 60 * 60 * 24)).toInt()

    val (text, containerColor, labelColor) = when {
        daysDiff < 0 -> {
            Triple(
                "Дедлайн просрочен",
                LocalChipColors.current.redBg,
                LocalChipColors.current.redText
            )
        }
        daysDiff in 0..7 -> {
            val daysText = if (daysDiff == 0) "меньше дня" else "$daysDiff ${getDaysWord(daysDiff)}"
            Triple(
                "Осталось $daysText",
                LocalChipColors.current.orangeBg,
                LocalChipColors.current.orangeText
            )
        }
        else -> {
            val dateFormat = SimpleDateFormat("dd.MM.yyyy", Locale.getDefault())
            Triple(
                "Дедлайн до ${dateFormat.format(Date(deadline))}",
                LocalChipColors.current.grayBg,
                LocalChipColors.current.grayText
            )
        }
    }

    Box(
        modifier = modifier
            .background(containerColor, shape = RoundedCornerShape(8.dp))
            .height(24.dp),
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.bodySmall,
            color = labelColor,
            modifier = Modifier.padding(vertical = 4.dp, horizontal = 8.dp)
        )
    }
}

private fun getDaysWord(days: Int): String {
    return when {
        days % 10 == 1 && days % 100 != 11 -> "день"
        days % 10 in 2..4 && days % 100 !in 12..14 -> "дня"
        else -> "дней"
    }
}

@Preview
@Composable
private fun DeadlineChipPreview() {
    DeadlineChip(
        deadline = System.currentTimeMillis() + 1000 * 60 * 60 * 2
    )
}
