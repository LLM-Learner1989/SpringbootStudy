package com.wwe

import com.wwe.impl.UserServiceImpl
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest

@SpringBootTest
class SpringBoot07ApplicationTests {

    @Autowired
    private lateinit var userService: UserServiceImpl


    @Test
    fun testUserList() {
        val users = userService.list().forEach {
            println("user: $it")
        }
    }
}
