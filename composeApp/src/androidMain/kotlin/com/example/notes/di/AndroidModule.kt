package com.example.notes.di

import com.example.notes.ui.detail.DetailViewModel
import com.example.notes.ui.home.HomeViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val androidModule = module {
    viewModel { HomeViewModel(get(), get(),get(),get()) }
    viewModel { DetailViewModel(get(), get(), get()) }
}