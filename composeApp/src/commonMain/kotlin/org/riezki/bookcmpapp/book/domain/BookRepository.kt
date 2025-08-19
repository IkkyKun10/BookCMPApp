package org.riezki.bookcmpapp.book.domain

import kotlinx.coroutines.flow.Flow
import org.riezki.bookcmpapp.core.domain.DataError
import org.riezki.bookcmpapp.core.domain.EmptyResult
import org.riezki.bookcmpapp.core.domain.ResultApp

/**
 * @author riezky maisyar
 */

interface BookRepository {
    suspend fun searchBooks(
        query: String
    ) : ResultApp<List<Book>, DataError.Remote>

    suspend fun getBookDescription(
        bookId: String
    ) : ResultApp<String?, DataError>

    fun getFavoriteBooks() : Flow<List<Book>>

    fun isBookFavorite(bookId: String) : Flow<Boolean>

    suspend fun markAsFavorite(book: Book) : EmptyResult<DataError.Local>
    suspend fun deleteFromFavorites(id: String)
}