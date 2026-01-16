package `in`.appworkd.rakeshdemo.domain.repo

import androidx.paging.PagingData
import `in`.appworkd.rakeshdemo.domain.Article
import kotlinx.coroutines.flow.Flow

interface NewsRepository {

    fun getTopNews(): Flow<PagingData<Article>>

    fun searchNews(query: String): Flow<PagingData<Article>>

    fun getBookmarks(): Flow<List<Article>>

    suspend fun toggleBookmark(article: Article)

    fun bookmarkedUrls(): Flow<Set<String>>
}


