package com.qingxin.app.ui.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.qingxin.app.data.model.RelapseRecord
import com.qingxin.app.data.model.Trigger
import com.qingxin.app.ui.MainUiState
import com.qingxin.app.ui.MainViewModel
import com.qingxin.app.ui.components.MilestoneProgress
import com.qingxin.app.ui.components.StatCard
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import java.time.format.DateTimeFormatter

private val dateFmt = DateTimeFormatter.ofPattern("yyyy年M月d日")

@Composable
fun HomeScreen(
    state: MainUiState,
    viewModel: MainViewModel,
    onOpenPanic: () -> Unit,
) {
    var showRelapseDialog by remember { mutableStateOf(false) }
    var showMoodDialog by remember { mutableStateOf(false) }
    var snackbarText by remember { mutableStateOf<String?>(null) }

    val stats = state.stats
    val todayEpochDay = LocalDate.now().toEpochDay()
    val todayMood = state.moods.firstOrNull { it.epochDay == todayEpochDay }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        Text(
            text = "清心",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onBackground,
        )
        Text(
            text = "每一次坚持都算数。",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )

        // 坚持天数主卡片
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer,
            ),
            shape = MaterialTheme.shapes.extraLarge,
        ) {
            Column(
                Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Text(
                    text = "${stats.currentStreakDays}",
                    style = MaterialTheme.typography.displayLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                )
                Text(
                    text = "已坚持的天数",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                )
                Spacer(Modifier.height(14.dp))
                val progress = if (stats.nextMilestone != null && stats.currentStreakDays > 0) {
                    val prev = com.qingxin.app.domain.MILESTONES
                        .lastOrNull { it.days <= stats.currentStreakDays }?.days ?: 0
                    (stats.currentStreakDays - prev).toFloat() /
                        (stats.nextMilestone.days - prev).coerceAtLeast(1)
                } else if (stats.nextMilestone != null) {
                    0f
                } else 1f
                MilestoneProgress(
                    currentDays = stats.currentStreakDays,
                    nextTitle = stats.nextMilestone?.title,
                    progress = progress,
                )
                Spacer(Modifier.height(10.dp))
                Text(
                    text = "开始于 " + Instant.ofEpochMilli(state.settings.cleanSince)
                        .atZone(ZoneId.systemDefault()).toLocalDate().format(dateFmt),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f),
                )
            }
        }

        snackbarText?.let { text ->
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.tertiaryContainer,
                ),
                shape = MaterialTheme.shapes.large,
            ) {
                Row(
                    Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(text, Modifier.weight(1f), style = MaterialTheme.typography.bodyMedium)
                    TextButton(onClick = { snackbarText = null }) { Text("知道了") }
                }
            }
        }

        // 快速统计
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            StatCard(
                label = "最佳纪录",
                value = "${stats.bestStreakDays} 天",
                modifier = Modifier.weight(1f),
            )
            StatCard(
                label = "成功率",
                value = "${(stats.successRate * 100).toInt()}%",
                modifier = Modifier.weight(1f),
                caption = "共 ${stats.totalDays} 天",
            )
            StatCard(
                label = "复发次数",
                value = "${stats.relapseCount}",
                modifier = Modifier.weight(1f),
            )
        }

        // 今日心情
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.large,
        ) {
            Row(
                Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column(Modifier.weight(1f)) {
                    Text("今日心情", style = MaterialTheme.typography.titleMedium)
                    Text(
                        text = if (todayMood != null) "已记录：${moodEmoji(todayMood.score)}" else "还没记录今天的心情",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                FilledTonalButton(onClick = { showMoodDialog = true }) {
                    Text(if (todayMood != null) "修改" else "打卡")
                }
            }
        }

        // 操作按钮
        Button(
            onClick = { showRelapseDialog = true },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = MaterialTheme.shapes.large,
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.error,
                contentColor = MaterialTheme.colorScheme.onError,
            ),
        ) {
            Text("记录破戒", style = MaterialTheme.typography.titleMedium)
        }
        OutlinedButton(
            onClick = onOpenPanic,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = MaterialTheme.shapes.large,
        ) {
            Text("我有冲动，需要急救", style = MaterialTheme.typography.titleMedium)
        }

        // 最近记录
        if (state.relapses.isNotEmpty()) {
            Text(
                text = "最近记录",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground,
            )
            state.relapses.take(3).forEach { record ->
                RelapseRow(record = record)
            }
        }
    }

    if (showRelapseDialog) {
        RelapseDialog(
            onDismiss = { showRelapseDialog = false },
            onConfirm = { triggers, note, urge ->
                viewModel.recordRelapse(triggers, note, urge) { lostDays ->
                    snackbarText = "已记录。你坚持了 $lostDays 天，这段经历不会被抹去。重新开始，永远不晚。"
                }
                showRelapseDialog = false
            },
        )
    }

    if (showMoodDialog) {
        MoodDialog(
            initialScore = todayMood?.score,
            initialNote = todayMood?.note ?: "",
            onDismiss = { showMoodDialog = false },
            onSave = { score, note ->
                viewModel.recordMood(score, note)
                showMoodDialog = false
            },
        )
    }
}

