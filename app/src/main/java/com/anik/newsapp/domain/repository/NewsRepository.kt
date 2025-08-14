package com.anik.newsapp.domain.repository

import androidx.paging.PagingData
import com.anik.newsapp.data.api.NewsApiService
import com.anik.newsapp.domain.model.Article
import com.anik.newsapp.utils.NewsCategory
import kotlinx.coroutines.flow.Flow

interface NewsRepository {
    fun getPagedNewsHeadlines(
        category: NewsCategory,
        country: String,
    ): Flow<PagingData<Article>>

    suspend fun saveBookmark(article: Article): Result<Unit>
    suspend fun deleteBookmark(article: Article): Result<Unit>
    fun getAllBookmarkedArticles(): Flow<Result<List<Article>>>
}