package com.han.webfluxcoroutine.controller

import com.han.webfluxcoroutine.model.Article
import com.han.webfluxcoroutine.repository.ArticleRepository
import com.han.webfluxcoroutine.service.ReqCreate
import io.kotest.core.spec.style.FunSpec
import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.shouldBe
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.context.ApplicationContext
import org.springframework.http.MediaType
import org.springframework.test.context.ActiveProfiles
import org.springframework.test.web.reactive.server.WebTestClient

@SpringBootTest
@ActiveProfiles("test")
class ArticleControllerTest(
    @Autowired private val controller: ArticleController,
    @Autowired private val repository: ArticleRepository,
    @Autowired private val context: ApplicationContext,
) : StringSpec({

    val client = WebTestClient.bindToController(controller).build()

    beforeTest{
        repository.deleteAll()
    }

    "create"{
        val reqCreate = ReqCreate("title", "description", 1234)
        client.post().uri("/article").accept(MediaType.APPLICATION_JSON)
            .bodyValue(reqCreate)
            .exchange()
            .expectStatus().isCreated
            .expectBody()
            .jsonPath("title").isEqualTo(reqCreate.title)
            .jsonPath("body").isEqualTo(reqCreate.body ?: "")
            .jsonPath("authorId").isEqualTo(reqCreate.authorId ?: 0)
    }

    "get" {
        val created = client.post().uri("/article").accept(MediaType.APPLICATION_JSON)
            .bodyValue(ReqCreate("title", "description", 1234))
            .exchange()
            .expectStatus().isCreated
            .expectBody(Article::class.java)
            .returnResult().responseBody!!

        val read = client.get().uri("/article/${created.id}").accept(MediaType.APPLICATION_JSON)
            .exchange()
            .expectBody(Article::class.java)
            .returnResult().responseBody!!

        read.id shouldBe created.id
        read.title shouldBe created.title
        read.body shouldBe created.body
        read.authorId shouldBe created.authorId
    }


})
