package com.qingxin.app.ui.settings

import android.content.Intent
import android.os.Build
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TimePicker
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.qingxin.app.data.ThemeMode
import com.qingxin.app.data.buildExport
import com.qingxin.app.notify.ReminderScheduler
import com.qingxin.app.ui.MainUiState
import com.qingxin.app.ui.MainViewModel
import com.qingxin.app.ui.theme.ThemeSeed
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

private val exportJson = Json { prettyPrint = true }

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun SettingsScreen(state: MainUiState, viewModel: MainViewModel) {
    val context = LocalContext.current
    val settings = state.settings

    var showTimePicker by remember { mutableStateOf(false) }
    var showResetDialog by remember { mutableStateOf(false) }
    var showHighRiskDialog by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        Text("设置", style = MaterialTheme.typography.headlineMedium)

        // 外观
        SettingsCard(title = "外观") {
            Text("主题模式", style = MaterialTheme.typography.labelLarge)
            SingleChoiceSegmentedButtonRow(Modifier.fillMaxWidth()) {
                val modes = listOf(ThemeMode.SYSTEM to "跟随系统", ThemeMode.LIGHT to "浅色", ThemeMode.DARK to "深色")
                modes.forEachIndexed { index, (mode, label) ->
                    SegmentedButton(
                        selected = settings.themeMode == mode,
                        onClick = { viewModel.setThemeMode(mode) },
                        shape = SegmentedButtonDefaults.itemShape(index = index, count = modes.size),
                    ) { Text(label) }
                }
            }
            RowSwitch(
                title = "莫奈动态取色",
                subtitle = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                    "跟随壁纸取色（Material You）"
                } else {
                    "需要 Android 12 及以上，当前系统不支持"
                },
                checked = settings.dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S,
                enabled = Build.VERSION.SDK_INT >= Build.VERSION_CODES.S,
                onCheckedChange = { viewModel.setDynamicColor(it) },
            )

            // 手动主题色（关闭莫奈取色时可选）
            if (!settings.dynamicColor || Build.VERSION.SDK_INT < Build.VERSION_CODES.S) {
                Text("主题色", style = MaterialTheme.typography.labelLarge)
                FlowRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    ThemeSeed.entries.forEach { seed ->
                        val selected = settings.themeSeed == seed.ordinal
                        Box(
                            modifier = Modifier
                                .size(46.dp)
                                .clip(CircleShape)
                                .background(seed.swatch)
                                .border(
                                    width = if (selected) 3.dp else 1.dp,
                                    color = if (selected) MaterialTheme.colorScheme.onSurface
                                    else MaterialTheme.colorScheme.outline.copy(alpha = 0.4f),
                                    shape = CircleShape,
                                )
                                .clickable { viewModel.setThemeSeed(seed.ordinal) },
                            contentAlignment = Alignment.Center,
                        ) {
                            if (selected) {
                                Text("✓", color = androidx.compose.ui.graphics.Color.White)
                            }
                        }
                    }
                }
                Text(
                    "选择「${ThemeSeed.of(settings.themeSeed).label}」，关闭莫奈取色后立即生效",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }

            // 玻璃 Dock 档位
            Text("玻璃 Dock 档位", style = MaterialTheme.typography.labelLarge)
            SingleChoiceSegmentedButtonRow(Modifier.fillMaxWidth()) {
                val levels = listOf("紧凑", "标准", "宽大")
                levels.forEachIndexed { index, label ->
                    SegmentedButton(
                        selected = settings.dockLevel == index,
                        onClick = { viewModel.setDockLevel(index) },
                        shape = SegmentedButtonDefaults.itemShape(index = index, count = levels.size),
                    ) { Text(label) }
                }
            }
        }

        // 提醒
        SettingsCard(title = "提醒") {
            RowSwitch(
                title = "每日打卡提醒",
                subtitle = "每天 ${String.format("%02d:%02d", settings.reminderHour, settings.reminderMinute)} 温柔提醒你回来看看",
                checked = settings.reminderEnabled,
                onCheckedChange = { enabled ->
                    viewModel.setReminder(enabled, settings.reminderHour, settings.reminderMinute)
                    ReminderScheduler.reschedule(context)
                },
            )
            OutlinedButton(onClick = { showTimePicker = true }) {
                Text("提醒时间：" + String.format("%02d:%02d", settings.reminderHour, settings.reminderMinute))
            }
            RowSwitch(
                title = "高危时段提示",
                subtitle = "${settings.highRiskStartHour}:00 – ${settings.highRiskEndHour}:00 是冲动高发时段，额外提醒一次",
                checked = settings.highRiskReminder,
                onCheckedChange = { enabled ->
                    viewModel.setHighRisk(enabled, settings.highRiskStartHour, settings.highRiskEndHour)
                    ReminderScheduler.reschedule(context)
                },
            )
            OutlinedButton(onClick = { showHighRiskDialog = true }) {
                Text("调整高危时段")
            }
        }

        // 数据
        SettingsCard(title = "数据") {
            Text(
                "所有记录只保存在这台手机上，应用无网络权限，不会上传任何数据。",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Button(
                onClick = {
                    val json = exportJson.encodeToString(
                        buildExport(
                            cleanSince = settings.cleanSince,
                            firstLaunch = settings.firstLaunch,
                            relapses = state.relapses,
                            moods = state.moods,
                        )
                    )
                    val send = Intent(Intent.ACTION_SEND).apply {
                        type = "application/json"
                        putExtra(Intent.EXTRA_TEXT, json)
                    }
                    context.startActivity(Intent.createChooser(send, "导出数据"))
                },
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.large,
            ) { Text("导出数据（JSON）") }

            OutlinedButton(
                onClick = { showResetDialog = true },
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.large,
            ) { Text("重新开始计数") }
        }

        // 关于
        SettingsCard(title = "关于") {
            Text(
                "清心 v1.0.0\n\n" +
                    "设计原则：不评判、不说教、不联网。\n" +
                    "复发不是失败，是了解自己的机会。\n\n" +
                    "如果你正在与强烈的冲动或情绪困扰作斗争，请不要独自承受，可以寻求心理咨询等专业帮助。",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }

    if (showTimePicker) {
        val timeState = rememberTimePickerState(
            initialHour = settings.reminderHour,
            initialMinute = settings.reminderMinute,
            is24Hour = true,
        )
        AlertDialog(
            onDismissRequest = { showTimePicker = false },
            shape = MaterialTheme.shapes.extraLarge,
            title = { Text("选择提醒时间") },
            text = { TimePicker(state = timeState) },
            confirmButton = {
                TextButton(onClick = {
                    viewModel.setReminder(settings.reminderEnabled, timeState.hour, timeState.minute)
                    ReminderScheduler.reschedule(context)
                    showTimePicker = false
                }) { Text("确定") }
            },
            dismissButton = {
                TextButton(onClick = { showTimePicker = false }) { Text("取消") }
            },
        )
    }

    if (showHighRiskDialog) {
        var start by remember { mutableStateOf(settings.highRiskStartHour) }
        var end by remember { mutableStateOf(settings.highRiskEndHour) }
        AlertDialog(
            onDismissRequest = { showHighRiskDialog = false },
            shape = MaterialTheme.shapes.extraLarge,
            title = { Text("高危时段") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    HourStepper(label = "开始", hour = start, onChange = { start = it })
                    HourStepper(label = "结束", hour = end, onChange = { end = it })
                    Text(
                        "例：23 点到次日 1 点。",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    viewModel.setHighRisk(settings.highRiskReminder, start, end)
                    ReminderScheduler.reschedule(context)
                    showHighRiskDialog = false
                }) { Text("确定") }
            },
            dismissButton = {
                TextButton(onClick = { showHighRiskDialog = false }) { Text("取消") }
            },
        )
    }

    if (showResetDialog) {
        AlertDialog(
            onDismissRequest = { showResetDialog = false },
            shape = MaterialTheme.shapes.extraLarge,
            title = { Text("重新开始计数？") },
            text = {
                Text("只重置坚持天数，历史记录和统计都会保留。想清楚了就继续。")
            },
            confirmButton = {
                TextButton(onClick = {
                    viewModel.resetAll {
                        ReminderScheduler.reschedule(context)
                        showResetDialog = false
                    }
                }) { Text("重新开始") }
            },
            dismissButton = {
                TextButton(onClick = { showResetDialog = false }) { Text("取消") }
            },
        )
    }
}

@Composable
private fun SettingsCard(title: String, content: @Composable ColumnScope.() -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
    ) {
        Column(
            Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            content()
        }
    }
}

@Composable
private fun RowSwitch(
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    enabled: Boolean = true,
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Column(Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.bodyLarge)
            Text(
                subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        Switch(checked = checked, onCheckedChange = onCheckedChange, enabled = enabled)
    }
}

@Composable
private fun HourStepper(label: String, hour: Int, onChange: (Int) -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text("$label：", Modifier.weight(1f), style = MaterialTheme.typography.bodyLarge)
        OutlinedButton(onClick = { onChange(if (hour <= 0) 23 else hour - 1) }) { Text("−") }
        Text(
            String.format("%02d:00", hour),
            Modifier.padding(horizontal = 12.dp),
            style = MaterialTheme.typography.titleMedium,
        )
        OutlinedButton(onClick = { onChange(if (hour >= 23) 0 else hour + 1) }) { Text("＋") }
    }
}
