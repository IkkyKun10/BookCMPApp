package org.riezki.bookcmpapp.core.domain

/**
 * @author riezky maisyar
 */

sealed interface ResultApp<out D, out E: ErrorApp> {
    data class Success<out D>(val data: D): ResultApp<D, Nothing>
    data class Error<out E: ErrorApp>(val error: E):
        ResultApp<Nothing, E>
}

inline fun <T, E: ErrorApp, R> ResultApp<T, E>.map(map: (T) -> R): ResultApp<R, E> {
    return when(this) {
        is ResultApp.Error -> ResultApp.Error(error)
        is ResultApp.Success -> ResultApp.Success(map(data))
    }
}

fun <T, E: ErrorApp> ResultApp<T, E>.asEmptyDataResult(): EmptyResult<E> {
    return map {  }
}

inline fun <T, E: ErrorApp> ResultApp<T, E>.onSuccess(action: (T) -> Unit): ResultApp<T, E> {
    return when(this) {
        is ResultApp.Error -> this
        is ResultApp.Success -> {
            action(data)
            this
        }
    }
}
inline fun <T, E: ErrorApp> ResultApp<T, E>.onError(action: (E) -> Unit): ResultApp<T, E> {
    return when(this) {
        is ResultApp.Error -> {
            action(error)
            this
        }
        is ResultApp.Success -> this
    }
}

typealias EmptyResult<E> = ResultApp<Unit, E>