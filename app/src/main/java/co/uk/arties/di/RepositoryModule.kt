package co.uk.arties.di

import co.uk.arties.data.local.datasource.HomeLocalDataSource
import co.uk.arties.data.local.datasource.HomeLocalDataSourceImpl
import co.uk.arties.data.repository.HomeRepositoryImpl
import co.uk.arties.domain.repository.HomeRepository
import co.uk.arties.domain.usecases.GetHomeUseCase
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

val repositoryModule = module {

    // Local Data Sources
    single<HomeLocalDataSource> {
        HomeLocalDataSourceImpl(
            database = get(),
            mapper = get()
        )
    }

    // Repositories with BaseRepository pattern
    single<HomeRepository> {
        HomeRepositoryImpl(
            remote = get(),
            homeLocal = get<HomeLocalDataSource>()
        )
    }

    // Use Cases
    singleOf(::GetHomeUseCase)
}