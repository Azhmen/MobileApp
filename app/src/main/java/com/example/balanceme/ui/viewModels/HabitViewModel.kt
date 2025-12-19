package com.example.balanceme.ui.viewModels

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.balanceme.data.database.HabitListDB
import com.example.balanceme.data.models.Habit
import com.example.balanceme.logic.dao.HabitDao
import com.example.balanceme.logic.repository.HabitRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class HabitViewModel (application: Application): AndroidViewModel(application){
    private val repository : HabitRepository
    val getAllHabit : LiveData<List<Habit>>

    init {
        val habitDao = HabitListDB.getsDatabase(application).habitDao()
        repository = HabitRepository(habitDao)
        getAllHabit = repository.getAllHabit
    }

    fun addHabits(habit: Habit){
        viewModelScope.launch { Dispatchers.IO
            repository.addHabit(habit)
        }

    }

    fun updateHabits(habit: Habit){
        viewModelScope.launch { Dispatchers.IO
            repository.updateHabit(habit)
        }

    }

    fun deleteHabits(habit: Habit){
        viewModelScope.launch { Dispatchers.IO
            repository.deleteHabit(habit)
        }

    }

    fun deleteAllhabits(){
        viewModelScope.launch { Dispatchers.IO
            repository.deleteAllHabit()
        }

    }


}