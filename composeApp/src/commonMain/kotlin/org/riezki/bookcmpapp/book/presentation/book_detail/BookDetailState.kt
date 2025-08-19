package org.riezki.bookcmpapp.book.presentation.book_detail

import org.riezki.bookcmpapp.book.domain.Book

data class BookDetailState(
    val isLoading: Boolean = false,
    val isFavorite: Boolean = false,
    val book: Book? = null
)
