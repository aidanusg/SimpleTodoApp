package com.ilya.todoapp.di

import com.ilya.todoapp.ui.notes.NotesViewModel
import com.ilya.todoapp.ui.tasks.TasksViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val viewModelModule = module {
    viewModel { TasksViewModel(get()) }
    viewModel { NotesViewModel(get()) }
}

