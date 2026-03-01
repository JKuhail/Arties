package co.uk.arties.data.repository

import co.uk.arties.data.remote.api.HomeApi
import co.uk.arties.domain.models.Home
import co.uk.arties.domain.repository.HomeRepository
import co.uk.arties.domain.util.NetworkError
import co.uk.arties.domain.util.Result

class HomeRepositoryImpl(
    private val api: HomeApi
) : HomeRepository {
    override suspend fun getHome(): Result<Home, NetworkError> {
        return api.getHome()
    }
}