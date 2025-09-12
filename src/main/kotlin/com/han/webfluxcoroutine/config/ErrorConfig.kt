package com.han.webfluxcoroutine.config

import org.springframework.boot.web.reactive.error.DefaultErrorAttributes
import org.springframework.context.annotation.Configuration

@Configuration
class ErrorConfig {
    fun errorAttribute(): DefaultErrorAttributes {
        return object: DefaultErrorAttributes() {

        }
    }
}