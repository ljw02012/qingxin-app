package com.qingxin.app.data

import com.qingxin.app.data.model.MoodEntry
import com.qingxin.app.data.model.RelapseRecord
import kotlinx.serialization.Serializable

/** 导出用的 JSON 结构（与 Room 实体解耦） */
@Serializable
data class ExportData(
    val exportedAt: Long,
    val cleanSince: Long,
    val firstLaunch: Long,
    val relapses: List<ExportRelapse>,
    val moods: List<ExportMood>,
)

@Serializable
data class ExportRelapse(
    val timestamp: Long,
    val triggers: List<String>,
    val note: String,
    val urgeLevel: Int,
    val streakLostDays: Int,
)

@Serializable
data class ExportMood(
    val epochDay: Long,
    val score: Int,
    val note: String,
)

fun buildExport(
    cleanSince: Long,
    firstLaunch: Long,
    relapses: List<RelapseRecord>,
    moods: List<MoodEntry>,
): ExportData = ExportData(
    exportedAt = System.currentTimeMillis(),
    cleanSince = cleanSince,
    firstLaunch = firstLaunch,
    relapses = relapses.map {
        ExportRelapse(it.timestamp, it.triggerNames, it.note, it.urgeLevel, it.streakLostDays)
    },
    moods = moods.map { ExportMood(it.epochDay, it.score, it.note) },
)
