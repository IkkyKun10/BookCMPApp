package org.riezki.bookcmpapp.book.presentation.book_list

import org.riezki.bookcmpapp.book.domain.Book
import org.riezki.bookcmpapp.core.presentation.UiText

/**
 * @author riezky maisyar
 */

data class BookListState(
    val searchQuery: String = "Harry Potter",
    val searchResults: List<Book> = emptyList(),
    val favoriteBooks: List<Book> = emptyList(),
    val isLoading: Boolean = false,
    val selectedTabIndex: Int = 0,
    val errorMessage: UiText? = null
)