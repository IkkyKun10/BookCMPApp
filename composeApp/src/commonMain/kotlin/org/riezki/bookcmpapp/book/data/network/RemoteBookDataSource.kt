package org.riezki.bookcmpapp.book.data.network

import org.riezki.bookcmpapp.book.data.dto.BookWorkDto
import org.riezki.bookcmpapp.book.data.dto.SearchResponseDto
import org.riezki.bookcmpapp.core.domain.DataError
import org.riezki.bookcmpapp.core.domain.ResultApp

/**
 * @author riezky maisyar
 */

interface RemoteBookDataSource {
    suspend fun searchBooks(
        query: String,
        resultLimit: Int? = null
    ) : ResultApp<SearchResponseDto, DataError.Remote>

    suspend fun getBookDetails(bookWorkId: String) : ResultApp<BookWorkDto, DataError.Remote>
}