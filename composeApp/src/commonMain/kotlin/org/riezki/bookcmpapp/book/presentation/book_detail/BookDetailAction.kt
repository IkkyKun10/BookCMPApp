package org.riezki.bookcmpapp.book.presentation.book_detail

import org.riezki.bookcmpapp.book.domain.Book

/**
 * @author riezky maisyar
 */

sealed interface BookDetailAction {
    data object OnFavoriteClick : BookDetailAction

    data object OnBackClick : BookDetailAction

    data class OnSelectedBookChange(val book: Book) : BookDetailAction
}