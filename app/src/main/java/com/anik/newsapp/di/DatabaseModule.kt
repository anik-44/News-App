package com.anik.newsapp.di

import android.content.Context
import androidx.room.ProvidedTypeConverter
import androidx.room.Room
import com.anik.newsapp.data.db.AppDatabase
import com.anik.newsapp.data.db.dao.ArticleDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class DatabaseModule {

    @Provides
    @Singleton
    fun providesDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context = context,
            klass = AppDatabase::class.java,
            name = "news_db"
        ).build()
    }

    @Provides
    @Singleton
    fun providesArticleDao(database: AppDatabase): ArticleDao {
        return database.articleDao()
    }
}