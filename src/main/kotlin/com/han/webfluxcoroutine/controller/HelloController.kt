package com.han.webfluxcoroutine.controller

import com.han.bone.util.logging.log
import kotlinx.coroutines.delay
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController

@RestController
class HelloController {

    @GetMapping("/")
    suspend fun index() = "main page"

    @GetMapping("/hello")
    suspend fun hello() = "Hello World"

    @GetMapping("/helle/log")
    suspend fun log(): String{
        log.info { "Start hello log" }
        delay(1000)
        log.info { "End hello log" }

        return "Hello World"
    }

    @GetMapping("/hello/error")
    suspend fun error(): String{
        log.debug { "Start hello error" }
        throw RuntimeException("yahoo!")
    }
}