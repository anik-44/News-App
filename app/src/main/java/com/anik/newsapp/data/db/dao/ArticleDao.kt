package com.anik.newsapp.data.db.dao

import androidx.paging.PagingSource
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.anik.newsapp.data.db.entity.ArticleEntity

@Dao
interface ArticleDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllArticles(articles: List<ArticleEntity>)

    @Query("DELETE from articles")
    suspend fun clearAllArticles()

    @Query("SELECT * FROM articles")
    fun getAllArticles(): PagingSource<Int, ArticleEntity>

//    @Insert(onConflict = OnConflictStrategy.REPLACE)
//    suspend fun insertArticle(article: ArticleEntity)

//    @Delete
//    suspend fun deleteArticle(article: ArticleEntity)

//    @Query("SELECT * FROM bookmarked_articles")
//    fun getAllBookmarkedArticles(): Flow<List<ArticleEntity>>

}