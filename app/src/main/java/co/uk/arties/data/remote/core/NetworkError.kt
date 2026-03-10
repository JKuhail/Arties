package co.uk.arties.data.remote.core

import co.uk.arties.data.remote.core.Error

enum class NetworkError: Error {
    REQUEST_TIMEOUT,
    TOO_MANY_REQUESTS,
    NO_INTERNET_CONNECTION,
    SERIALIZATION_ERROR,
    SERVER_ERROR,
    UNAUTHORIZED,
    NOT_FOUND,
    FORBIDDEN,
    UNKNOWN_ERROR
}