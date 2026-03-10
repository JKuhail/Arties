package co.uk.arties.domain.usecases

import co.uk.arties.domain.models.Home
import co.uk.arties.domain.repository.HomeRepository
import co.uk.arties.data.remote.core.NetworkError
import co.uk.arties.domain.util.Result
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first

class GetHomeUseCase(
    private val homeRepository: HomeRepository
) {
    suspend operator fun invoke(): Result<Home, NetworkError> {
        return homeRepository.getHome().first()
    }

    fun asFlow(): Flow<Result<Home, NetworkError>> {
        return homeRepository.getHome()
    }
}