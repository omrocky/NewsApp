package `in`.appworkd.rakeshdemo.domain

data class Article(
    val title: String,
    val description: String?,
    val url: String,
    val imageUrl: String?,
    val source: String,
    val publishedAt: String,
    val isBookmarked: Boolean = false
)



