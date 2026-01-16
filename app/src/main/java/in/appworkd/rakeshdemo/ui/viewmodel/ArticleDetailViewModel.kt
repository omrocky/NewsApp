package `in`.appworkd.rakeshdemo.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import `in`.appworkd.rakeshdemo.domain.Article
import `in`.appworkd.rakeshdemo.domain.repo.NewsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ArticleDetailViewModel @Inject constructor(
    private val repository: NewsRepository
) : ViewModel() {

    fun isBookmarked(url: String): Flow<Boolean> =
        repository.bookmarkedUrls().map { it.contains(url) }

    fun toggleBookmark(url: String) {
        viewModelScope.launch {
            // Minimal article for bookmark
            repository.toggleBookmark(
                Article(
                    url = url,
                    title = "",
                    description = null,
                    imageUrl = null,
                    source = "",
                    publishedAt = ""
                )
            )
        }
    }
}