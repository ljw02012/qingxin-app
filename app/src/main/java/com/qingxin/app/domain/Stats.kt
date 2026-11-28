package com.qingxin.app.domain

import com.qingxin.app.data.model.MoodEntry
import com.qingxin.app.data.model.RelapseRecord
import com.qingxin.app.data.model.Trigger
import java.time.LocalDate
import java.time.format.DateTimeFormatter

/** 里程碑：坚持到这些天数会解锁成就 */
data class Milestone(val days: Int, val title: String)

val MILESTONES = listOf(
    Milestone(1, "第一步"),
    Milestone(3, "三日之约"),
    Milestone(7, "一周清心"),
    Milestone(14, "两周如新"),
    Milestone(21, "习惯初成"),
    Milestone(30, "满月澄明"),
    Milestone(60, "两月坚稳"),
    Milestone(90, "九十新生"),
    Milestone(180, "半年之功"),
    Milestone(365, "一年清心"),
)

data class MoodPoint(val label: String, val score: Int?)

data class Stats(
    val currentStreakDays: Int,
    val bestStreakDays: Int,
    val totalDays: Int,
    val relapseCount: Int,
    val successRate: Float,
    val triggerCounts: List<Pair<Trigger, Int>>,
    val moodTrend: List<MoodPoint>,
    val achievedMilestones: List<Milestone>,
    val nextMilestone: Milestone?,
    val daysToNextMilestone: Int,
)

object StatsCalculator {

    fun calculate(
        currentStreakDays: Int,
        firstLaunchMillis: Long,
        relapses: List<RelapseRecord>,
        moods: List<MoodEntry>,
    ): Stats {
        val today = LocalDate.now()
        val startDay = LocalDate.ofEpochDay(firstLaunchMillis / 86_400_000L)
        val totalDays = (today.toEpochDay() - startDay.toEpochDay()).toInt().coerceAtLeast(1)

        val best = maxOf(currentStreakDays, relapses.maxOfOrNull { it.streakLostDays } ?: 0)

        val relapseDays = relapses
            .map { LocalDate.ofEpochDay(it.timestamp / 86_400_000L) }
            .toSet()
            .size
        val successRate = ((totalDays - relapseDays).toFloat() / totalDays).coerceIn(0f, 1f)

        val triggerCounts = relapses
            .flatMap { it.triggers }
            .groupingBy { it }
            .eachCount()
            .toList()
            .sortedByDescending { it.second }

        val scoreByDay = moods.associateBy({ it.epochDay }, { it.score })
        val moodTrend = (13 downTo 0).map { offset ->
            val day = today.minusDays(offset.toLong())
            MoodPoint(
                label = day.format(DateTimeFormatter.ofPattern("M/d")),
                score = scoreByDay[day.toEpochDay()],
            )
        }

        val achieved = MILESTONES.filter { it.days <= currentStreakDays }
        val next = MILESTONES.firstOrNull { it.days > currentStreakDays }

        return Stats(
            currentStreakDays = currentStreakDays,
            bestStreakDays = best,
            totalDays = totalDays,
            relapseCount = relapses.size,
            successRate = successRate,
            triggerCounts = triggerCounts,
            moodTrend = moodTrend,
            achievedMilestones = achieved,
            nextMilestone = next,
            daysToNextMilestone = next?.let { it.days - currentStreakDays } ?: 0,
        )
    }
}
