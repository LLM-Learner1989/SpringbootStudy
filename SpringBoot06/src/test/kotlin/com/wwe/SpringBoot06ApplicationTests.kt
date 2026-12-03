package com.wwe

import com.wwe.pojo.Student
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.beans.factory.annotation.Qualifier
import org.springframework.boot.test.context.SpringBootTest

@SpringBootTest
class SpringBoot06ApplicationTests {

    @Autowired
    @Qualifier("roman")
    lateinit var student: Student

    @Test
    fun contextLoads() {
        println(student)
    }

}
