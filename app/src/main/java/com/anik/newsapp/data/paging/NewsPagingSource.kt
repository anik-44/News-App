package com.anik.newsapp.data.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.anik.newsapp.data.api.NewsApiService
import com.anik.newsapp.data.model.toDomain
import com.anik.newsapp.domain.model.Article
import com.anik.newsapp.utils.NewsCategory

class NewsPagingSource(
    private val newsApiService: NewsApiService,
    private val category: NewsCategory,
    private val apiKey: String,
    private val country: String,
) : PagingSource<Int, Article>() {
    override fun getRefreshKey(state: PagingState<Int, Article>): Int? {
        return state.anchorPosition?.let { position ->
            val closestPage = state.closestPageToPosition(anchorPosition = position)
            closestPage?.prevKey?.plus(1) ?: closestPage?.nextKey?.minus(1)
        }
    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Article> {
        val page = params.key ?: 1

        return try {
            val response = newsApiService.getTopHeadlines(
                apiKey, country, category.toString().toLowerCase(),
                page = page, pageSize = params.loadSize
            )

            val articles = response.articles.map {
                it.toDomain()
            }

            return LoadResult.Page(
                data = articles,
                prevKey = if (page == 1) null else page - 1,
                nextKey = if (articles.isEmpty()) null else page + 1,
            )

        } catch (e: Exception) {
            return LoadResult.Error(e)
        }
    }

}
