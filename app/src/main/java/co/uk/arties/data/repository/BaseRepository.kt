package co.uk.arties.data.repository

import co.uk.arties.domain.util.CacheStrategy
import co.uk.arties.data.remote.core.NetworkError
import co.uk.arties.core.Result
import co.uk.arties.core.onError
import co.uk.arties.core.onSuccess
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

/**
 * Abstract base repository that provides caching strategies and reusable data fetching patterns
 *
 * @param Remote Type of remote data source (API)
 * @param Local Type of local data source (Database/Cache)
 * @param Domain Type of domain model returned to presentation layer
 */
abstract class BaseRepository<Remote, Local, Domain>(
    protected val remote: Remote,
    protected val local: Local
) {

    /**
     * Fetch data from remote source
     */
    abstract suspend fun fetchFromRemote(): Result<Domain, NetworkError>

    /**
     * Fetch data from local cache
     */
    abstract suspend fun fetchFromLocal(): Domain?

    /**
     * Save data to local cache
     */
    abstract suspend fun saveToLocal(data: Domain)

    /**
     * Clear local cache
     */
    abstract suspend fun clearLocal()

    /**
     * Get data with specified cache strategy
     *
     * @param strategy How to handle caching
     * @return Flow of Result with domain model or error
     */
    fun getData(strategy: CacheStrategy = CacheStrategy.CACHE_FIRST): Flow<Result<Domain, NetworkError>> = flow {
        when (strategy) {
            CacheStrategy.CACHE_ONLY -> {
                fetchFromLocal()?.let { cached ->
                    emit(Result.Success(cached))
                }
            }

            CacheStrategy.NETWORK_ONLY -> {
                emit(fetchFromRemote())
            }

            CacheStrategy.CACHE_FIRST -> {
                // Emit cache first for immediate UI response
                val cachedData = fetchFromLocal()
                cachedData?.let { cached ->
                    emit(Result.Success(cached))
                }

                // Then fetch fresh data
                val remoteResult = fetchFromRemote()
                remoteResult.onSuccess { data ->
                    saveToLocal(data)
                    // Re-emit if different from cache
                    if (data != cachedData) {
                        emit(Result.Success(data))
                    }
                }.onError { error ->
                    // Only emit error if we don't have cached data
                    if (cachedData == null) {
                        emit(Result.Error(error))
                    }
                }
            }

            CacheStrategy.NETWORK_FIRST -> {
                val remoteResult = fetchFromRemote()

                remoteResult
                    .onSuccess { data ->
                        saveToLocal(data)
                        emit(Result.Success(data))
                    }
                    .onError { _ ->
                        // Fallback to cache on error
                        fetchFromLocal()?.let { cached ->
                            emit(Result.Success(cached))
                        }
                    }

                // Emit error if both network and cache failed
                if (remoteResult is Result.Error && fetchFromLocal() == null) {
                    emit(remoteResult)
                }
            }
        }
    }

    /**
     * Refresh data from network and update cache
     */
    suspend fun refresh(): Result<Domain, NetworkError> {
        return fetchFromRemote().also { result ->
            result.onSuccess { saveToLocal(it) }
        }
    }

    /**
     * Check if cache is available and not stale
     */
    suspend fun hasValidCache(maxAgeMs: Long): Boolean {
        // Override in implementation to check cache timestamp
        return fetchFromLocal() != null
    }
}
