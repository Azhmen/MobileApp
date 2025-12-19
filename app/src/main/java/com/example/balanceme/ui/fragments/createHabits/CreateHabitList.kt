package com.example.balanceme.ui.fragments.createHabits

import android.app.DatePickerDialog

import android.os.Bundle
import android.view.View
import android.widget.DatePicker
import android.widget.ImageButton
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.balanceme.R
import com.example.balanceme.ui.viewModels.HabitViewModel
import com.example.balanceme.utils.Calculations
import com.wdullaer.materialdatetimepicker.time.TimePickerDialog
import java.util.Calendar
import android.widget.EditText
import android.widget.Toast
import androidx.navigation.fragment.findNavController
import com.example.balanceme.data.models.Habit

class CreateHabitList : Fragment(R.layout.fragment_create_habit_list), TimePickerDialog.OnTimeSetListener, DatePickerDialog.OnDateSetListener{
    private var title =""
    private var description =""
    private var drawableSelected = 0
    private var timeStamp =""

    private var day= 0
    private var month = 0
    private var year = 0
    private var hour = 0
    private var minute = 0

    private var cleandate = ""
    private var cleantime = ""

    private  lateinit var habitViewModel: HabitViewModel


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        habitViewModel= ViewModelProvider(this).get(HabitViewModel::class.java)
        var btn_confirm = view.findViewById<TextView>(R.id.btn_confirm)

        btn_confirm.setOnClickListener {
            addHabitToDB(view)
        }
        pickDateandTime(view)
        drawableSelected(view)
    }

    private fun addHabitToDB(view: View){
        val etHabitTitle = view.findViewById<EditText>(R.id.et_habitTitle)
        // if you also need the description
        val etHabitDescription = view.findViewById<EditText>(R.id.et_habitDescription)

        // get its text as String
        title = etHabitTitle.text.toString()
        description = etHabitDescription.text.toString()
        timeStamp ="$cleandate $cleantime"

        if (!(title.isEmpty()|| description.isEmpty()||drawableSelected == 0|| cleantime.isEmpty()||cleandate.isEmpty())){
            val habit = Habit(0,title,description,drawableSelected, cleandate,cleantime)
            habitViewModel.addHabits(habit)
            Toast.makeText(context,"Habits created sucessfully", Toast.LENGTH_SHORT).show()
                findNavController().navigate(R.id.action_createHabitList_to_habitList)
        }else{
            Toast.makeText(context,"Please fill all the fields", Toast.LENGTH_SHORT).show()
        }
    }

    private fun drawableSelected(view: View){
        val tvIconChosen = view.findViewById<TextView>(R.id.tv_iconChosen)

        // List of icons and their drawable IDs
        val icons = listOf(
            view.findViewById<ImageView>(R.id.icon_bath) to R.drawable.bath,
            view.findViewById<ImageView>(R.id.icon_dance) to R.drawable.dance,
            view.findViewById<ImageView>(R.id.icon_eat) to R.drawable.eat,
            view.findViewById<ImageView>(R.id.icon_study) to R.drawable.study
        )

        // Track currently selected icon
        var selectedIconView: ImageView? = null

        // Set click listener for each icon
        for ((iconView, drawableRes) in icons) {
            iconView.setOnClickListener {
                // If same icon tapped, ignore
                if (selectedIconView == iconView) return@setOnClickListener

                // Deselect previous icon
                selectedIconView?.isSelected = false
                selectedIconView?.alpha = 1f

                // Select the new one
                iconView.isSelected = true
                iconView.alpha = 0.6f  // visual feedback (optional)

                // Save references
                selectedIconView = iconView
                drawableSelected = drawableRes

                // Update text
                tvIconChosen.text = "Selected: ${iconView.contentDescription}"
            }
        }
    }



    private fun  pickDateandTime(view: View){
        val btnPickDate = view.findViewById<Button>(R.id.btn_pickDate)
        val btnPickTime = view.findViewById<Button>(R.id.btn_pickTime)


        btnPickDate.setOnClickListener {
            val cal = Calendar.getInstance() // always start from NOW
            val y = cal.get(Calendar.YEAR)
            val m = cal.get(Calendar.MONTH)          // 0-based
            val d = cal.get(Calendar.DAY_OF_MONTH)

            DatePickerDialog(
                requireContext(),
                this,     // DatePickerDialog.OnDateSetListener
                y, m, d
            ).apply {
                // optional: limit selectable range
                // datePicker.minDate = cal.timeInMillis
            }.show()
        }

        btnPickTime.setOnClickListener {
            val cal = Calendar.getInstance()
            val h = cal.get(Calendar.HOUR_OF_DAY)
            val min = cal.get(Calendar.MINUTE)

            TimePickerDialog.newInstance(
                this,     // TimePickerDialog.OnTimeSetListener
                h, min, true
            ).show(childFragmentManager, "time_picker")
        }

    }


    override fun onTimeSet(view: TimePickerDialog?, hourOfDay: Int, minute: Int, second: Int) {
        cleantime = Calculations.cleanTime(hourOfDay, minute)
        requireView().findViewById<TextView>(R.id.tv_timeSelected).text = "Time: $cleantime"
    }
    override fun onDateSet(view: DatePicker?, year: Int, month: Int, dayOfMonth: Int) {
        cleandate = Calculations.cleanDate(dayOfMonth, month, year) // month is 0-based inside
        requireView().findViewById<TextView>(R.id.tv_dateSelected).text = "Date: $cleandate"
    }


    private  fun getCalender(){
        val cal: Calendar = Calendar.getInstance()
        day= cal.get(Calendar.DAY_OF_MONTH)
        month = cal.get(Calendar.MONTH)
        year = cal.get(Calendar.YEAR)

    }
}