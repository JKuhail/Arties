package co.uk.arties.data.remote.api

import co.uk.arties.domain.models.Home
import co.uk.arties.domain.util.NetworkError
import co.uk.arties.domain.util.Result

interface HomeApi {
    suspend fun getHome(): Result<Home, NetworkError>
}