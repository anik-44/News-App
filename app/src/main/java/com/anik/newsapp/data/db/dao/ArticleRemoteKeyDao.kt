package com.anik.newsapp.data.db.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.anik.newsapp.data.db.entity.ArticleRemoteKeys

@Dao
interface ArticleRemoteKeyDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllArticleRemoteKeys(articleRemoteKeys: List<ArticleRemoteKeys>)

    @Query("DELETE FROM article_remote_keys")
    suspend fun clearAllArticleRemoteKeys()

    @Query("SELECT * FROM article_remote_keys WHERE articleUrl = :url")
    suspend fun getArticleRemoteKey(url: String)

}