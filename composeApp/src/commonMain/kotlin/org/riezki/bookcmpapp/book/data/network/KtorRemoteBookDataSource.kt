package org.riezki.bookcmpapp.book.data.network

import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.http.parameters
import org.riezki.bookcmpapp.book.data.dto.BookWorkDto
import org.riezki.bookcmpapp.book.data.dto.SearchResponseDto
import org.riezki.bookcmpapp.core.data.safeCall
import org.riezki.bookcmpapp.core.domain.DataError
import org.riezki.bookcmpapp.core.domain.ResultApp

/**
 * @author riezky maisyar
 */

private const val BASE_URL = "https://openlibrary.org"

class KtorRemoteBookDataSource(
    private val httpClient: HttpClient
) : RemoteBookDataSource {

    override suspend fun searchBooks(
        query: String,
        resultLimit: Int?
    ) : ResultApp<SearchResponseDto, DataError.Remote> {
        return safeCall<SearchResponseDto> {
            httpClient.get(
                urlString = "$BASE_URL/search.json",
            ) {
                /*parameters {
                    println("Block parameters called")

                    this.append("q", query)
                    if (resultLimit != null) {
                        this.append("limit", resultLimit.toString())
                    }
                    this.append("language", "en")
                    this.append(
                        "fields",
                        "key,title,author_name,author_key,cover_edition_key,cover_i,ratings_average,ratings_count,first_publish_year,language,number_of_pages_median,edition_count"
                    )
                }*/
                parameter("q", query)
                parameter("limit", resultLimit)
                parameter("language", "eng")
                parameter("fields", "key,title,author_name,author_key,cover_edition_key,cover_i,ratings_average,ratings_count,first_publish_year,language,number_of_pages_median,edition_count")

            }
        }
    }

    override suspend fun getBookDetails(bookWorkId: String) : ResultApp<BookWorkDto, DataError.Remote> {
        return safeCall<BookWorkDto> {
            httpClient.get(
                urlString = "$BASE_URL/works/$bookWorkId.json"
            )
        }
    }
}