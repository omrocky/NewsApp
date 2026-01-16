package `in`.appworkd.rakeshdemo.domain.usecase

import `in`.appworkd.rakeshdemo.domain.Article
import `in`.appworkd.rakeshdemo.domain.repo.NewsRepository
import javax.inject.Inject

class GetTopNewsUseCase @Inject constructor(
    private val repository: NewsRepository
) {
    operator fun invoke() = repository.getTopNews()
}

class ToggleBookmarkUseCase @Inject constructor(
    private val repository: NewsRepository
) {
    suspend operator fun invoke(article: Article) =
        repository.toggleBookmark(article)
}

