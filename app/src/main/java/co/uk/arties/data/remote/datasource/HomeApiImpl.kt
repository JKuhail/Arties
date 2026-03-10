package co.uk.arties.data.remote.datasource

import co.uk.arties.data.mappers.toHome
import co.uk.arties.data.remote.api.HomeApi
import co.uk.arties.data.remote.core.safeCall
import co.uk.arties.data.remote.dtos.HomeDto
import co.uk.arties.domain.models.Home
import co.uk.arties.data.remote.core.NetworkError
import co.uk.arties.domain.util.Result
import co.uk.arties.domain.util.map
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get

class HomeApiImpl(
    private val httpClient: HttpClient
) : HomeApi {
    override suspend fun getHome(): Result<Home, NetworkError> {
        return safeCall<HomeDto> {
            httpClient.get("/home").body()
        }.map { homeDto -> homeDto.toHome() }
    }
}