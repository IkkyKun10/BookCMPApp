package org.riezki.bookcmpapp.core.domain

/**
 * @author riezky maisyar
 */

sealed interface DataError : ErrorApp {
    enum class Remote: DataError {
        RequestTimeout,
        NoInternet,
        TooManyRequests,
        SerializationError,
        ServerError,
        Unknown
    }

    enum class Local: DataError {
        DiskFull,
        Unknown
    }
}