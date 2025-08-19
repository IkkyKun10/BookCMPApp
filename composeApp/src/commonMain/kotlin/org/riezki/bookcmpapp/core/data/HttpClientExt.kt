package org.riezki.bookcmpapp.core.data

import io.ktor.client.call.NoTransformationFoundException
import io.ktor.client.call.body
import io.ktor.client.network.sockets.SocketTimeoutException
import io.ktor.client.statement.HttpResponse
import io.ktor.util.network.UnresolvedAddressException
import kotlinx.coroutines.ensureActive
import org.riezki.bookcmpapp.core.domain.DataError
import org.riezki.bookcmpapp.core.domain.ResultApp
import kotlin.coroutines.coroutineContext

/**
 * @author riezky maisyar
 */

suspend inline fun <reified T> safeCall(
    execute: () -> HttpResponse
) : ResultApp<T, DataError.Remote> {
     val response = try {
        execute()
     } catch (e: SocketTimeoutException) {
         e.printStackTrace()
         return ResultApp.Error(DataError.Remote.RequestTimeout)
     } catch (e: UnresolvedAddressException) {
         e.printStackTrace()
         return ResultApp.Error(DataError.Remote.NoInternet)
     } catch (e: Exception) {
         e.printStackTrace()
         coroutineContext.ensureActive()
         return ResultApp.Error(DataError.Remote.Unknown)
     }

    return responseToResult(response)
}

suspend inline fun <reified T> responseToResult(
    response: HttpResponse
) : ResultApp<T, DataError.Remote> {
    return when (response.status.value) {
        in 200..299 -> {
            try {
                val data = response.body<T>()
                ResultApp.Success(data)
            } catch (e: NoTransformationFoundException) {
                e.printStackTrace()
                return ResultApp.Error(DataError.Remote.SerializationError)
            }
        }
        408 -> ResultApp.Error(DataError.Remote.RequestTimeout)
        429 -> ResultApp.Error(DataError.Remote.TooManyRequests)
        in 500..599 -> ResultApp.Error(DataError.Remote.ServerError)
        else -> ResultApp.Error(DataError.Remote.Unknown)
    }
}