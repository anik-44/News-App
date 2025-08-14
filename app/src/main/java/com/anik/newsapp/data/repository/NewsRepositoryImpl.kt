package com.anik.newsapp.data.repository

import android.util.Log
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.anik.newsapp.BuildConfig
import com.anik.newsapp.data.api.NewsApiService
import com.anik.newsapp.data.db.AppDatabase
import com.anik.newsapp.data.db.dao.ArticleDao
import com.anik.newsapp.data.db.entity.toDomain
import com.anik.newsapp.data.db.entity.toEntity
import com.anik.newsapp.data.model.toDomain
import com.anik.newsapp.data.paging.NewsPagingSource
import com.anik.newsapp.domain.model.Article
import com.anik.newsapp.domain.repository.NewsRepository
import com.anik.newsapp.utils.NewsCategory
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class NewsRepositoryImpl @Inject constructor(
    private val newsApiService: NewsApiService,
    private val articleDao: ArticleDao,
) : NewsRepository {

    override fun getPagedNewsHeadlines(
        category: NewsCategory,
        country: String,
    ): Flow<PagingData<Article>> {
        return Pager(
            config = PagingConfig(
                pageSize = 20,
                enablePlaceholders = false,
            ), pagingSourceFactory = {
                NewsPagingSource(
                    newsApiService = newsApiService,
                    category = category,
                    apiKey = BuildConfig.api_key,
                    country = country
                )
            }).flow
    }
//    override suspend fun getTopHeadlines(
//        page: Int,
//        pageSize: Int,
//    ): Result<List<Article>> {
//        return try {
//            val response = newsApiService.getTopHeadlines(
//                page = page, pageSize = pageSize, apiKey = BuildConfig.api_key, country = "us"
//            )
//            val articlesList = response.articles.map { it.toDomain() }
//            return Result.success(articlesList)
//        } catch (e: Exception) {
//            Log.e("News", "Error fetching top headlines: ${e.localizedMessage}")
//            Result.failure(e)
//        }
//    }


    override suspend fun saveBookmark(article: Article): Result<Unit> {
        return try {
            articleDao.insertArticle(article.toEntity())
            Result.success(Unit)
        } catch (e: Exception) {
            Log.e("News", "Error saving bookmark: ${e.localizedMessage}")
            return Result.failure(e)
        }
    }

    override suspend fun deleteBookmark(article: Article): Result<Unit> {
        return try {
            articleDao.deleteArticle(article.toEntity())
            Result.success(Unit)

        } catch (e: Exception) {
            Log.e("News", "Error deleting bookmark: ${e.localizedMessage}")
            return Result.failure(e)
        }
    }

    override fun getAllBookmarkedArticles(): Flow<Result<List<Article>>> {
        return articleDao.getAllBookmarkedArticles().map { list ->
            Result.success(list.map { it.toDomain() })
        }.catch { e ->
            Log.e("News", "Error fetching bookmarks: ${e.localizedMessage}")
            emit(Result.failure(e))
        }.flowOn(Dispatchers.IO)
    }
}