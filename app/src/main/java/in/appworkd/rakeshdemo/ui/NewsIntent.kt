package `in`.appworkd.rakeshdemo.ui

import `in`.appworkd.rakeshdemo.domain.Article

sealed interface NewsIntent {

    data object LoadFeed : NewsIntent

    data class Search(val query: String) : NewsIntent

    data object ClearSearch : NewsIntent

    data class ToggleBookmark(val article: Article) : NewsIntent
}
