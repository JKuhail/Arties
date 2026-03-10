package co.uk.arties.data.remote.core

import co.uk.arties.data.remote.core.NetworkError
import co.uk.arties.domain.util.Result
import io.ktor.client.plugins.ClientRequestException
import io.ktor.client.plugins.ServerResponseException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.io.IOException
import kotlinx.serialization.SerializationException

suspend inline fun <reified T> safeCall(
    execute: suspend () -> T
): Result<T, NetworkError> {
    return try {
        Result.Success(execute())
    } catch (_: IOException) {
        Result.Error(NetworkError.NO_INTERNET_CONNECTION)
    } catch (_: SerializationException) {
        Result.Error(NetworkError.SERIALIZATION_ERROR)
    } catch (e: ClientRequestException) {
        handleHttpException(e.response.status.value)
    } catch (_: ServerResponseException) {
        Result.Error(NetworkError.SERVER_ERROR)
    } catch (_: Exception) {
        //make sure that if the coroutine throw a cancellation exception,
        // it is not handled by this generic exception handler.
        // So the main thread will be notified of the cancellation.
        currentCoroutineContext().ensureActive()
        Result.Error(NetworkError.UNKNOWN_ERROR)
    }
}

fun handleHttpException(code: Int): Result.Error<NetworkError> {
    return when (code) {
        401 -> Result.Error(NetworkError.UNAUTHORIZED)
        403 -> Result.Error(NetworkError.FORBIDDEN)
        404 -> Result.Error(NetworkError.NOT_FOUND)
        408 -> Result.Error(NetworkError.REQUEST_TIMEOUT)
        429 -> Result.Error(NetworkError.TOO_MANY_REQUESTS)
        in 500..599 -> Result.Error(NetworkError.SERVER_ERROR)
        else -> Result.Error(NetworkError.UNKNOWN_ERROR)
    }
}