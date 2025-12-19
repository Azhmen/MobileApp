// ui/reminders/HydrationReceiver.kt
package com.example.balanceme.ui.reminders

import android.Manifest
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import androidx.annotation.RequiresPermission
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.example.balanceme.MainActivity
import com.example.balanceme.R
import com.example.balanceme.data.local.HydrationPrefs

class HydrationReceiver : BroadcastReceiver() {
    @RequiresPermission(Manifest.permission.POST_NOTIFICATIONS)
    // ui/reminders/HydrationReceiver.kt
    override fun onReceive(ctx: Context, intent: Intent) {
        val pending = PendingIntent.getActivity(
            ctx, 0, Intent(ctx, MainActivity::class.java),
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val notif = NotificationCompat.Builder(ctx, "hydration")
            .setSmallIcon(R.drawable.ic_water_drop)  // make sure this exists
            .setContentTitle("Time to drink water")
            .setContentText("Stay hydrated 💧")
            .setContentIntent(pending)
            .setAutoCancel(true)
            .build()

        try {
            NotificationManagerCompat.from(ctx).notify((0..9999).random(), notif)
        } catch (_: SecurityException) {
            // user denied POST_NOTIFICATIONS; skip showing
        }

        // re-schedule next reminder
        val mins = HydrationPrefs.getIntervalMinutes(ctx)
        if (mins > 0) AlarmHelper.schedule(ctx, mins)
    }

}
