package co.uk.arties.data.remote.core

import io.ktor.client.HttpClient
import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.plugins.HttpRequestRetry
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.logging.ANDROID
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.request.header
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.io.IOException
import kotlinx.serialization.json.Json

object HttpClientFactory {

    fun create(engine: HttpClientEngine, config: NetworkConfig): HttpClient {
        return HttpClient(engine) {

            expectSuccess = true //Enable exceptions in the client

            // Logging
            install(Logging) {
                level = if (config.isDebug) LogLevel.BODY else LogLevel.NONE
                logger = Logger.ANDROID
            }

            // Serialization
            install(ContentNegotiation) {
                json(
                    json = Json {
                        ignoreUnknownKeys = true
                        isLenient = true
                    }
                )
            }

            // Timeouts
            install(HttpTimeout) {
                requestTimeoutMillis = config.timeoutMs
                connectTimeoutMillis = config.connectTimeoutMs
                socketTimeoutMillis = config.timeoutMs
            }

            // Retry mechanism with exponential backoff
            install(HttpRequestRetry) {
                maxRetries = config.retryCount
                retryIf { _, response ->
                    response.status.value in 500..599
                }
                retryOnExceptionIf { _, cause ->
                    cause is IOException
                }
                exponentialDelay(
                    base = 3.0,
                    baseDelayMs = 1000L
                )
            }

            // Default request configuration
            defaultRequest {
                url(config.baseUrl)
                contentType(ContentType.Application.Json)
                config.defaultHeaders.forEach { (key, value) ->
                    header(key, value)
                }
            }
        }
    }
}
