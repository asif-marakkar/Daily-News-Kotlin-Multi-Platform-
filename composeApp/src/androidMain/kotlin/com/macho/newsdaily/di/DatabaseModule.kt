package com.macho.newsdaily.di

import app.cash.sqldelight.db.SqlDriver
import com.macho.newsdaily.db.DailyNewsDatabase
import com.macho.newsdaily.db.DatabaseDriverFactory
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val databaseModule = module {

    single<SqlDriver> { DatabaseDriverFactory(androidContext()).createDriver() }

    single<DailyNewsDatabase> { DailyNewsDatabase(get()) }
}