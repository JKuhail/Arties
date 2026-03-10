package co.uk.arties.domain.util

/**
 * Cache strategy for repository data fetching
 */
enum class CacheStrategy {
    /**
     * Only fetch from local cache, no network call
     */
    CACHE_ONLY,

    /**
     * Only fetch from network, ignore cache
     */
    NETWORK_ONLY,

    /**
     * Show cache first, then fetch from network and update
     * (Best for UI responsiveness)
     */
    CACHE_FIRST,

    /**
     * Try network first, fallback to cache on error
     */
    NETWORK_FIRST
}
