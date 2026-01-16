package `in`.appworkd.rakeshdemo.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import `in`.appworkd.rakeshdemo.data.paging.NewsPagingSource
import `in`.appworkd.rakeshdemo.data.localdb.BookmarkDao
import `in`.appworkd.rakeshdemo.data.mapper.toDomain
import `in`.appworkd.rakeshdemo.data.mapper.toEntity
import `in`.appworkd.rakeshdemo.data.paging.SearchPagingSource
import `in`.appworkd.rakeshdemo.data.remote.NewsApi
import `in`.appworkd.rakeshdemo.domain.Article
import `in`.appworkd.rakeshdemo.domain.repo.NewsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class NewsRepositoryImpl @Inject constructor(
    private val api: NewsApi,
    private val dao: BookmarkDao
) : NewsRepository {

    override fun getTopNews(): Flow<PagingData<Article>> =
        Pager(PagingConfig(pageSize = 20)) {
            NewsPagingSource(api)
        }.flow

    override fun searchNews(query: String): Flow<PagingData<Article>> =
        Pager(PagingConfig(pageSize = 20)) {
            SearchPagingSource(api, query)
        }.flow

    override fun getBookmarks(): Flow<List<Article>> =
        dao.getBookmarks().map { it.map { entity -> entity.toDomain() } }

    override suspend fun toggleBookmark(article: Article) {
        val entity = article.toEntity()
        if (dao.isBookmarked(entity.url)) {
            dao.delete(entity)
        } else {
            dao.insert(entity)
        }
    }

    override fun bookmarkedUrls(): Flow<Set<String>> =
        dao.getBookmarkedUrls().map { it.toSet() }
}



