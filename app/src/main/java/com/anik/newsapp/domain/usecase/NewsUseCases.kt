package com.anik.newsapp.domain.usecase

import com.anik.newsapp.domain.usecase.bookmark.DeleteBookmarkUseCase
import com.anik.newsapp.domain.usecase.bookmark.GetBookmarksUseCase
import com.anik.newsapp.domain.usecase.bookmark.SaveBookmarkUseCase
import com.anik.newsapp.domain.usecase.news.GetPagedNewsHeadlinesUseCase

data class NewsUseCases(
    val getPagedNewsHeadlinesUseCase: GetPagedNewsHeadlinesUseCase,
    val getBookmarksUseCase: GetBookmarksUseCase,
    val deleteBookmarkUseCase: DeleteBookmarkUseCase,
    val saveBookmarkUseCase: SaveBookmarkUseCase,
)
