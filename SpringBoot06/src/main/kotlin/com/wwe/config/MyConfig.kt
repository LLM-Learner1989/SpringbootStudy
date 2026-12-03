package com.wwe.config

import com.wwe.pojo.Student
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class MyConfig {

    @Bean("punk")
    fun getStudent1(): Student {
        return Student(
            id = 1,
            name = "punk"
        )
    }

    @Bean("roman")
    fun getStudent2(): Student {
        return Student(
            id = 2,
            name = "roman"
        )
    }
}