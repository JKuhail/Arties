package co.uk.arties.domain.usecases

import co.uk.arties.domain.models.Home
import co.uk.arties.domain.repository.HomeRepository
import co.uk.arties.domain.util.NetworkError
import co.uk.arties.domain.util.Result

class GetHomeUseCase(
    private val homeRepository: HomeRepository
) {
    suspend operator fun invoke(): Result<Home, NetworkError> {
        return homeRepository.getHome()
    }
}