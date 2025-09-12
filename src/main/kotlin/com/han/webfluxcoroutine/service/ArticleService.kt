package com.han.webfluxcoroutine.service

import com.han.webfluxcoroutine.model.Article
import com.han.webfluxcoroutine.repository.ArticleRepository
import kotlinx.coroutines.flow.toList
import org.springframework.stereotype.Service
import kotlin.math.log

@Service
class ArticleService(
    private val repository: ArticleRepository
) {

    suspend fun create(request: ReqCreate): Article {
        return repository.save(request.toArticle())
    }

    suspend fun get(id: Long): Article {
        return repository.findById(id) ?: throw NoArticleFound("This article does not exist")
    }

    suspend fun getAll(title: String? = null): List<Article> {
        if(title == null) {
            return repository.findAll().toList()
        } else {
            return repository.findAllByTitleContains(title).toList()
        }
    }
}

data class ReqCreate(
    val title: String,
    val body: String? = null,
    val authorId: Long? = null,
){
    fun toArticle(): Article {
        return Article(
            title = title,
            body = body,
            authorId =  authorId,
        )
    }
}