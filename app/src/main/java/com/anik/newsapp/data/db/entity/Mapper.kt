package com.anik.newsapp.data.db.entity

import com.anik.newsapp.domain.model.Article

fun ArticleEntity.toDomain(): Article {
    return Article(
        title = title,
        description = description,
        url = url,
        imageUrl = imageUrl,
        publishedAt = publishedAt,
        source = source
    )
}

fun Article.toEntity(): ArticleEntity {
    return ArticleEntity(
        title = title,
        description = description,
        url = url ?: "",
        imageUrl = imageUrl,
        publishedAt = publishedAt,
        source = source
    )

}