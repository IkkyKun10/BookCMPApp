package org.riezki.bookcmpapp.book.presentation.book_list

import org.riezki.bookcmpapp.book.domain.Book

/**
 * @author riezky maisyar
 */

sealed interface BookListAction {
    data class OnSearchQueryChange(val query: String): BookListAction
    data class OnBookClick(val book: Book): BookListAction
    data class OnTabSelected(val index: Int): BookListAction
}