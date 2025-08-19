package org.riezki.bookcmpapp.core.presentation

import bookcmpapp.composeapp.generated.resources.Res
import bookcmpapp.composeapp.generated.resources.error_disk_full
import bookcmpapp.composeapp.generated.resources.error_no_internet
import bookcmpapp.composeapp.generated.resources.error_request_timeout
import bookcmpapp.composeapp.generated.resources.error_serialization
import bookcmpapp.composeapp.generated.resources.error_too_many_requests
import bookcmpapp.composeapp.generated.resources.error_unknown
import org.riezki.bookcmpapp.core.domain.DataError

/**
 * @author riezky maisyar
 */

fun DataError.toUiText(): UiText {
    val stringRes = when (this) {
        DataError.Local.DiskFull -> Res.string.error_disk_full
        DataError.Local.Unknown -> Res.string.error_unknown
        DataError.Remote.RequestTimeout -> Res.string.error_request_timeout
        DataError.Remote.NoInternet -> Res.string.error_no_internet
        DataError.Remote.TooManyRequests -> Res.string.error_too_many_requests
        DataError.Remote.SerializationError -> Res.string.error_serialization
        DataError.Remote.ServerError -> Res.string.error_unknown
        DataError.Remote.Unknown -> Res.string.error_unknown
    }

    return UiText.StringResourceId(stringRes)
}