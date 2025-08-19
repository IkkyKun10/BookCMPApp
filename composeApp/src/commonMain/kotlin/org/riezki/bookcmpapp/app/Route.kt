package org.riezki.bookcmpapp.app

import kotlinx.serialization.Serializable

/**
 * @author riezky maisyar
 */

sealed interface Route {

    @Serializable
    data object BookGraph : Route

    @Serializable
    data object BookList : Route

    @Serializable
    data class BookDetail(val bookId: String) : Route

}