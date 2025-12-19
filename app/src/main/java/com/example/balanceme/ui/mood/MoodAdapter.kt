package com.example.balanceme.ui.mood

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.balanceme.R
import com.example.balanceme.data.models.MoodEntry
import com.example.balanceme.utils.Prefs
import java.text.DateFormat
import java.text.SimpleDateFormat
import java.util.*
class MoodAdapter : RecyclerView.Adapter<MoodAdapter.VH>() {
    private var items: List<MoodEntry> = emptyList()
    inner class VH(v: View): RecyclerView.ViewHolder(v) {
        val emoji: TextView = v.findViewById(R.id.tvEmoji)
        val note: TextView = v.findViewById(R.id.tvNote)
        val time: TextView = v.findViewById(R.id.tvTime)
    }
    override fun onCreateViewHolder(p: ViewGroup, t: Int): VH {
        val v = LayoutInflater.from(p.context).inflate(R.layout.item_mood, p, false)
        return VH(v)
    }
    override fun onBindViewHolder(h: VH, i: Int) {
        val m = items[i]
        h.emoji.text = m.emoji
        h.note.text = if (m.note.isBlank()) "(no note)" else m.note
        h.time.text = DateFormat.getDateTimeInstance().format(Date(m.time))
    }
    override fun getItemCount() = items.size
    fun submit(list: List<MoodEntry>) { items = list; notifyDataSetChanged() }
}
