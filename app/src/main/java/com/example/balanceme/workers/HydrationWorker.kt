package com.example.balanceme.workers

// workers/HydrationWorker.kt


import android.content.Context
import androidx.work.Worker
import androidx.work.WorkerParameters
import com.example.balanceme.utils.Notify

class HydrationWorker(ctx: Context, params: WorkerParameters) : Worker(ctx, params) {
    override fun doWork(): Result {
        Notify.showHydration(applicationContext)
        return Result.success()
    }




}
