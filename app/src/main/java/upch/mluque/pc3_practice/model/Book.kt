package upch.mluque.pc3_practice.model

data class BookResponse(
    val items: List<BookItem>?
)

data class BookItem(
    val id: String,
    val volumeInfo: VolumeInfo
)

data class VolumeInfo(
    val title: String,
    val imageLinks: ImageLinks? = null
)

data class ImageLinks(
    val thumbnail: String? = null
)

data class Book(
    val id: String,
    val title: String,
    val thumbnailUrl: String?
)
