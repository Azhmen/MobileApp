package com.example.balanceme.ui.fragments.habitlist

import android.os.Bundle
import android.view.Menu
import android.view.MenuInflater
import android.view.MenuItem
import android.view.View
import android.widget.ImageButton
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout
import com.example.balanceme.R
import com.example.balanceme.data.models.Habit
import com.example.balanceme.ui.fragments.habitlist.adapter.HabitListAdapter
import com.example.balanceme.ui.viewModels.HabitViewModel
import com.example.balanceme.R.menu.nav_main

class HabitList : Fragment(R.layout.fragment_habit_list2) {

    private lateinit var habitList: List<Habit>
    private lateinit var habitViewModel: HabitViewModel
    private lateinit var adapter: HabitListAdapter
    private lateinit var rvHabits: RecyclerView

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        rvHabits = view.findViewById(R.id.rv_habits)
        val tvEmpty = view.findViewById<TextView>(R.id.tv_emptyView)
        val swipeToRefresh = view.findViewById<SwipeRefreshLayout>(R.id.swipeToRefresh)
        val fabAdd = view.findViewById<ImageButton>(R.id.fab_add)

        //  Initialize ViewModel
        habitViewModel = ViewModelProvider(this).get(HabitViewModel::class.java)

        //  Initialize adapter with checkbox toggle callback

        adapter = HabitListAdapter { habit, checked ->
            habitViewModel.updateHabits(habit.copy(isCompleted = checked))
        }
        rvHabits.adapter = adapter
        rvHabits.layoutManager = LinearLayoutManager(context)


        //  Observe database
        habitViewModel.getAllHabit.observe(viewLifecycleOwner, Observer {
            habitList = it
            adapter.setData(it)

            if (it.isEmpty()) {
                rvHabits.visibility = View.GONE
                tvEmpty.visibility = View.VISIBLE
            } else {
                rvHabits.visibility = View.VISIBLE
                tvEmpty.visibility = View.GONE
            }
        })


        swipeToRefresh.setOnRefreshListener {
            adapter.setData(habitList)
            swipeToRefresh.isRefreshing = false
        }
        //Add new habit
        fabAdd.setOnClickListener {
            findNavController().navigate(R.id.action_habitList_to_createHabitList)
        }

        setHasOptionsMenu(true)
    }

    override fun onCreateOptionsMenu(menu: Menu, inflater: MenuInflater) {
        inflater.inflate(nav_main, menu)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.nav_delete -> habitViewModel.deleteAllhabits()
        }
        return super.onOptionsItemSelected(item)
    }
}
