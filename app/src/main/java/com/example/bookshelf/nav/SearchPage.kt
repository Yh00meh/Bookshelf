package com.example.bookshelf.nav

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.bookshelf.component.SearchAppBar
import com.example.bookshelf.component.SearchResultItem
import com.example.bookshelf.ui.viewmodel.SearchViewModel

/**
 * SearchPage component
 * The Presentation of all the search components and the logic of the search page.
 *
 * @param viewModel The ViewModel associated with the search page.
 */
@Composable
fun SearchPage(
    viewModel: SearchViewModel = viewModel()
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
    ) {
        SearchAppBar(
            text = viewModel.searchQuery,
            onTextChange = { viewModel.updateQuery(it) },
            onCloseClicked = { viewModel.updateQuery("") },
            onSearchClicked = { query ->
                viewModel.searchBooks(query)
            },
            onSearchTriggered = {
                viewModel.searchBooks(viewModel.searchQuery)
            }
        )

        when {
            // Show loading spinner while fetching search results from the API
            viewModel.isLoading -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }
            // Show error message if the API search request fails
            viewModel.errorMessage != null -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Error: ${viewModel.errorMessage}",
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }
            // Show empty state prompt when no search has been performed or results are empty
            viewModel.searchResults.isEmpty() -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Search for books to see results",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            // Display the list of search results in a lazy column once successfully loaded
            else -> {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(vertical = 8.dp)
                ) {
                    items(viewModel.searchResults) { book ->
                        SearchResultItem(
                            book = book,
                            onItemClick = {
                                // Handle item click
                            },
                            onButtonClick = {
                                // Handle action button click
                            }
                        )
                    }
                }
            }
        }
    }
}
