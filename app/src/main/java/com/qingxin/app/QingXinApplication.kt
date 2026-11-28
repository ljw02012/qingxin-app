package com.qingxin.app

import android.app.Application
import android.app.NotificationChannel
import android.app.NotificationManager
import com.qingxin.app.data.DiaryRepository
import com.qingxin.app.data.SettingsRepository
import com.qingxin.app.data.db.AppDatabase
import com.qingxin.app.notify.ReminderScheduler

/** 简单依赖容器，避免引入 DI 框架 */
class AppContainer(application: Application) {
    private val database = AppDatabase.get(application)
    val settingsRepository = SettingsRepository(application)
    val diaryRepository = DiaryRepository(database, settingsRepository)
}

class QingXinApplication : Application() {

    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
        createNotificationChannel()
        ReminderScheduler.reschedule(this)
    }

    private fun createNotificationChannel() {
        val manager = getSystemService(NotificationManager::class.java)
        manager.createNotificationChannel(
            NotificationChannel(
                CHANNEL_REMINDER,
                getString(R.string.channel_reminder_name),
                NotificationManager.IMPORTANCE_DEFAULT,
            ).apply {
                description = getString(R.string.channel_reminder_desc)
            }
        )
    }

    companion object {
        const val CHANNEL_REMINDER = "reminder"
    }
}
