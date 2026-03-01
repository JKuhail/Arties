package co.uk.arties.data.remote.core

import android.content.Context
import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.engine.mock.MockEngine
import io.ktor.client.engine.mock.respond
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpStatusCode
import io.ktor.http.headersOf

object MockEngineFactory {
    fun create(context: Context): HttpClientEngine {
        return MockEngine { request ->
            when (request.url.encodedPath) {
                "/home" -> {
                    val json = context.assets
                        .open("home.json")
                        .bufferedReader()
                        .use { it.readText() }

                    respond(
                        content = json,
                        status = HttpStatusCode.OK,
                        headers = headersOf(
                            HttpHeaders.ContentType,
                            "application/json"
                        )
                    )
                }

                else -> respond(
                    content = "Not Found",
                    status = HttpStatusCode.NotFound
                )
            }
        }
    }
}