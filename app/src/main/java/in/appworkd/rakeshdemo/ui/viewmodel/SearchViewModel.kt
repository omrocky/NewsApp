package `in`.appworkd.rakeshdemo.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.cachedIn
import androidx.paging.map
import dagger.hilt.android.lifecycle.HiltViewModel
import `in`.appworkd.rakeshdemo.domain.repo.NewsRepository
import `in`.appworkd.rakeshdemo.ui.NewsIntent
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SearchViewModel @Inject constructor(
    private val repository: NewsRepository
) : ViewModel() {

    private val intentFlow =
        MutableStateFlow<NewsIntent>(NewsIntent.LoadFeed)

    private val bookmarkedUrls =
        repository.bookmarkedUrls()

    private val feedFlow =
        repository.getTopNews()
            .cachedIn(viewModelScope)

    private fun searchFlow(query: String) =
        repository.searchNews(query)
            .cachedIn(viewModelScope)

    val articles =
        intentFlow
            .flatMapLatest { intent ->
                when (intent) {
                    is NewsIntent.LoadFeed,
                    is NewsIntent.ClearSearch -> feedFlow

                    is NewsIntent.Search ->
                        searchFlow(intent.query)

                    else -> feedFlow
                }
            }
            .combine(bookmarkedUrls) { pagingData, bookmarked ->
                pagingData.map { article ->
                    article.copy(
                        isBookmarked = bookmarked.contains(article.url)
                    )
                }
            }

    fun dispatch(intent: NewsIntent) {
        when (intent) {
            is NewsIntent.ToggleBookmark -> {
                viewModelScope.launch {
                    repository.toggleBookmark(intent.article)
                }
            }

            else -> intentFlow.value = intent
        }
    }
}
