package co.uk.arties.di

import co.uk.arties.BuildConfig
import co.uk.arties.data.local.database.ArtiesDatabase
import co.uk.arties.data.local.datastore.UserPreferencesDataStore
import co.uk.arties.data.mappers.HomeMapper
import co.uk.arties.data.remote.core.HttpClientFactory
import co.uk.arties.data.remote.core.NetworkConfig
import co.uk.arties.data.remote.api.HomeApi
import co.uk.arties.data.remote.datasource.home.FakeHomeApiImpl
import co.uk.arties.data.remote.datasource.home.HomeApiImpl
import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.engine.cio.CIO
import kotlinx.serialization.json.Json
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val networkModule = module {

    // JSON configuration
    single {
        Json {
            ignoreUnknownKeys = true
            prettyPrint = true
            isLenient = true
        }
    }

    // Network configuration
    single {
        NetworkConfig(
            baseUrl = "https://api.arties.co.uk/", // Replace with actual API URL
            isDebug = BuildConfig.DEBUG,
            useMock = BuildConfig.DEBUG, // Use mock in debug builds
            timeoutMs = 30_000,
            retryCount = 3
        )
    }

    single<HttpClientEngine> { CIO.create() }

    // HTTP Client
    single {
        HttpClientFactory.create(
            engine = get(),
            config = get()
        )
    }

    // API implementations
    single<HomeApi> {
        val config = get<NetworkConfig>()
        if (config.isDebug && config.useMock) {
            FakeHomeApiImpl(androidContext())
        } else {
            HomeApiImpl(get())
        }
    }
}

val databaseModule = module {

    // JSON configuration
    single {
        Json {
            ignoreUnknownKeys = true
            prettyPrint = true
            isLenient = true
            encodeDefaults = true
        }
    }

    // Mappers
    single { HomeMapper(get()) }

    // Room Database
    single { ArtiesDatabase.getInstance(androidContext()) }

    // DAOs
    single { get<ArtiesDatabase>().homeDao() }

    // DataStore
    single { UserPreferencesDataStore(androidContext()) }
}
