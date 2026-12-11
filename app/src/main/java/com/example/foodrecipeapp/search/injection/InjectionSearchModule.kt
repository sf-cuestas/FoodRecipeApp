package com.example.foodrecipeapp.search.injection

import com.example.foodrecipeapp.search.data.SearchRepository
import com.example.foodrecipeapp.search.domain.SearchController
import com.example.foodrecipeapp.search.presentation.SearchViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val SearchModule = module {
    single { SearchRepository(get()) }
    single { SearchController(get(), get()) }

    viewModelOf(::SearchViewModel)
}
