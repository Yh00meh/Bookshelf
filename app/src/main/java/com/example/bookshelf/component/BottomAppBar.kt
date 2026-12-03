package com.example.bookshelf.component

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import com.example.bookshelf.ui.theme.BookshelfTheme

sealed class BottomNavScreen(val route: String, val title: String, val icon: ImageVector) {
    object Search : BottomNavScreen("search", "Search", Icons.Default.Search)
    object Bookshelf : BottomNavScreen("bookshelf", "My Bookshelf", Icons.Default.Book)
}

@Composable
fun BookshelfBottomBar(
    currentRoute: String,
    onTabSelected: (BottomNavScreen) -> Unit
) {
    val items = listOf(
        BottomNavScreen.Search,
        BottomNavScreen.Bookshelf
    )

    NavigationBar {
        items.forEach { screen ->
            NavigationBarItem(
                icon = { Icon(screen.icon, contentDescription = screen.title) },
                label = { Text(screen.title) },
                selected = currentRoute == screen.route,
                onClick = { onTabSelected(screen) }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun BookshelfBottomBarPreview() {
    BookshelfTheme {
        BookshelfBottomBar(
            currentRoute = "search",
            onTabSelected = {}
        )
    }
}
