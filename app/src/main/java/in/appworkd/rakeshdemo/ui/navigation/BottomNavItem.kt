package `in`.appworkd.rakeshdemo.ui.navigation

import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Home

sealed class BottomNavItem(
    val route: String,
    val label: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector
) {
    object Search : BottomNavItem(
        route = "search",
        label = "Feed",
        icon = androidx.compose.material.icons.Icons.Default.Home
    )

    object Bookmarks : BottomNavItem(
        route = "bookmarks",
        label = "Bookmarks",
        icon = androidx.compose.material.icons.Icons.Default.Bookmark
    )
}
