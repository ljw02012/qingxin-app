package com.qingxin.app.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

/** 破戒诱因 */
enum class Trigger(val label: String) {
    BOREDOM("无聊"),
    STRESS("压力大"),
    LATE_NIGHT("深夜独处"),
    SOCIAL_MEDIA("刷社交媒体"),
    LONELY("孤独"),
    ANGRY("烦躁生气"),
    TIRED("疲惫"),
    ALCOHOL("喝酒"),
    OTHER("其他");

    companion object {
        fun fromNames(names: List<String>): List<Trigger> =
            names.mapNotNull { name -> entries.firstOrNull { it.name == name } }
    }
}

/**
 * 破戒记录。一次破戒只记一条，用来复盘诱因和统计；
 * streakLostDays 是本次坚持了多久（用于计算历史最佳）。
 */
@Entity(tableName = "relapse_records")
data class RelapseRecord(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val timestamp: Long = System.currentTimeMillis(),
    val triggerNames: List<String> = emptyList(),
    val note: String = "",
    val urgeLevel: Int = 3,
    val streakLostDays: Int = 0,
) {
    val triggers: List<Trigger> get() = Trigger.fromNames(triggerNames)
}

/** 每日心情打卡，一天一条（同一天重复打卡会覆盖） */
@Entity(tableName = "mood_entries")
data class MoodEntry(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val epochDay: Long,
    val timestamp: Long = System.currentTimeMillis(),
    val score: Int, // 1..5
    val note: String = "",
)
