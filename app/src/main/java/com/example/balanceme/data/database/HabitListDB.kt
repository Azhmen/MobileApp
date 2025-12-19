package com.example.balanceme.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import androidx.room.migration.Migration
import com.example.balanceme.data.models.Habit
import com.example.balanceme.logic.dao.HabitDao

@Database(entities = [Habit::class], version = 2, exportSchema = true)
abstract class HabitListDB : RoomDatabase() {

    abstract fun habitDao(): HabitDao

    companion object {
        @Volatile
        private var INSTANCE: HabitListDB? = null

        fun getsDatabase(context: Context): HabitListDB {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    HabitListDB::class.java,
                    "habit_database"          // keep your existing name
                )
                    .addMigrations(MIGRATION_1_2) // ← handle new column
                    // .fallbackToDestructiveMigration() // ← DEV-ONLY: uncomment if you prefer wiping data instead of migrating
                    .build()
                INSTANCE = instance
                instance
            }
        }

        // From v1 → v2: add the new NOT NULL column with a default
        val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    "ALTER TABLE habits_table ADD COLUMN isCompleted INTEGER NOT NULL DEFAULT 0"
                )
            }
        }
    }
}
