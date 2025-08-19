package org.riezki.bookcmpapp

import android.app.Application
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.riezki.bookcmpapp.di.initKoin

/**
 * @author riezky maisyar
 */

class BookApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        initKoin {
            androidLogger()
            androidContext(this@BookApplication)
        }
    }
}