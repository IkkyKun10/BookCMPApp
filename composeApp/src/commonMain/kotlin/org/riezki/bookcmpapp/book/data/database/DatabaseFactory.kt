package org.riezki.bookcmpapp.book.data.database

import androidx.room.RoomDatabase

/**
 * @author riezky maisyar
 */

expect class DatabaseFactory {
    fun create() : RoomDatabase.Builder<FavoriteBookDatabase>
}