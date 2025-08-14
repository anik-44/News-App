package com.anik.newsapp.domain.usecase.bookmark

import com.anik.newsapp.domain.model.Article
import com.anik.newsapp.domain.repository.NewsRepository
import javax.inject.Inject

class DeleteBookmarkUseCase @Inject constructor(private val newsRepository: NewsRepository) {
    suspend operator fun invoke(article: Article): Result<Unit> {
        return newsRepository.deleteBookmark(article)
    }
}