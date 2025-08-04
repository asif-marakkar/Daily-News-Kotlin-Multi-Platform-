package com.macho.newsdaily.di

import com.macho.newsdaily.article.di.articlesModule

val sharedKoinModules = listOf(
    articlesModule,
    networkModule
)