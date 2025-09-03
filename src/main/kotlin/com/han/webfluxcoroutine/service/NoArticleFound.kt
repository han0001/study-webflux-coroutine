package com.han.webfluxcoroutine.service

import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.ResponseStatus

@ResponseStatus(value = HttpStatus.NOT_FOUND)
class NoArticleFound(s: String) : Throwable(s) {

}
