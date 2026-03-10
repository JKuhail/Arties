package co.uk.arties.data.remote.api

import co.uk.arties.core.Result
import co.uk.arties.domain.models.Home
import co.uk.arties.data.remote.core.NetworkError

interface HomeApi {
    suspend fun getHome(): Result<Home, NetworkError>
}