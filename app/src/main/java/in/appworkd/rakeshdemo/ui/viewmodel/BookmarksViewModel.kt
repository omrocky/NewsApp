package `in`.appworkd.rakeshdemo.ui.viewmodel

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import `in`.appworkd.rakeshdemo.domain.repo.NewsRepository
import javax.inject.Inject
import androidx.lifecycle.viewModelScope
import `in`.appworkd.rakeshdemo.domain.Article
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@HiltViewModel
class BookmarksViewModel @Inject constructor(
    private val repository: NewsRepository
) : ViewModel() {

    /**
     * Room-backed bookmarks.
     * Automatically updates when DB changes.
     */
    val bookmarks: StateFlow<List<Article>> =
        repository.getBookmarks()
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000),
                initialValue = emptyList()
            )

    fun toggleBookmark(article: Article) {
        viewModelScope.launch {
            repository.toggleBookmark(article)
        }
    }
}

