package com.anik.newsapp.data.api

import com.anik.newsapp.data.model.NewsResponse
import com.anik.newsapp.utils.NewsCategory
import retrofit2.http.GET
import retrofit2.http.Query

interface NewsApiService {
    @GET("top-headlines")
    suspend fun getTopHeadlines(
        @Query("apiKey") apiKey: String,
        @Query("country") country: String,
        @Query("category") category: String,
        @Query("page") page: Int,
        @Query("pageSize") pageSize: Int,
    ): NewsResponse

}