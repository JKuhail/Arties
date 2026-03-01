package co.uk.arties.di

import co.uk.arties.data.remote.core.HttpClientFactory
import co.uk.arties.data.remote.core.MockEngineFactory
import co.uk.arties.data.remote.api.HomeApi
import co.uk.arties.data.remote.datasource.HomeApiImpl
import io.ktor.client.engine.HttpClientEngine
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val networkModule = module {

    single<HttpClientEngine> {
        MockEngineFactory.create(androidContext())
    }

    single {
        HttpClientFactory.create(get())
    }

    single<HomeApi> {
        HomeApiImpl(get())
    }
}