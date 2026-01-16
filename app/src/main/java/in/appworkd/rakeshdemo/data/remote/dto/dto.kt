package `in`.appworkd.rakeshdemo.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class NewsResponse(
    val articles: List<ArticleDto>
)

@Serializable
data class ArticleDto(
    val title: String,
    val description: String?,
    val url: String,
    @SerialName("urlToImage")
    val urlToImage: String?,
    val publishedAt: String,
    val source: SourceDto
)

@Serializable
data class SourceDto(
    val name: String
)



