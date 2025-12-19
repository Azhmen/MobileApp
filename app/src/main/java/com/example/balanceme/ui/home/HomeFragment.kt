package com.example.balanceme.ui.home

import android.os.Bundle
import android.view.View
import android.widget.ProgressBar
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.example.balanceme.R
import com.example.balanceme.ui.viewModels.HabitViewModel
import java.text.SimpleDateFormat
import java.util.*

class HomeFragment : Fragment(R.layout.fragment_home) {

    private lateinit var habitViewModel: HabitViewModel
    private lateinit var progressBar: ProgressBar
    private lateinit var tvProgress: TextView

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        progressBar = view.findViewById(R.id.progressHabits)
        tvProgress = view.findViewById(R.id.tvProgress)

        habitViewModel = ViewModelProvider(this).get(HabitViewModel::class.java)

        observeHabits()

        view.findViewById<View>(R.id.cardHabits)
            .setOnClickListener { findNavController().navigate(R.id.habitList) }
        view.findViewById<View>(R.id.cardMood)
            .setOnClickListener { findNavController().navigate(R.id.moodFragment) }
        view.findViewById<View>(R.id.cardHydration)
            .setOnClickListener { findNavController().navigate(R.id.hydrationFragment) }
    }

    private fun observeHabits() {
        habitViewModel.getAllHabit.observe(viewLifecycleOwner) { habits ->
            if (habits.isNullOrEmpty()) {
                progressBar.progress = 0
                tvProgress.text = "No habits yet"
                return@observe
            }

            val total = habits.size
            val done = habits.count { it.isCompleted } // ✅ uses boolean field
            val percent = ((done.toFloat() / total.toFloat()) * 100).toInt()

            progressBar.progress = percent
            tvProgress.text = "$percent% Completed"
        }
    }

}
