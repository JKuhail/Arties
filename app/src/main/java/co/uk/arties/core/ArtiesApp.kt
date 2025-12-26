package co.uk.arties.core

import android.app.Application
import co.uk.arties.di.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

class ArtiesApp : Application() {

    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(androidContext = this@ArtiesApp)
            androidLogger()
            modules(appModule)
        }
    }
}