@Composable
private fun RelapseRow(record: RelapseRecord) {
    val date = Instant.ofEpochMilli(record.timestamp)
        .atZone(ZoneId.systemDefault()).toLocalDate()
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant,
        ),
    ) {
        Column(Modifier.padding(14.dp)) {
            Row {
                Text(
                    text = date.format(DateTimeFormatter.ofPattern("M月d日")),
                    style = MaterialTheme.typography.titleSmall,
                    modifier = Modifier.weight(1f),
                )
                Text(
                    text = "坚持了 ${record.streakLostDays} 天",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            if (record.triggers.isNotEmpty()) {
                Text(
                    text = "诱因：" + record.triggers.joinToString("、") { it.label },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            if (record.note.isNotBlank()) {
                Text(
                    text = record.note,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}

fun moodEmoji(score: Int): String = when (score) {
    1 -> "😞 很低落"
    2 -> "😕 有点烦"
    3 -> "😐 平平"
    4 -> "🙂 不错"
    else -> "😄 很好"
}

@OptIn(ExperimentalLayoutApi::class, ExperimentalMaterial3Api::class)
@Composable
fun RelapseDialog(
    onDismiss: () -> Unit,
    onConfirm: (List<Trigger>, String, Int) -> Unit,
) {
    var selected by remember { mutableStateOf(setOf<Trigger>()) }
    var note by remember { mutableStateOf("") }
    var urge by remember { mutableStateOf(3f) }

    AlertDialog(
        onDismissRequest = onDismiss,
        shape = MaterialTheme.shapes.extraLarge,
        title = { Text("记录这一刻") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(
                    "是什么触发了冲动？（可多选）",
                    style = MaterialTheme.typography.labelLarge,
                )
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Trigger.entries.forEach { trigger ->
                        FilterChip(
                            selected = trigger in selected,
                            onClick = {
                                selected = if (trigger in selected) selected - trigger
                                else selected + trigger
                            },
                            label = { Text(trigger.label) },
                        )
                    }
                }
                Text("冲动强度：${urge.toInt()} / 5", style = MaterialTheme.typography.labelLarge)
                Slider(
                    value = urge,
                    onValueChange = { urge = it },
                    valueRange = 1f..5f,
                    steps = 3,
                )
                OutlinedTextField(
                    value = note,
                    onValueChange = { note = it },
                    label = { Text("想说的话（可选）") },
                    minLines = 2,
                    modifier = Modifier.fillMaxWidth(),
                )
                Text(
                    "复发是过程的一部分，记录下来是为了看清规律，不是为了责怪自己。",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        },
        confirmButton = {
            TextButton(onClick = { onConfirm(selected.toList(), note, urge.toInt()) }) {
                Text("记录")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("取消") }
        },
    )
}

@Composable
fun MoodDialog(
    initialScore: Int?,
    initialNote: String,
    onDismiss: () -> Unit,
    onSave: (Int, String) -> Unit,
) {
    var score by remember { mutableStateOf(initialScore ?: 3) }
    var note by remember { mutableStateOf(initialNote) }

    AlertDialog(
        onDismissRequest = onDismiss,
        shape = MaterialTheme.shapes.extraLarge,
        title = { Text("今天心情如何？") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(
                    Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    (1..5).forEach { s ->
                        TextButton(onClick = { score = s }) {
                            Text(
                                text = moodEmoji(s).substringBefore(" "),
                                style = MaterialTheme.typography.headlineSmall,
                                fontWeight = if (s == score) FontWeight.Bold else FontWeight.Normal,
                            )
                        }
                    }
                }
                Text(
                    text = moodEmoji(score),
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.align(Alignment.CenterHorizontally),
                )
                OutlinedTextField(
                    value = note,
                    onValueChange = { note = it },
                    label = { Text("一句话记录（可选）") },
                    modifier = Modifier.fillMaxWidth(),
                )
            }
        },
        confirmButton = {
            TextButton(onClick = { onSave(score, note) }) { Text("保存") }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("取消") }
        },
    )
}
