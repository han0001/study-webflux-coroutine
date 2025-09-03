package com.han.webfluxcoroutine

import com.han.webfluxcoroutine.model.Article
import com.han.webfluxcoroutine.repository.ArticleRepository
import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.shouldBe
import io.kotest.matchers.shouldNotBe
import kotlinx.coroutines.runBlocking
import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest

@SpringBootTest
class WebfluxCoroutineApplicationTests(
    @Autowired private val repository: ArticleRepository,
): StringSpec({

    "context load".config(false) {
        val prev = repository.count()
        repository.save(Article(title = "title1"))
        val curr = repository.count()
        curr shouldBe prev + 1
    }

})