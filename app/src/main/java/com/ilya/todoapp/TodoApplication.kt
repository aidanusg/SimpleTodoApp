package com.ilya.todoapp

import android.app.Application
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin
import com.ilya.todoapp.di.appModule
import com.ilya.todoapp.di.viewModelModule

class TodoApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        
        startKoin {
            androidContext(this@TodoApplication)
            modules(appModule, viewModelModule)
        }
    }
}

