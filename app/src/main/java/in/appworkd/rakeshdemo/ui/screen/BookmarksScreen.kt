package `in`.appworkd.rakeshdemo.ui.screen

import android.net.Uri
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import `in`.appworkd.rakeshdemo.ui.navigation.NavRoutes
import `in`.appworkd.rakeshdemo.ui.viewmodel.BookmarksViewModel

@Composable
fun BookmarksScreen(
    navController: NavController,
    viewModel: BookmarksViewModel = hiltViewModel()
) {
    val bookmarks by viewModel.bookmarks.collectAsState()

    LazyColumn {
        items(
            items = bookmarks,
            key = { it.url }
        ) { article ->
            ArticleCard(
                article = article,
                onClick = {
                    navController.navigate(
                        "${NavRoutes.ARTICLE_DETAIL}/${Uri.encode(article.url)}"
                    )
                },
                onBookmarkClick = {
                    viewModel.toggleBookmark(it)
                }
            )
        }
    }
}









