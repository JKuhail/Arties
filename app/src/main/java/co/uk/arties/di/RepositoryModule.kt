package co.uk.arties.di

import co.uk.arties.data.repository.HomeRepositoryImpl
import co.uk.arties.domain.repository.HomeRepository
import co.uk.arties.domain.usecases.GetHomeUseCase
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val repositoryModule = module {
    singleOf(::HomeRepositoryImpl).bind<HomeRepository>()
    singleOf(::GetHomeUseCase)
}