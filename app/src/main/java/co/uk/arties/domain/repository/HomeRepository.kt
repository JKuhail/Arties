package co.uk.arties.domain.repository

import co.uk.arties.domain.models.Home
import co.uk.arties.data.remote.core.NetworkError
import co.uk.arties.domain.util.Result
import kotlinx.coroutines.flow.Flow

interface HomeRepository {
    fun getHome(): Flow<Result<Home, NetworkError>>
}