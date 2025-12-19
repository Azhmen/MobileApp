package com.example.balanceme.logic.dao

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.balanceme.data.models.Habit

@Dao
interface HabitDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE) //ignore if the db id is same
    suspend fun addHabit(habit: Habit)

    @Update
    suspend fun  updateHabit(habit: Habit)

    @Delete
    suspend fun deleteHabit(habit: Habit)

    @Query("Select * from habits_table order by id desc")
    fun getsAllHabits(): LiveData<List<Habit>>

    @Query("delete from habits_table")
    suspend fun deleteAll()
}