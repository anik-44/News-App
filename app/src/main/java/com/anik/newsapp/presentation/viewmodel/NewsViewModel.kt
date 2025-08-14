package com.anik.newsapp.presentation.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.anik.newsapp.domain.model.Article
import com.anik.newsapp.domain.usecase.NewsUseCases
import com.anik.newsapp.utils.NewsCategory
import com.anik.newsapp.utils.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class NewsViewModel @Inject constructor(private val newsUseCases: NewsUseCases) : ViewModel() {

    private val _category = MutableStateFlow<NewsCategory>(NewsCategory.GENERAL)
    val category = _category.asStateFlow()


    @OptIn(ExperimentalCoroutinesApi::class)
    val newPagingFlow = _category.flatMapLatest { category ->
        Log.d("NEW", category.toString())
        newsUseCases.getPagedNewsHeadlinesUseCase.invoke(
            category = category,
            country = "us"
        ).cachedIn(viewModelScope)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.Lazily,
        initialValue = PagingData.empty()
    )


    fun selectCategory(category: NewsCategory) {
        _category.value = category
    }

    fun saveBookmark(article: Article) {
        viewModelScope.launch(Dispatchers.IO) {
            newsUseCases.saveBookmarkUseCase(article)
        }
    }

    fun deleteBookmark(article: Article) {
        viewModelScope.launch(Dispatchers.IO) {
            newsUseCases.deleteBookmarkUseCase(article)
        }
    }
}