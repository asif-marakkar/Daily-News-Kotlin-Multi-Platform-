package com.macho.newsdaily

import android.app.Application
import com.macho.newsdaily.di.databaseModule
import com.macho.newsdaily.di.sharedKoinModules
import com.macho.newsdaily.di.viewModelsModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class NewsDailyApp: Application() {

    override fun onCreate() {
        super.onCreate()
        initKoin()
    }

    private fun initKoin() {
        val modules = sharedKoinModules + viewModelsModule + databaseModule

        startKoin {
            androidContext(this@NewsDailyApp)
            modules(modules)
        }
    }
}