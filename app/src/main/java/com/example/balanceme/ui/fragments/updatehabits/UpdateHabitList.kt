package com.example.balanceme.ui.fragments.updatehabits

import android.app.DatePickerDialog
import android.os.Bundle
import android.view.*
import android.widget.*
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.example.balanceme.R
import com.example.balanceme.data.models.Habit
import com.example.balanceme.ui.viewModels.HabitViewModel
import com.example.balanceme.utils.Calculations
import com.wdullaer.materialdatetimepicker.time.TimePickerDialog
import java.util.Calendar

class UpdateHabitList :
    Fragment(R.layout.fragment_update_habit_list2),
    TimePickerDialog.OnTimeSetListener,          // ← material listener
    DatePickerDialog.OnDateSetListener {

    private var title = ""
    private var description = ""
    private var drawableSelected = 0
    private var cleandate = ""
    private var cleantime = ""

    private lateinit var habitViewModel: HabitViewModel
    private val args by navArgs<UpdateHabitListArgs>()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        habitViewModel = ViewModelProvider(this).get(HabitViewModel::class.java)

        val btnConfirm = view.findViewById<TextView>(R.id.btn_confirm_update)
        val etTitle = view.findViewById<EditText>(R.id.et_habitTitle_update)
        val etDesc = view.findViewById<EditText>(R.id.et_habitDescription_update)

        // Prefill fields from selected habit
        etTitle.setText(args.selectedHabit.title)
        etDesc.setText(args.selectedHabit.description)
        cleandate = args.selectedHabit.date
        cleantime = args.selectedHabit.time
        view.findViewById<TextView>(R.id.tv_dateSelected_update).text = "Date: $cleandate"
        view.findViewById<TextView>(R.id.tv_timeSelected_update).text = "Time: $cleantime"
        drawableSelected = args.selectedHabit.iconRes   // keeps old icon unless changed

        btnConfirm.setOnClickListener { updateHabit(view) }

        drawableSelected(view)
        pickDateandTime(view)

        setHasOptionsMenu(true)
    }

    private fun updateHabit(view: View) {
        val etTitle = view.findViewById<EditText>(R.id.et_habitTitle_update)
        val etDesc = view.findViewById<EditText>(R.id.et_habitDescription_update)

        title = etTitle.text.toString().trim()
        description = etDesc.text.toString().trim()

        if (title.isEmpty() || description.isEmpty() || cleandate.isEmpty() || cleantime.isEmpty() || drawableSelected == 0) {
            Toast.makeText(context, "Please fill all the fields", Toast.LENGTH_SHORT).show()
            return
        }

        val habit = Habit(
            id = args.selectedHabit.id,
            title = title,
            description = description,
            iconRes = drawableSelected,
            date = cleandate,
            time = cleantime
        )
        habitViewModel.updateHabits(habit)
        Toast.makeText(context, "Habit updated successfully", Toast.LENGTH_SHORT).show()
        findNavController().navigate(R.id.action_updateHabitList_to_habitList)
    }

    private fun drawableSelected(view: View) {
        val tv = view.findViewById<TextView>(R.id.tv_iconChosen_update)
        val icons = listOf(
            view.findViewById<ImageView>(R.id.icon_bath_update) to R.drawable.bath,
            view.findViewById<ImageView>(R.id.icon_dance_update) to R.drawable.dance,
            view.findViewById<ImageView>(R.id.icon_eat_update) to R.drawable.eat,
            view.findViewById<ImageView>(R.id.icon_study_update) to R.drawable.study
        )

        var selected: ImageView? = null

        // (Optional) visually preselect the current icon
        icons.forEach { (iv, res) ->
            if (res == drawableSelected) {
                iv.isSelected = true
                iv.alpha = 0.6f
                selected = iv
                tv.text = "Selected: ${iv.contentDescription}"
            }
        }

        icons.forEach { (iv, res) ->
            iv.setOnClickListener {
                if (selected === iv) return@setOnClickListener
                selected?.isSelected = false
                selected?.alpha = 1f
                iv.isSelected = true
                iv.alpha = 0.6f
                selected = iv
                drawableSelected = res
                tv.text = "Selected: ${iv.contentDescription}"
            }
        }
    }

    private fun pickDateandTime(view: View) {
        val btnDate = view.findViewById<Button>(R.id.btn_pickDate_update)
        val btnTime = view.findViewById<Button>(R.id.btn_pickTime_update)

        btnDate.setOnClickListener {
            val cal = Calendar.getInstance()
            DatePickerDialog(
                requireContext(),
                this,
                cal.get(Calendar.YEAR),
                cal.get(Calendar.MONTH),
                cal.get(Calendar.DAY_OF_MONTH)
            ).show()
        }

        btnTime.setOnClickListener {
            val cal = Calendar.getInstance()
            TimePickerDialog.newInstance(
                this,
                cal.get(Calendar.HOUR_OF_DAY),
                cal.get(Calendar.MINUTE),
                true
            ).show(childFragmentManager, "time_picker")
        }
    }

    // Date picker callback
    override fun onDateSet(view: DatePicker?, year: Int, month: Int, day: Int) {
        cleandate = Calculations.cleanDate(day, month, year)
        requireView().findViewById<TextView>(R.id.tv_dateSelected_update).text = "Date: $cleandate"
    }

    // Material time picker callback (note the 3 params + second)
    override fun onTimeSet(
        view: TimePickerDialog?, hourOfDay: Int, minute: Int, second: Int
    ) {
        cleantime = Calculations.cleanTime(hourOfDay, minute)
        requireView().findViewById<TextView>(R.id.tv_timeSelected_update).text = "Time: $cleantime"
    }

    override fun onCreateOptionsMenu(menu: Menu, inflater: MenuInflater) {
        inflater.inflate(R.menu.single_item_many, menu)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.itemId == R.id.nav_delete) {
            deleteHabit(args.selectedHabit)
            return true
        }
        return super.onOptionsItemSelected(item)
    }

    private fun deleteHabit(habit: Habit) {
        habitViewModel.deleteHabits(habit)
        Toast.makeText(context, "Habit successfully deleted!", Toast.LENGTH_SHORT).show()
        findNavController().navigate(R.id.action_updateHabitList_to_habitList)
    }
}
