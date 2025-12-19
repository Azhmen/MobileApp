package com.example.balanceme.ui.hydration

import android.app.AlarmManager
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.balanceme.R
import com.example.balanceme.data.local.HydrationPrefs
import com.example.balanceme.ui.reminders.AlarmHelper

class HydrationFragment : Fragment(R.layout.fragment_hydration) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val et = view.findViewById<EditText>(R.id.etInterval)
        val tv = view.findViewById<TextView>(R.id.tvStatus)
        val btnStart = view.findViewById<Button>(R.id.btnStart)
        val btnStop = view.findViewById<Button>(R.id.btnStop)

        // Show last interval, if any
        HydrationPrefs.getIntervalMinutes(requireContext()).let { last ->
            if (last > 0) {
                et.setText(last.toString())
                tv.text = "Status: running every $last min"
            } else {
                tv.text = "Status: not running"
            }
        }

        btnStart.setOnClickListener {
            val mins = et.text.toString().toIntOrNull() ?: 0
            if (mins <= 0) {
                Toast.makeText(context, "Enter minutes > 0", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Android 12+ needs user approval for exact alarms
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                val am = requireContext().getSystemService(AlarmManager::class.java)
                if (!am.canScheduleExactAlarms()) {
                    val intent = Intent(Settings.ACTION_REQUEST_SCHEDULE_EXACT_ALARM).apply {
                        data = Uri.parse("package:${requireContext().packageName}")
                    }
                    startActivity(intent)
                    Toast.makeText(context, "Allow exact alarms, then tap Start again.", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }
            }

            HydrationPrefs.setIntervalMinutes(requireContext(), mins)
            AlarmHelper.schedule(requireContext(), mins)
            tv.text = "Status: running every $mins min"
            Toast.makeText(context, "Hydration reminders scheduled", Toast.LENGTH_SHORT).show()
        }

        btnStop.setOnClickListener {
            AlarmHelper.cancel(requireContext())
            HydrationPrefs.setIntervalMinutes(requireContext(), 0)
            tv.text = "Status: not running"
            Toast.makeText(context, "Hydration reminders stopped", Toast.LENGTH_SHORT).show()
        }
    }
}
