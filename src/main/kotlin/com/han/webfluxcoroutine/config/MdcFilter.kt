package com.han.webfluxcoroutine.config

import io.micrometer.context.ContextRegistry
import org.slf4j.MDC
import org.springframework.core.annotation.Order
import org.springframework.stereotype.Component
import org.springframework.web.server.ServerWebExchange
import org.springframework.web.server.WebFilter
import org.springframework.web.server.WebFilterChain
import reactor.core.publisher.Hooks
import reactor.core.publisher.Mono
import java.util.UUID

@Component
@Order(1)
class MdcFilter: WebFilter {

    init {
        Hooks.enableAutomaticContextPropagation()
        ContextRegistry.getInstance().registerThreadLocalAccessor(
            "register-txid",
            { MDC.get("txid") },
            { value -> MDC.put("txid", value) },
            { MDC.remove("txid") }
        )
    }

    override fun filter(exchange: ServerWebExchange, chain: WebFilterChain): Mono<Void> {
        val uuid = "${UUID.randomUUID()}"
        MDC.put("txid", uuid.take(8))
        return chain.filter(exchange)
    }
}
