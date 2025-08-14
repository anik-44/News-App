package com.anik.newsapp.presentation.bookmark

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import com.anik.newsapp.domain.model.Article
import com.anik.newsapp.presentation.components.ErrorView
import com.anik.newsapp.presentation.components.NewsItem
import com.anik.newsapp.presentation.viewmodel.BookmarkViewmodel
import com.anik.newsapp.utils.Resource

@Composable
fun BookmarkScreen(
    bookmarkViewmodel: BookmarkViewmodel = hiltViewModel(),
    onArticleClick: (Article) -> Unit = {},
) {
    val bookmarks by bookmarkViewmodel.bookmarks.collectAsState()


    when (bookmarks) {
        is Resource.Error -> {
            val error = (bookmarks as Resource.Error).message
            ErrorView(message = error) { }
        }

        Resource.Loading -> {
            Box(modifier = Modifier.fillMaxSize()) {
                CircularProgressIndicator(
                    modifier = Modifier.align(Alignment.Center)
                )
            }
        }

        is Resource.Success<List<Article>> -> {
            val articleList = (bookmarks as Resource.Success<List<Article>>).data

            if (articleList.isEmpty()) {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("No bookmarks yet.")
                }
            } else {
                LazyColumn {
                    items(articleList) { article ->
                        NewsItem(
                            article = article,
                            isBookmarked = true,
                            onBookmarkClick = { bookmarkViewmodel.deleteBookmark(article) },
                            onClick = { onArticleClick(article) }
                        )
                    }
                }
            }

        }
    }

}
