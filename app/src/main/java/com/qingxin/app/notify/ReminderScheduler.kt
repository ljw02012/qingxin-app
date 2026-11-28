package com.qingxin.app.notify

import android.Manifest
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.Worker
import androidx.work.WorkerParameters
import com.qingxin.app.MainActivity
import com.qingxin.app.QingXinApplication
import com.qingxin.app.R
import java.time.Duration
import java.time.LocalDateTime
import java.time.LocalTime
import java.util.concurrent.TimeUnit

/** 每日提醒 Worker：到点发一条温和的打卡通知 */
class ReminderWorker(context: Context, params: WorkerParameters) : Worker(context, params) {

    override fun doWork(): Result {
        if (ContextCompat.checkSelfPermission(
                applicationContext, Manifest.permission.POST_NOTIFICATIONS
            ) != PackageManager.PERMISSION_GRANTED
        ) return Result.success()

        val open = PendingIntent.getActivity(
            applicationContext, 0,
            Intent(applicationContext, MainActivity::class.java),
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
        )
        val notification = NotificationCompat.Builder(applicationContext, QingXinApplication.CHANNEL_REMINDER)
            .setSmallIcon(R.drawable.ic_launcher_foreground)
            .setContentTitle("清心 · 今日打卡")
            .setContentText("又坚持了一天，来看看你的进度吧。")
            .setContentIntent(open)
            .setAutoCancel(true)
            .build()
        NotificationManagerCompat.from(applicationContext).notify(1001, notification)
        return Result.success()
    }
}

object ReminderScheduler {

    private const val WORK_NAME = "daily_reminder"

    /** 按设置重新安排每日提醒（幂等，可在设置变更后调用） */
    fun reschedule(context: Context) {
        val workManager = WorkManager.getInstance(context)
        // 读取 DataStore 是异步的，这里用一次异步读取后再排程
        val app = context.applicationContext as? QingXinApplication ?: return
        Thread {
            val s = kotlinx.coroutines.runBlocking {
                app.container.settingsRepository.current()
            }
            if (!s.reminderEnabled) {
                workManager.cancelUniqueWork(WORK_NAME)
                return@Thread
            }
            val now = LocalDateTime.now()
            var next = LocalDateTime.of(
                now.toLocalDate(), LocalTime.of(s.reminderHour, s.reminderMinute)
            )
            if (!next.isAfter(now)) next = next.plusDays(1)
            val initialDelay = Duration.between(now, next)

            val request = PeriodicWorkRequestBuilder<ReminderWorker>(1, TimeUnit.DAYS)
                .setInitialDelay(initialDelay.toMinutes(), TimeUnit.MINUTES)
                .build()
            workManager.enqueueUniquePeriodicWork(
                WORK_NAME, ExistingPeriodicWorkPolicy.UPDATE, request
            )
        }.start()
    }

    fun cancel(context: Context) {
        WorkManager.getInstance(context).cancelUniqueWork(WORK_NAME)
    }
}
