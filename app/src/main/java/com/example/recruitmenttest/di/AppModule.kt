package com.example.recruitmenttest.di

import com.example.recruitmenttest.data.remote.api.contact.ContactService
import com.example.recruitmenttest.data.remote.api.contact.ContactServiceImpl
import com.example.recruitmenttest.data.remote.api.tour.TourService
import com.example.recruitmenttest.data.remote.api.tour.TourServiceImpl
import com.example.recruitmenttest.data.remote.di.httpClient
import com.example.recruitmenttest.domain.repository.contact.ContactRepository
import com.example.recruitmenttest.domain.repository.contact.ContactRepositoryImpl
import com.example.recruitmenttest.domain.repository.tour.TourRepository
import com.example.recruitmenttest.domain.repository.tour.TourRepositoryImpl
import com.example.recruitmenttest.presentation.detail.TourDetailViewModel
import com.example.recruitmenttest.presentation.home.HomeViewModel
import org.koin.dsl.module

/**
 * Koin for dependency injection in this project
 */
val appModule = module {
    // Network
    single { httpClient }

    // Service
    single<TourService> { TourServiceImpl(get()) }
    single<ContactService> { ContactServiceImpl(get()) }

    // Repository
    single<TourRepository> { TourRepositoryImpl(get() ) }
    single<ContactRepository> { ContactRepositoryImpl(get() ) }

    // Viewmodels
    factory { HomeViewModel(get()) }
    factory { TourDetailViewModel(get()) }
}