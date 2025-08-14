package com.anik.newsapp.presentation.news


import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.platform.LocalGraphicsContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.paging.LoadState
import androidx.paging.compose.collectAsLazyPagingItems
import com.anik.newsapp.domain.model.Article
import com.anik.newsapp.presentation.components.ErrorView
import com.anik.newsapp.presentation.components.NewsItem
import com.anik.newsapp.presentation.navigation.BottomNavBar
import com.anik.newsapp.presentation.viewmodel.NewsViewModel
import com.anik.newsapp.utils.NewsCategory
import com.anik.newsapp.utils.Resource

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NewsListScreen(
    newsViewModel: NewsViewModel = hiltViewModel(),
    onArticleClick: (Article) -> Unit = {},
) {
    val newsFlow = newsViewModel.newPagingFlow.collectAsLazyPagingItems()

    val categoryState by newsViewModel.category.collectAsState()


    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        Column {
            LazyRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(NewsCategory.entries) { category ->
                    val isSelected = categoryState == category
                    Button(
                        onClick = {
                            newsViewModel.selectCategory(category)
                        }, colors = ButtonDefaults.buttonColors(
                            containerColor = if (isSelected) {
                                MaterialTheme.colorScheme.primary
                            } else MaterialTheme.colorScheme.secondary
                        )
                    ) {
                        Text(category.displayName)
                    }
                }
            }
            LazyColumn {
                items(newsFlow.itemCount) { index ->
                    newsFlow[index]?.let { article ->
                        NewsItem(
                            article = article,
                            isBookmarked = false,
                            onBookmarkClick = { newsViewModel.saveBookmark(article) },
                            onClick = { onArticleClick(article) })
                    }
                }

                newsFlow.apply {
                    when {
                        loadState.refresh is LoadState.Loading -> {
                            item {
                                Box(
                                    modifier = Modifier
                                        .fillMaxSize(),
                                    contentAlignment = Alignment.Center
                                ) {
                                    CircularProgressIndicator()
                                }
                            }
                        }

                        loadState.append is LoadState.Loading -> {
                            item {
                                Box(
                                    modifier = Modifier
                                        .fillMaxSize(),
                                    contentAlignment = Alignment.Center
                                ) {
                                    CircularProgressIndicator()
                                }
                            }
                        }

                        loadState.refresh is LoadState.Error -> {
                            item {
                                val errorMsg =
                                    (loadState.refresh as LoadState.Error).error.message.toString()
                                ErrorView(errorMsg) { }
                            }

                        }
                    }

                }
            }
        }
    }
}