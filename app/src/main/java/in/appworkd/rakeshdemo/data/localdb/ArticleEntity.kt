package `in`.appworkd.rakeshdemo.data.localdb

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "bookmarks")
data class ArticleEntity(
    @PrimaryKey val url: String,
    val title: String,
    val imageUrl: String?,
    val source: String,
    val publishedAt: String,
    val description: String?
)


