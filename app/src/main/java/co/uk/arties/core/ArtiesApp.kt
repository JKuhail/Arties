package co.uk.arties.core

import android.app.Application
import co.uk.arties.di.databaseModule
import co.uk.arties.di.networkModule
import co.uk.arties.di.repositoryModule
import co.uk.arties.di.viewModelModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

class ArtiesApp : Application() {

    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(androidContext = this@ArtiesApp)
            androidLogger()
            modules(
                viewModelModule,
                networkModule,
                databaseModule,
                repositoryModule
            )
        }
    }
}