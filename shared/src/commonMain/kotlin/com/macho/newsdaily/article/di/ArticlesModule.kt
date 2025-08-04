package com.macho.newsdaily.article.di

import com.macho.newsdaily.article.ArticlesDataSource
import com.macho.newsdaily.article.ArticlesRepository
import com.macho.newsdaily.article.ArticlesService
import com.macho.newsdaily.article.ArticlesUseCase
import com.macho.newsdaily.article.ArticlesViewModel
import org.koin.dsl.module

val articlesModule = module {

    single<ArticlesService> { ArticlesService(get()) }
    single<ArticlesUseCase> { ArticlesUseCase(get()) }
    single<ArticlesViewModel> { ArticlesViewModel(get()) }
    single<ArticlesDataSource> { ArticlesDataSource(get()) }
    single<ArticlesRepository> { ArticlesRepository(get(), get()) }
}