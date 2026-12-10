package com.paisapal.notification

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.work.*
import java.util.concurrent.TimeUnit

class ReminderWorker(ctx: Context, params: WorkerParameters) : Worker(ctx, params) {
    override fun doWork(): Result {
        val title = inputData.getString("title") ?: "PaisaPal"
        val msg = inputData.getString("msg") ?: "Reminder"
        val nm = applicationContext.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            nm.createNotificationChannel(NotificationChannel("paisapal", "PaisaPal", NotificationManager.IMPORTANCE_DEFAULT))
        }
        nm.notify(1, NotificationCompat.Builder(applicationContext, "paisapal")
            .setContentTitle(title).setContentText(msg).setSmallIcon(android.R.drawable.ic_dialog_info).build())
        return Result.success()
    }

    companion object {
        fun schedule(ctx: Context, delayMin: Long, title: String, msg: String) {
            val data = workDataOf("title" to title, "msg" to msg)
            val req = OneTimeWorkRequestBuilder<ReminderWorker>()
                .setInitialDelay(delayMin, TimeUnit.MINUTES).setInputData(data).build()
            WorkManager.getInstance(ctx).enqueue(req)
        }
    }
}