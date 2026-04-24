package upch.mluque.pc3_practice.network

import retrofit2.http.GET
import retrofit2.http.Query
import upch.mluque.pc3_practice.model.BookResponse

interface BooksApiService {
    @GET("volumes")
    suspend fun getBooks(@Query("q") query: String): BookResponse
}
