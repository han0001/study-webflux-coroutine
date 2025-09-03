package com.han.webfluxcoroutine.controller

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController

@RestController
class HelloController {

    @GetMapping("/")
    suspend fun index() = "main page"

    @GetMapping("hello")
    suspend fun hello() = "Hello World"
}