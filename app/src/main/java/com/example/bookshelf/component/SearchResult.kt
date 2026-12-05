package com.example.bookshelf.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.bookshelf.data.local.Book
import com.example.bookshelf.ui.theme.BookshelfTheme


/**
 * SearchResult component
 * Represents a single search result item in the search results list.
 *
 * @param book The book object representing the search result.
 * @param onItemClick Callback to handle item click event.
 * @param onButtonClick Callback to handle button click event.
 */
@Composable
fun SearchResultItem(
    book: Book,
    onItemClick: () -> Unit = {},
    onButtonClick: () -> Unit = {}
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        shape = RoundedCornerShape(8.dp),
        onClick = onItemClick
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            // Left side: Thumbnail, Title, and Author
            Row(
                modifier = Modifier.weight(1f),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Book Thumbnail (Coil AsyncImage or Placeholder Box)
                Box(
                    modifier = Modifier
                        .size(56.dp, 80.dp)
                        .clip(RoundedCornerShape(4.dp))
                        .background(MaterialTheme.colorScheme.surfaceVariant),
                    contentAlignment = Alignment.Center
                ) {
                    // Loads the book cover string from the BookEntity using Coil
                    //If there is no string recieved it will put a default book icon
                    if (book.cover.isNotBlank()) {

                        AsyncImage(
                            model = book.cover,
                            contentDescription = "Book Cover",
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                    } else {
                        Icon(
                            imageVector = Icons.Default.Book,
                            contentDescription = "Book Thumbnail",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                // Title and Author Column
                Column(
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = book.title,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = book.author,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Right side: W.I.P Placeholder Button (This will be the option to add to library)
            IconButton(onClick = onButtonClick) {
                Icon(
                    imageVector = Icons.Default.MoreVert,
                    contentDescription = "Action Button",
                    tint = MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SearchResultItemPreview() {
    BookshelfTheme {
        SearchResultItem(
            book = Book(
                id = 1,
                title = "Jetpack Compose Masterclass",
                author = "Android Developer",
                cover = ""
            )
        )
    }
}
