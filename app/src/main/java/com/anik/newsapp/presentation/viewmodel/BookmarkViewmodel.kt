package com.anik.newsapp.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.anik.newsapp.domain.model.Article
import com.anik.newsapp.domain.usecase.NewsUseCases
import com.anik.newsapp.utils.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class BookmarkViewmodel @Inject constructor(private val newsUseCases: NewsUseCases) :
    ViewModel() {

    private val _bookmarks = MutableStateFlow<Resource<List<Article>>>(Resource.Loading)
    val bookmarks: StateFlow<Resource<List<Article>>> = _bookmarks


    fun fetchBookmarks() {
        viewModelScope.launch(Dispatchers.IO) {
            _bookmarks.value = Resource.Loading
            newsUseCases.getBookmarksUseCase().collect { result ->
                result.fold(
                    onSuccess = { _bookmarks.value = Resource.Success(it) },
                    onFailure = {
                        _bookmarks.value = Resource.Error(it.localizedMessage ?: "Unknown error")
                    }
                )
            }
        }
    }

    fun deleteBookmark(article: Article) {
        viewModelScope.launch(Dispatchers.IO) {
            newsUseCases.deleteBookmarkUseCase(article)
        }
    }

}