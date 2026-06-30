package com.anz.anzdemo

import android.app.Application
import com.anz.anzdemo.data.dataModule
import com.anz.anzdemo.feature.users.usersModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class ANZApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@ANZApplication)
            modules(dataModule, usersModule)
        }
    }
}
