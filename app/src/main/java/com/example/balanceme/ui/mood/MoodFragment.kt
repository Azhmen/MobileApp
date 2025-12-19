// ui/mood/MoodFragment.kt
package com.example.balanceme.ui.mood

import android.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import android.text.InputType
import android.view.*
import android.widget.Button
import android.widget.EditText
import android.widget.GridLayout
import android.widget.LinearLayout
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.balanceme.R
import com.example.balanceme.data.local.MoodStore
import com.example.balanceme.data.models.MoodEntry
import com.example.balanceme.databinding.FragmentMoodBinding
import com.example.balanceme.utils.Prefs

class MoodFragment : Fragment(R.layout.fragment_mood) {

    private val emojis = listOf("🤩","😀","🙂","😐","😕","😢","😡")
    private var selected = emojis.first()
    private lateinit var adapter: MoodAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val row = view.findViewById<LinearLayout>(R.id.emojiRow)
        val et = view.findViewById<EditText>(R.id.etMoodNote)
        val btn = view.findViewById<Button>(R.id.btnSaveMood)
        val rv = view.findViewById<RecyclerView>(R.id.rvMoods)

        // quick, visual emoji buttons
        emojis.forEach { e ->
            val tv = TextView(requireContext()).apply {
                text = e; textSize = 28f; setPadding(16,8,16,8)
                setOnClickListener { selected = e }
            }
            row.addView(tv)
        }

        adapter = MoodAdapter()
        rv.adapter = adapter
        rv.layoutManager = LinearLayoutManager(requireContext())

        refresh()

        btn.setOnClickListener {
            MoodStore.add(requireContext(),
                MoodEntry(System.currentTimeMillis(), selected, et.text.toString())
            )
            et.setText("")
            refresh()
        }
    }

    private fun refresh() {
        adapter.submit(MoodStore.getAll(requireContext()))
    }
}
