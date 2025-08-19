package org.riezki.bookcmpapp.book.data.database

import androidx.room.RoomDatabaseConstructor

/**
 * @author riezky maisyar
 */

@Suppress("NO_ACTUAL_FOR_EXPECT")
expect object BookDatabaseConstructor : RoomDatabaseConstructor<FavoriteBookDatabase> {
    override fun initialize(): FavoriteBookDatabase
}