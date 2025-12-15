package com.ilya.todoapp.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.ilya.todoapp.data.dao.NoteDao
import com.ilya.todoapp.data.dao.TaskDao
import com.ilya.todoapp.data.model.Note
import com.ilya.todoapp.data.model.Task

@Database(
    entities = [Task::class, Note::class],
    version = 2,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun taskDao(): TaskDao
    abstract fun noteDao(): NoteDao
}

