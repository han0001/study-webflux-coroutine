package com.han.webfluxcoroutine.service

import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.collections.shouldHaveSize
import io.kotest.matchers.shouldBe
import io.kotest.matchers.shouldNotBe
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.r2dbc.core.DatabaseClient
import org.springframework.transaction.ReactiveTransaction
import org.springframework.transaction.reactive.TransactionalOperator
import org.springframework.transaction.reactive.executeAndAwait

@SpringBootTest
class ArticleServiceTest(
    @Autowired val service: ArticleService,
    @Autowired val databaseClient: DatabaseClient,
    @Autowired val rxtx: TransactionalOperator
) : StringSpec({

    "create and get" {
        rxtx.rollback {
            val created = service.create(ReqCreate("title1"))
            val get = service.get(created.id)

            get.id shouldBe created.id
            get.title shouldBe created.title
            get.body shouldBe created.body
            get.authorId shouldBe created.authorId
            get.createdAt shouldNotBe null
            get.updatedAt shouldNotBe null
        }
    }

    "findAll"{
        rxtx.rollback {
            service.create(ReqCreate("title1"))
            service.create(ReqCreate("title2"))
            service.create(ReqCreate("title3"))
            service.create(ReqCreate("no"))

            val all = service.getAll()
            val sub = service.getAll("title")

            all.shouldHaveSize(4)
            sub.shouldHaveSize(3)
        }

    }

})


suspend fun <T>TransactionalOperator.rollback(f: suspend (ReactiveTransaction) -> T): T {
    return this.executeAndAwait { tx ->
        tx.setRollbackOnly()
        f.invoke(tx)
    }
}
