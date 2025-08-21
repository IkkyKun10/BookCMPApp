package org.riezki.bookcmpapp.book.data.database

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

/**
 * @author riezky maisyar
 */

@Dao
interface FavoriteBookDao {

    @Upsert
    suspend fun insertFavoriteBook(book: BookEntity)

    @Query("SELECT * FROM BookEntity")
    fun getFavoriteBooks(): Flow<List<BookEntity>>

    @Query("DELETE FROM BookEntity WHERE id = :bookId")
    suspend fun deleteFavoriteBook(bookId: String)

    /*@Query("SELECT EXISTS(SELECT * FROM BookEntity WHERE id = :bookId)")
    suspend fun isFavoriteBook(bookId: String): Boolean*/

    @Query("SELECT * FROM BookEntity WHERE id = :bookId")
    suspend fun getFavoriteBook(bookId: String): BookEntity?

}