package com.qingxin.app.ui.stats

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.qingxin.app.domain.MILESTONES
import com.qingxin.app.ui.MainUiState
import com.qingxin.app.ui.MainViewModel
import com.qingxin.app.ui.components.MoodTrendChart
import com.qingxin.app.ui.components.StatCard
import com.qingxin.app.ui.components.TriggerBarList

@Composable
fun StatsScreen(state: MainUiState, viewModel: MainViewModel) {
    val stats = state.stats

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        Text("统计与复盘", style = MaterialTheme.typography.headlineMedium)

        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            StatCard(
                label = "当前坚持",
                value = "${stats.currentStreakDays} 天",
                modifier = Modifier.weight(1f),
            )
            StatCard(
                label = "最佳纪录",
                value = "${stats.bestStreakDays} 天",
                modifier = Modifier.weight(1f),
            )
            StatCard(
                label = "总天数",
                value = "${stats.totalDays}",
                modifier = Modifier.weight(1f),
            )
        }

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.large,
        ) {
            Column(Modifier.padding(16.dp)) {
                Text("坚持成功率", style = MaterialTheme.typography.titleMedium)
                Text(
                    text = "${(stats.successRate * 100).toInt()}%",
                    style = MaterialTheme.typography.displaySmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary,
                )
                Text(
                    text = "共 ${stats.totalDays} 天，其中 ${stats.relapseCount} 次复发记录。复发不是清零，是数据。",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.large,
        ) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("诱因排行", style = MaterialTheme.typography.titleMedium)
                if (stats.triggerCounts.isEmpty()) {
                    Text(
                        "还没有记录。记录诱因后，这里会告诉你冲动最容易在什么情况下出现。",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                } else {
                    TriggerBarList(
                        items = stats.triggerCounts
                            .take(5)
                            .map { (trigger, count) -> trigger.label to count },
                    )
                }
            }
        }

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.large,
        ) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("心情趋势（近 14 天）", style = MaterialTheme.typography.titleMedium)
                MoodTrendChart(points = stats.moodTrend)
            }
        }

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.large,
        ) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("里程碑", style = MaterialTheme.typography.titleMedium)
                MILESTONES.forEach { milestone ->
                    val achieved = milestone.days <= stats.currentStreakDays
                    Row(Modifier.fillMaxWidth()) {
                        Text(
                            text = if (achieved) "🏅" else "○",
                            modifier = Modifier.padding(end = 10.dp),
                        )
                        Text(
                            text = milestone.title,
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = if (achieved) FontWeight.SemiBold else FontWeight.Normal,
                            color = if (achieved) MaterialTheme.colorScheme.primary
                            else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.weight(1f),
                        )
                        Text(
                            text = "${milestone.days} 天",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }
        }

        if (state.relapses.isNotEmpty()) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.large,
            ) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("全部记录", style = MaterialTheme.typography.titleMedium)
                    state.relapses.forEach { record ->
                        Row(Modifier.fillMaxWidth(), verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
                            Column(Modifier.weight(1f)) {
                                Text(
                                    text = java.time.Instant.ofEpochMilli(record.timestamp)
                                        .atZone(java.time.ZoneId.systemDefault())
                                        .toLocalDate()
                                        .toString(),
                                    style = MaterialTheme.typography.bodySmall,
                                )
                                Text(
                                    text = record.triggers.joinToString("、") { it.label }
                                        .ifEmpty { "未记录诱因" },
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                            TextButton(onClick = { viewModel.deleteRelapse(record) }) {
                                Text("删除", style = MaterialTheme.typography.labelMedium)
                            }
                        }
                    }
                }
            }
        }

        Text(
            text = "所有数据只保存在这台手机上，卸载即删除。",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}
