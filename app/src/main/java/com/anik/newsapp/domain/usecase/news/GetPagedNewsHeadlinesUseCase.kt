package com.anik.newsapp.domain.usecase.news

import androidx.paging.PagingData
import com.anik.newsapp.domain.model.Article
import com.anik.newsapp.domain.repository.NewsRepository
import com.anik.newsapp.utils.NewsCategory
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject


class GetPagedNewsHeadlinesUseCase @Inject constructor(
    private val newsRepository: NewsRepository,
) {
    operator fun invoke(
        category: NewsCategory,
        country: String = "us",
    ): Flow<PagingData<Article>> {
        return newsRepository.getPagedNewsHeadlines(
            category = category,
            country
        )
    }

}