package com.han.webfluxcoroutine.repository

import com.han.webfluxcoroutine.model.Article
import kotlinx.coroutines.flow.Flow
import org.springframework.data.repository.kotlin.CoroutineCrudRepository
import org.springframework.stereotype.Repository

@Repository
interface ArticleRepository: CoroutineCrudRepository<Article, Long> {

    fun findAllByTitleContains(title: String): Flow<Article>

}