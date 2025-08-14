package com.anik.newsapp.di

import com.anik.newsapp.domain.repository.NewsRepository
import com.anik.newsapp.domain.usecase.NewsUseCases
import com.anik.newsapp.domain.usecase.bookmark.DeleteBookmarkUseCase
import com.anik.newsapp.domain.usecase.bookmark.GetBookmarksUseCase
import com.anik.newsapp.domain.usecase.bookmark.SaveBookmarkUseCase
import com.anik.newsapp.domain.usecase.news.GetPagedNewsHeadlinesUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class UseCaseModule {

    @Provides
    @Singleton
    fun provideNewsUseCase(newsRepository: NewsRepository): NewsUseCases {
        return NewsUseCases(
            getPagedNewsHeadlinesUseCase = GetPagedNewsHeadlinesUseCase(newsRepository),
            getBookmarksUseCase = GetBookmarksUseCase(newsRepository),
            deleteBookmarkUseCase = DeleteBookmarkUseCase(newsRepository),
            saveBookmarkUseCase = SaveBookmarkUseCase(newsRepository)
        )
    }
}