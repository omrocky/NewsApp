package `in`.appworkd.rakeshdemo.data.mapper

import `in`.appworkd.rakeshdemo.data.remote.dto.ArticleDto
import `in`.appworkd.rakeshdemo.domain.Article

fun ArticleDto.toDomain(): Article {
    return Article(
        title = title,
        description = description,
        url = url,
        imageUrl = urlToImage,
        source = source.name,
        publishedAt = publishedAt,
        isBookmarked = false
    )
}
