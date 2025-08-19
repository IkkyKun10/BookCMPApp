package org.riezki.bookcmpapp.di

import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import org.koin.core.module.Module
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module
import org.riezki.bookcmpapp.book.data.database.DatabaseFactory
import org.riezki.bookcmpapp.book.data.database.FavoriteBookDatabase
import org.riezki.bookcmpapp.book.data.network.KtorRemoteBookDataSource
import org.riezki.bookcmpapp.book.data.network.RemoteBookDataSource
import org.riezki.bookcmpapp.book.data.repository.DefaultBookRepository
import org.riezki.bookcmpapp.book.domain.BookRepository
import org.riezki.bookcmpapp.book.presentation.book_list.BookListViewModel
import org.riezki.bookcmpapp.book.presentation.SelectedBookViewModel
import org.riezki.bookcmpapp.book.presentation.book_detail.BookDetailViewModel
import org.riezki.bookcmpapp.core.data.HttpClientFactory

/**
 * @author riezky maisyar
 */

expect val platformModule: Module

val sharedModule = module {
    single { HttpClientFactory.create(get()) }
    singleOf(::KtorRemoteBookDataSource) bind RemoteBookDataSource::class
    singleOf(::DefaultBookRepository) bind BookRepository::class

    single {
        val bookDatabase = get<DatabaseFactory>().create()
            .setDriver(BundledSQLiteDriver())
            .build()
        bookDatabase
    }

    single {
        val favDao = get<FavoriteBookDatabase>().favoriteBookDao
        favDao
    }

    viewModelOf(::BookListViewModel) // Automatically binds BookListViewModel to Koin
    viewModelOf(::SelectedBookViewModel) // Automatically binds SelectedBookViewModel to Koin
    viewModelOf(::BookDetailViewModel) // Automatically binds SelectedBookViewModel to Koin
}