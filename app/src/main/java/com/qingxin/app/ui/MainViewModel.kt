package com.qingxin.app.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.qingxin.app.QingXinApplication
import com.qingxin.app.data.AppSettings
import com.qingxin.app.data.DiaryRepository
import com.qingxin.app.data.SettingsRepository
import com.qingxin.app.data.ThemeMode
import com.qingxin.app.data.model.MoodEntry
import com.qingxin.app.data.model.RelapseRecord
import com.qingxin.app.data.model.Trigger
import com.qingxin.app.domain.Stats
import com.qingxin.app.domain.StatsCalculator
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class MainUiState(
    val settings: AppSettings = AppSettings(
        cleanSince = System.currentTimeMillis(),
        firstLaunch = System.currentTimeMillis(),
        dynamicColor = true,
        themeSeed = 0,
        dockLevel = 1,
        themeMode = ThemeMode.SYSTEM,
        reminderEnabled = true,
        reminderHour = 22,
        reminderMinute = 0,
        highRiskReminder = true,
        highRiskStartHour = 23,
        highRiskEndHour = 1,
    ),
    val relapses: List<RelapseRecord> = emptyList(),
    val moods: List<MoodEntry> = emptyList(),
    val stats: Stats = StatsCalculator.calculate(
        currentStreakDays = 0,
        firstLaunchMillis = System.currentTimeMillis(),
        relapses = emptyList(),
        moods = emptyList(),
    ),
)

class MainViewModel(
    private val repo: DiaryRepository,
    private val settingsRepo: SettingsRepository,
) : ViewModel() {

    val uiState: StateFlow<MainUiState> =
        combine(repo.appSettings, repo.relapses, repo.moods) { settings, relapses, moods ->
            val streak = DiaryRepository.daysBetween(settings.cleanSince, System.currentTimeMillis())
            MainUiState(
                settings = settings,
                relapses = relapses,
                moods = moods,
                stats = StatsCalculator.calculate(
                    currentStreakDays = streak,
                    firstLaunchMillis = settings.firstLaunch,
                    relapses = relapses,
                    moods = moods,
                ),
            )
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), MainUiState())

    fun recordRelapse(triggers: List<Trigger>, note: String, urgeLevel: Int, onDone: (Int) -> Unit) {
        viewModelScope.launch {
            val lost = repo.recordRelapse(triggers, note, urgeLevel)
            onDone(lost)
        }
    }

    fun recordMood(score: Int, note: String) {
        viewModelScope.launch { repo.recordMood(score, note) }
    }

    fun deleteRelapse(record: RelapseRecord) {
        viewModelScope.launch { repo.deleteRelapse(record) }
    }

    fun deleteMood(entry: MoodEntry) {
        viewModelScope.launch { repo.deleteMood(entry) }
    }

    fun setThemeMode(mode: ThemeMode) {
        viewModelScope.launch { settingsRepo.setThemeMode(mode) }
    }

    fun setDynamicColor(enabled: Boolean) {
        viewModelScope.launch { settingsRepo.setDynamicColor(enabled) }
    }

    fun setThemeSeed(seed: Int) {
        viewModelScope.launch { settingsRepo.setThemeSeed(seed) }
    }

    fun setDockLevel(level: Int) {
        viewModelScope.launch { settingsRepo.setDockLevel(level) }
    }

    fun setReminder(enabled: Boolean, hour: Int, minute: Int) {
        viewModelScope.launch { settingsRepo.setReminder(enabled, hour, minute) }
    }

    fun setHighRisk(enabled: Boolean, startHour: Int, endHour: Int) {
        viewModelScope.launch { settingsRepo.setHighRisk(enabled, startHour, endHour) }
    }

    fun resetAll(onDone: () -> Unit) {
        viewModelScope.launch {
            repo.resetEverything()
            onDone()
        }
    }
}

/** 把 Application 里的容器接到 ViewModel 工厂上 */
val CreationExtras.qingXinApp: QingXinApplication
    get() = this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as QingXinApplication

object AppViewModelProvider {
    val Factory = viewModelFactory {
        initializer {
            val app = qingXinApp
            MainViewModel(app.container.diaryRepository, app.container.settingsRepository)
        }
    }
}
