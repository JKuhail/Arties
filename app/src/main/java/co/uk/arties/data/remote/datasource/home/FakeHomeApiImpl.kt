package co.uk.arties.data.remote.datasource.home

import android.content.Context
import co.uk.arties.core.Result
import co.uk.arties.data.mappers.toHome
import co.uk.arties.data.remote.api.HomeApi
import co.uk.arties.data.remote.core.NetworkError
import co.uk.arties.data.remote.dtos.HomeDto
import co.uk.arties.domain.models.Home
import kotlinx.coroutines.delay
import kotlinx.serialization.json.Json

class FakeHomeApiImpl(
    private val context: Context
) : HomeApi {
    override suspend fun getHome(): Result<Home, NetworkError> {
        delay(800L)

        val json = context.assets
            .open("home.json")
            .bufferedReader()
            .use { it.readText() }

        return Result.Success(Json.decodeFromString<HomeDto>(json).toHome())
    }
}