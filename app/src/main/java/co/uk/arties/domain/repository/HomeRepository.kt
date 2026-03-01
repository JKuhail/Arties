package co.uk.arties.domain.repository

import co.uk.arties.domain.models.Home
import co.uk.arties.domain.util.NetworkError
import co.uk.arties.domain.util.Result

interface HomeRepository {
    suspend fun getHome(): Result<Home, NetworkError>
}