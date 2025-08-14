package com.anik.newsapp.domain.usecase.bookmark

import com.anik.newsapp.domain.model.Article
import com.anik.newsapp.domain.repository.NewsRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetBookmarksUseCase @Inject constructor(private val newsRepository: NewsRepository) {
    suspend operator fun invoke(): Flow<Result<List<Article>>> {
        return newsRepository.getAllBookmarkedArticles()
    }
}