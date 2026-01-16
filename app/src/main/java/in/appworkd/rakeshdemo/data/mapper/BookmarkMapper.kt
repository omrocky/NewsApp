package `in`.appworkd.rakeshdemo.data.mapper

import `in`.appworkd.rakeshdemo.data.localdb.ArticleEntity
import `in`.appworkd.rakeshdemo.domain.Article

fun ArticleEntity.toDomain(): Article {
    return Article(
        title = title,
        description = description,
        url = url,
        imageUrl = imageUrl,
        source = source,
        publishedAt = publishedAt,
        isBookmarked = true
    )
}

fun Article.toEntity(): ArticleEntity {
    return ArticleEntity(
        url = url,
        title = title,
        description = description,
        imageUrl = imageUrl,
        source = source,
        publishedAt = publishedAt
    )
}
