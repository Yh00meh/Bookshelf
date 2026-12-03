package com.example.bookshelf

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.bookshelf.component.BottomNavScreen
import com.example.bookshelf.component.BookshelfBottomBar
import com.example.bookshelf.component.SearchAppBar
import com.example.bookshelf.component.SearchResultItem
import com.example.bookshelf.data.local.Book
import com.example.bookshelf.data.local.BookDatabase
import com.example.bookshelf.ui.theme.BookshelfTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val database = BookDatabase.getDatabase(applicationContext)

        setContent {
            BookshelfTheme {
                var currentRoute by remember { mutableStateOf(BottomNavScreen.Search.route) }
                var searchQuery by remember { mutableStateOf("") }

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    bottomBar = {
                        BookshelfBottomBar(
                            currentRoute = currentRoute,
                            onTabSelected = { screen ->
                                currentRoute = screen.route
                            }
                        )
                    }
                ) { innerPadding ->
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                    ) {
                        when (currentRoute) {
                            BottomNavScreen.Search.route -> {
                                SearchAppBar(
                                    text = searchQuery,
                                    onTextChange = { searchQuery = it },
                                    onCloseClicked = { searchQuery = "" },
                                    onSearchClicked = { query -> },
                                    onSearchTriggered = {}
                                )
                                SearchResultItem(
                                    book = Book(
                                        title = "Jetpack Compose Guide",
                                        author = "Android Expert",
                                        cover = ""
                                    )
                                )
                            }
                            BottomNavScreen.Bookshelf.route -> {
                                Box(
                                    modifier = Modifier.fillMaxSize(),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(text = "My Bookshelf Page")
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
