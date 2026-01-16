package `in`.appworkd.rakeshdemo.ui.screen

import android.net.Uri
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.paging.LoadState
import androidx.paging.compose.collectAsLazyPagingItems
import `in`.appworkd.rakeshdemo.ui.NewsIntent
import `in`.appworkd.rakeshdemo.ui.navigation.NavRoutes
import `in`.appworkd.rakeshdemo.ui.viewmodel.SearchViewModel

@Composable
fun SearchScreen(
    navController: NavController,
    viewModel: SearchViewModel = hiltViewModel()
) {
    var query by remember { mutableStateOf("") }

    val articles = viewModel.articles.collectAsLazyPagingItems()

    Column {

        OutlinedTextField(
            value = query,
            onValueChange = {
                query = it

                if (it.isBlank()) {
                    viewModel.dispatch(NewsIntent.ClearSearch)
                } else {
                    viewModel.dispatch(NewsIntent.Search(it))
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            placeholder = { Text("Search news...") }
        )

        LazyColumn {

            items(articles.itemCount) { index ->
                articles[index]?.let {
                    ArticleCard(
                        article = it,
                        onClick = {
                            navController.navigate(
                                "${NavRoutes.ARTICLE_DETAIL}/${Uri.encode(it.url)}"
                            )
                        },
                        onBookmarkClick = {
                            viewModel.dispatch(NewsIntent.ToggleBookmark(it))
                        }
                    )

                }
            }

            if (articles.loadState.refresh is LoadState.Loading) {
                item {
                    CircularProgressIndicator(
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }

            if (articles.loadState.refresh is LoadState.Error) {
                item {
                    Text(
                        "Error loading news",
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }

            if (
                query.isNotBlank() &&
                articles.loadState.refresh is LoadState.NotLoading &&
                articles.itemCount == 0
            ) {
                item {
                    Text(
                        "No results found",
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SearchScreenPreview() {
    SearchScreen(navController = NavController(LocalContext.current))
}

