package com.han.webfluxcoroutine.controller

import com.han.webfluxcoroutine.service.ArticleService
import io.kotest.core.spec.style.StringSpec
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.r2dbc.core.DatabaseClient
import org.springframework.test.context.ActiveProfiles

@SpringBootTest
@ActiveProfiles("test")
class ScriptTest(
    @Autowired private val client: DatabaseClient
): StringSpec({

})