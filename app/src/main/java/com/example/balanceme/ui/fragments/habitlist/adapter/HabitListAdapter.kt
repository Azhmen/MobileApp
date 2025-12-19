package com.example.balanceme.ui.fragments.habitlist.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.ImageView
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.navigation.findNavController
import androidx.recyclerview.widget.RecyclerView
import com.example.balanceme.R
import com.example.balanceme.data.models.Habit
import com.example.balanceme.ui.fragments.habitlist.HabitListDirections
import com.example.balanceme.utils.Calculations

class HabitListAdapter(
    private val onToggleCompleted: (Habit, Boolean) -> Unit
) : RecyclerView.Adapter<HabitListAdapter.MyViewHolder>() {

    private var habitList = emptyList<Habit>()

    inner class MyViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val cardView: CardView = itemView.findViewById(R.id.cv_cardView)
        val habitIcon: ImageView = itemView.findViewById(R.id.habit_icon)
        val habitTitle: TextView = itemView.findViewById(R.id.habit_item_title)
        val habitDescription: TextView = itemView.findViewById(R.id.habit_item_des)
        val habitDate: TextView = itemView.findViewById(R.id.chip_date)
        val habitTime: TextView = itemView.findViewById(R.id.chip_time)
        val habitTag: TextView = itemView.findViewById(R.id.chip_tag)
        val habitDaysAgo: TextView = itemView.findViewById(R.id.habit_item_days)
        val checkDone: CheckBox = itemView.findViewById(R.id.checkDone)

        init {
            cardView.setOnClickListener {
                val position = adapterPosition
                if (position != RecyclerView.NO_POSITION) {
                    val action = HabitListDirections
                        .actionHabitListToUpdateHabitList(habitList[position])
                    itemView.findNavController().navigate(action)
                }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.recycler_habbit_item, parent, false)
        return MyViewHolder(view)
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        val currentHabit = habitList[position]

        holder.habitIcon.setImageResource(currentHabit.iconRes)
        holder.habitTitle.text = currentHabit.title
        holder.habitDescription.text = currentHabit.description
        holder.habitDate.text = Calculations.calTimeBetweenDates(currentHabit.date)
        holder.habitTime.text = "Since: ${currentHabit.time}"
        holder.habitTag.text = "Health"
        holder.habitDaysAgo.text = Calculations.calTimeBetweenDates(currentHabit.date)

        holder.checkDone.setOnCheckedChangeListener(null)
        holder.checkDone.isChecked = currentHabit.isCompleted
        holder.checkDone.setOnCheckedChangeListener { _, checked ->
            val pos = holder.adapterPosition
            if (pos != RecyclerView.NO_POSITION) {
                onToggleCompleted(habitList[pos], checked)
            }
        }

        // Optional fade for completed habits
        holder.itemView.alpha = if (currentHabit.isCompleted) 0.6f else 1f
    }

    override fun getItemCount(): Int = habitList.size

    fun setData(habit: List<Habit>) {
        this.habitList = habit
        notifyDataSetChanged()
    }
}
