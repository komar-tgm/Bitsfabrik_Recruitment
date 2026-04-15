package com.example.recruitmenttest

import android.app.Application
import com.example.recruitmenttest.di.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class RecruitmentApplication: Application() {
    override fun onCreate() {
        super.onCreate()
        // init Koin
        startKoin {
            androidContext(this@RecruitmentApplication)
            modules(appModule)
        }
    }
}