package co.uk.arties.data.remote.core

/**
 * Network configuration for HTTP client
 */
data class NetworkConfig(
    val baseUrl: String = "https://api.arties.co.uk/",
    val isDebug: Boolean = false,
    val useMock: Boolean = false,
    val timeoutMs: Long = 30_000,
    val connectTimeoutMs: Long = 10_000,
    val retryCount: Int = 3,
    val defaultHeaders: Map<String, String> = emptyMap()
)
