package upch.mluque.pc3_practice.data

import upch.mluque.pc3_practice.model.Book
import upch.mluque.pc3_practice.network.BooksApiService

interface BooksRepository {
    suspend fun getBooks(query: String): List<Book>
}

class NetworkBooksRepository(
    private val booksApiService: BooksApiService
) : BooksRepository {
    override suspend fun getBooks(query: String): List<Book> {
        return booksApiService.getBooks(query).items?.map { item ->
            Book(
                id = item.id,
                title = item.volumeInfo.title,
                thumbnailUrl = item.volumeInfo.imageLinks?.thumbnail?.replace("http", "https")
            )
        } ?: emptyList()
    }
}
