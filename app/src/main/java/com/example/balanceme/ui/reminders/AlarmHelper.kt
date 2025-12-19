// ui/reminders/AlarmHelper.kt
package com.example.balanceme.ui.reminders

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import java.util.concurrent.TimeUnit

object AlarmHelper {
    private const val REQ_CODE = 1010

    private fun pending(ctx: Context): PendingIntent {
        val i = Intent(ctx, HydrationReceiver::class.java)
        return PendingIntent.getBroadcast(
            ctx, REQ_CODE, i,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
    }

    fun schedule(ctx: Context, minutes: Int) {
        val am = ctx.getSystemService(AlarmManager::class.java)
        val triggerAt = System.currentTimeMillis() + TimeUnit.MINUTES.toMillis(minutes.toLong())
        am.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, triggerAt, pending(ctx))
    }

    fun cancel(ctx: Context) {
        val am = ctx.getSystemService(AlarmManager::class.java)
        am.cancel(pending(ctx))   // ✅ will now match the scheduled one
    }
}
