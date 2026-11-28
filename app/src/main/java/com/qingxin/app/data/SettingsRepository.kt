package com.qingxin.app.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

val Context.settingsDataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

enum class ThemeMode { SYSTEM, LIGHT, DARK }

data class AppSettings(
    /** 本次戒色开始时间 */
    val cleanSince: Long,
    /** 首次启动时间，用于统计总天数 */
    val firstLaunch: Long,
    /** 莫奈动态取色（Android 12+） */
    val dynamicColor: Boolean,
    /** 手动主题色（ThemeSeed.ordinal），关闭莫奈取色时生效 */
    val themeSeed: Int,
    /** 玻璃 Dock 档位：0 紧凑 / 1 标准 / 2 宽大 */
    val dockLevel: Int,
    val themeMode: ThemeMode,
    val reminderEnabled: Boolean,
    val reminderHour: Int,
    val reminderMinute: Int,
    val highRiskReminder: Boolean,
    val highRiskStartHour: Int,
    val highRiskEndHour: Int,
)

class SettingsRepository(private val context: Context) {

    private object Keys {
        val CLEAN_SINCE = longPreferencesKey("clean_since")
        val FIRST_LAUNCH = longPreferencesKey("first_launch")
        val DYNAMIC_COLOR = booleanPreferencesKey("dynamic_color")
        val THEME_SEED = intPreferencesKey("theme_seed")
        val DOCK_LEVEL = intPreferencesKey("dock_level")
        val THEME_MODE = intPreferencesKey("theme_mode")
        val REMINDER_ENABLED = booleanPreferencesKey("reminder_enabled")
        val REMINDER_HOUR = intPreferencesKey("reminder_hour")
        val REMINDER_MINUTE = intPreferencesKey("reminder_minute")
        val HIGH_RISK = booleanPreferencesKey("high_risk")
        val HIGH_RISK_START = intPreferencesKey("high_risk_start")
        val HIGH_RISK_END = intPreferencesKey("high_risk_end")
    }

    val settings: Flow<AppSettings> = context.settingsDataStore.data.map { p ->
        val now = System.currentTimeMillis()
        AppSettings(
            cleanSince = p[Keys.CLEAN_SINCE] ?: now,
            firstLaunch = p[Keys.FIRST_LAUNCH] ?: now,
            dynamicColor = p[Keys.DYNAMIC_COLOR] ?: true,
            themeSeed = p[Keys.THEME_SEED] ?: 0,
            dockLevel = p[Keys.DOCK_LEVEL] ?: 1,
            themeMode = ThemeMode.entries[p[Keys.THEME_MODE] ?: 0],
            reminderEnabled = p[Keys.REMINDER_ENABLED] ?: true,
            reminderHour = p[Keys.REMINDER_HOUR] ?: 22,
            reminderMinute = p[Keys.REMINDER_MINUTE] ?: 0,
            highRiskReminder = p[Keys.HIGH_RISK] ?: true,
            highRiskStartHour = p[Keys.HIGH_RISK_START] ?: 23,
            highRiskEndHour = p[Keys.HIGH_RISK_END] ?: 1,
        )
    }

    suspend fun current(): AppSettings = settings.first()

    suspend fun setCleanSince(time: Long) {
        context.settingsDataStore.edit { it[Keys.CLEAN_SINCE] = time }
    }

    suspend fun setDynamicColor(enabled: Boolean) {
        context.settingsDataStore.edit { it[Keys.DYNAMIC_COLOR] = enabled }
    }

    suspend fun setThemeSeed(seed: Int) {
        context.settingsDataStore.edit { it[Keys.THEME_SEED] = seed }
    }

    suspend fun setDockLevel(level: Int) {
        context.settingsDataStore.edit { it[Keys.DOCK_LEVEL] = level.coerceIn(0, 2) }
    }

    suspend fun setThemeMode(mode: ThemeMode) {
        context.settingsDataStore.edit { it[Keys.THEME_MODE] = mode.ordinal }
    }

    suspend fun setReminder(enabled: Boolean, hour: Int, minute: Int) {
        context.settingsDataStore.edit {
            it[Keys.REMINDER_ENABLED] = enabled
            it[Keys.REMINDER_HOUR] = hour
            it[Keys.REMINDER_MINUTE] = minute
        }
    }

    suspend fun setHighRisk(enabled: Boolean, startHour: Int, endHour: Int) {
        context.settingsDataStore.edit {
            it[Keys.HIGH_RISK] = enabled
            it[Keys.HIGH_RISK_START] = startHour
            it[Keys.HIGH_RISK_END] = endHour
        }
    }

    suspend fun resetAll() {
        context.settingsDataStore.edit {
            val now = System.currentTimeMillis()
            it[Keys.CLEAN_SINCE] = now
            it[Keys.FIRST_LAUNCH] = now
        }
    }
}
