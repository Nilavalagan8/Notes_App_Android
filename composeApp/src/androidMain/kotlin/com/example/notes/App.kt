package com.example.notes

import android.app.Application
import com.example.notes.data.dataSource.DatabaseDriverFactory
import com.example.notes.di.androidModule
import com.example.notes.di.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin
import org.koin.dsl.module

class NotesApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        val platformModule = module {
            single<DatabaseDriverFactory> { DatabaseDriverFactory(this@NotesApplication) }
        }

        startKoin {
            androidContext(this@NotesApplication)
            modules(appModule, platformModule, androidModule)
        }
    }
}


