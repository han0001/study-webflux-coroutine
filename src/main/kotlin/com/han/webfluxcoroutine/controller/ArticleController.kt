package com.han.webfluxcoroutine.controller

import com.han.bone.util.logging.log
import com.han.webfluxcoroutine.model.Article
import com.han.webfluxcoroutine.service.ArticleService
import com.han.webfluxcoroutine.service.ReqCreate
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/article")
class ArticleController(
    private val service: ArticleService
) {

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    suspend fun create(@RequestBody req: ReqCreate): Article {
        log.info { "Creating article" }
        return service.create(req)
    }

    @GetMapping("/{id}")
    suspend fun get(@PathVariable id: Long): Article {
        log.info { "Getting article" }
        return service.get(id)
    }


}