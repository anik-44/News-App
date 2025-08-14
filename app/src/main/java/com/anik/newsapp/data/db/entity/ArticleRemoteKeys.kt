package com.anik.newsapp.data.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import retrofit2.http.Field

@Entity(tableName = "article_remote_keys")
data class ArticleRemoteKeys(
    @PrimaryKey
    val articleUrl: String,
    val prevKey: Int?,
    val nextKey: Int?,
)