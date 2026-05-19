package com.mhous33.retrorazr

import android.app.Application
import com.mhous33.retrorazr.core.extensions.logD
import com.mhous33.retrorazr.core.injection.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

class RazrApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        logD { "RazrApplication.onCreate" }
        startKoin {
            androidLogger()
            androidContext(this@RazrApplication)
            modules(appModule)
        }
    }
}
