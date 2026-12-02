package com.wwe

import org.mybatis.spring.annotation.MapperScan
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
@MapperScan("com.wwe.mapper")
class SpringBoot03Application

fun main(args: Array<String>) {
    runApplication<SpringBoot03Application>(*args)
}
