package `in`.appworkd.rakeshdemo.data.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import `in`.appworkd.rakeshdemo.data.remote.NewsApi
import `in`.appworkd.rakeshdemo.data.mapper.toDomain
import `in`.appworkd.rakeshdemo.domain.Article

class NewsPagingSource(
    private val api: NewsApi
) : PagingSource<Int, Article>() {

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Article> {
        return try {
            val page = params.key ?: 1
            val response = api.getTopHeadlines(page = page, pageSize = 20)

            LoadResult.Page(
                data = response.articles.map { it.toDomain() },
                prevKey = if (page == 1) null else page - 1,
                nextKey = if (response.articles.isEmpty()) null else page + 1
            )
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, Article>) = null
}
