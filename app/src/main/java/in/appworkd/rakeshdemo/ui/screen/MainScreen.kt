package `in`.appworkd.rakeshdemo.ui.screen

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import `in`.appworkd.rakeshdemo.ui.navigation.AppNavGraph
import `in`.appworkd.rakeshdemo.ui.navigation.BottomNavItem
import `in`.appworkd.rakeshdemo.ui.navigation.BottomNavigationBar

@Composable
fun MainScreen() {

    val navController = rememberNavController()

    val bottomNavItems = listOf(
        BottomNavItem.Search,
        BottomNavItem.Bookmarks
    )

    Scaffold(
        bottomBar = {
            BottomNavigationBar(
                navController = navController,
                items = bottomNavItems
            )
        }
    ) { paddingValues ->

        AppNavGraph(
            navController = navController,
            modifier = Modifier.padding(paddingValues)
        )
    }
}
