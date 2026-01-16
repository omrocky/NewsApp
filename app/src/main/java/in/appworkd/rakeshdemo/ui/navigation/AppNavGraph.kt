package `in`.appworkd.rakeshdemo.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import `in`.appworkd.rakeshdemo.ui.screen.ArticleDetailScreen
import `in`.appworkd.rakeshdemo.ui.screen.BookmarksScreen
import `in`.appworkd.rakeshdemo.ui.screen.SearchScreen

@Composable
fun AppNavGraph(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = BottomNavItem.Search.route,
        modifier = modifier
    ) {

        composable(BottomNavItem.Search.route) {
            SearchScreen(navController = navController)
        }

        composable(BottomNavItem.Bookmarks.route) {
            BookmarksScreen(navController = navController)
        }

        composable(
            route = "${NavRoutes.ARTICLE_DETAIL}/{url}",
            arguments = listOf(
                navArgument("url") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val url = backStackEntry.arguments?.getString("url")!!
            ArticleDetailScreen(articleUrl = url)
        }
    }
}
