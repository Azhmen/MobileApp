package com.example.balanceme.logic.repository

import androidx.lifecycle.LiveData
import com.example.balanceme.data.models.Habit
import com.example.balanceme.logic.dao.HabitDao

class HabitRepository(private val habitDao: HabitDao) {
    val getAllHabit : LiveData<List<Habit>> = habitDao.getsAllHabits()

    suspend fun addHabit(habit: Habit){
     habitDao.addHabit(habit)
    }

    suspend fun updateHabit(habit: Habit){
        habitDao.updateHabit(habit)
    }
    suspend fun deleteHabit(habit: Habit){
        habitDao.deleteHabit(habit)
    }

    suspend fun deleteAllHabit(){
        habitDao.deleteAll()
    }

}