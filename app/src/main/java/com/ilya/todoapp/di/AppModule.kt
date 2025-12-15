package com.ilya.todoapp.di

import android.content.Context
import androidx.room.Room
import com.ilya.todoapp.data.database.AppDatabase
import com.ilya.todoapp.data.dao.NoteDao
import com.ilya.todoapp.data.dao.TaskDao
import com.ilya.todoapp.data.repository.NoteRepository
import com.ilya.todoapp.data.repository.TaskRepository
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val appModule = module {
    single {
        Room.databaseBuilder(
            androidContext(),
            AppDatabase::class.java,
            "todo_database"
        )
            .fallbackToDestructiveMigration()
            .build()
    }
    
    single<TaskDao> { get<AppDatabase>().taskDao() }
    single<NoteDao> { get<AppDatabase>().noteDao() }
    
    single { TaskRepository(get()) }
    single { NoteRepository(get()) }
}

