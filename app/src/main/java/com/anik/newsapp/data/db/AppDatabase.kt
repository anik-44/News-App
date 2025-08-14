package com.anik.newsapp.data.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.anik.newsapp.data.db.dao.ArticleDao
import com.anik.newsapp.data.db.entity.ArticleEntity
import com.anik.newsapp.data.db.entity.ArticleRemoteKeys

@Database(entities = [ArticleEntity::class, ArticleRemoteKeys::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun articleDao(): ArticleDao
}