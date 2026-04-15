package com.example.recruitmenttest.di

import com.example.recruitmenttest.data.remote.di.httpClient
import org.koin.dsl.module

val appModule = module {
    // Network
    single { httpClient }
}