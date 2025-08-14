package com.anik.newsapp.data.model

import com.anik.newsapp.domain.model.Article


fun ArticleDto.toDomain(): Article {
    return Article(
        title = title,
        description = description,
        url = url,
        imageUrl = urlToImage,
        publishedAt = publishedAt,
        source = source.name
    )
}

