package com.macho.newsdaily.di

import app.cash.sqldelight.db.SqlDriver
import com.macho.newsdaily.article.ArticlesViewModel
import com.macho.newsdaily.db.DailyNewsDatabase
import com.macho.newsdaily.db.DatabaseDriverFactory
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject
import org.koin.core.context.startKoin
import org.koin.dsl.module

fun initKoin() {

    val modules = sharedKoinModules + databaseModule

    startKoin {
        modules(modules)
    }
}

class ArticlesInjector : KoinComponent {

    val articlesViewModel: ArticlesViewModel by inject()
}