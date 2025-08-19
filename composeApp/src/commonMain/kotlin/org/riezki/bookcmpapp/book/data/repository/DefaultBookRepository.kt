package org.riezki.bookcmpapp.book.data.repository

import androidx.sqlite.SQLiteException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.riezki.bookcmpapp.book.data.database.FavoriteBookDao
import org.riezki.bookcmpapp.book.data.mapper.toBook
import org.riezki.bookcmpapp.book.data.mapper.toBookEntity
import org.riezki.bookcmpapp.book.data.network.RemoteBookDataSource
import org.riezki.bookcmpapp.book.domain.Book
import org.riezki.bookcmpapp.book.domain.BookRepository
import org.riezki.bookcmpapp.core.domain.DataError
import org.riezki.bookcmpapp.core.domain.EmptyResult
import org.riezki.bookcmpapp.core.domain.ResultApp
import org.riezki.bookcmpapp.core.domain.map

/**
 * @author riezky maisyar
 */

class DefaultBookRepository(
    private val remoteBookDataSource: RemoteBookDataSource,
    private val favoriteBookDao: FavoriteBookDao
) : BookRepository {

    override suspend fun searchBooks(query: String): ResultApp<List<Book>, DataError.Remote> {
        return remoteBookDataSource
            .searchBooks(query = query)
            .map { dto ->
                dto.results.map { it.toBook() }
            }
    }

    override suspend fun getBookDescription(bookId: String): ResultApp<String?, DataError> {
        val localResult = favoriteBookDao.getFavoriteBook(bookId)

        return if (localResult == null) {
            remoteBookDataSource
                .getBookDetails(bookId)
                .map { it.description }
        } else {
            ResultApp.Success(localResult.description)
        }
    }

    override fun getFavoriteBooks(): Flow<List<Book>> {
        return favoriteBookDao
            .getFavoriteBooks()
            .map { entities ->
                entities.map { it.toBook() }
            }
    }

    override fun isBookFavorite(bookId: String): Flow<Boolean> {
        return favoriteBookDao
            .getFavoriteBooks()
            .map { entities ->
                entities.any { it.id == bookId }
            }
    }

    override suspend fun markAsFavorite(book: Book): EmptyResult<DataError.Local> {
        return try {
            favoriteBookDao.insertFavoriteBook(book.toBookEntity())
            ResultApp.Success(Unit)
        } catch (e: SQLiteException) {
            e.printStackTrace()
            ResultApp.Error(DataError.Local.DiskFull)
        }
    }

    override suspend fun deleteFromFavorites(id: String) {
        favoriteBookDao.deleteFavoriteBook(id)
    }
}