package com.qingxin.app.data

import com.qingxin.app.data.db.AppDatabase
import com.qingxin.app.data.model.MoodEntry
import com.qingxin.app.data.model.RelapseRecord
import com.qingxin.app.data.model.Trigger
import kotlinx.coroutines.flow.Flow
import java.time.LocalDate
import java.time.temporal.ChronoUnit

/** 业务仓库：破戒记录 + 心情 + 坚持天数 */
class DiaryRepository(
    private val db: AppDatabase,
    private val settings: SettingsRepository,
) {
    val relapses: Flow<List<RelapseRecord>> = db.relapseDao().getAll()
    val moods: Flow<List<MoodEntry>> = db.moodDao().getAll()
    val appSettings: Flow<AppSettings> = settings.settings

    /** 当前已坚持的天数 */
    suspend fun currentStreakDays(): Int {
        val since = settings.current().cleanSince
        return daysBetween(since, System.currentTimeMillis())
    }

    /**
     * 记录一次破戒：保存记录（含坚持了多久），并把计时重置到此刻。
     * @return 本次坚持的天数
     */
    suspend fun recordRelapse(
        triggers: List<Trigger>,
        note: String,
        urgeLevel: Int,
    ): Int {
        val now = System.currentTimeMillis()
        val lost = currentStreakDays()
        db.relapseDao().insert(
            RelapseRecord(
                timestamp = now,
                triggerNames = triggers.map { it.name },
                note = note.trim(),
                urgeLevel = urgeLevel.coerceIn(1, 5),
                streakLostDays = lost,
            )
        )
        settings.setCleanSince(now)
        return lost
    }

    suspend fun deleteRelapse(record: RelapseRecord) = db.relapseDao().delete(record)

    /** 记录今日心情；同一天重复记录会覆盖旧的 */
    suspend fun recordMood(score: Int, note: String = "") {
        val today = LocalDate.now().toEpochDay()
        db.moodDao().findByDay(today)?.let { db.moodDao().delete(it) }
        db.moodDao().insert(
            MoodEntry(epochDay = today, score = score.coerceIn(1, 5), note = note.trim())
        )
    }

    suspend fun deleteMood(entry: MoodEntry) = db.moodDao().delete(entry)

    suspend fun resetEverything() {
        settings.resetAll()
    }

    companion object {
        fun daysBetween(fromMillis: Long, toMillis: Long): Int {
            val from = LocalDate.ofEpochDay(fromMillis / 86_400_000L)
            val to = LocalDate.ofEpochDay(toMillis / 86_400_000L)
            return ChronoUnit.DAYS.between(from, to).toInt().coerceAtLeast(0)
        }
    }
}
