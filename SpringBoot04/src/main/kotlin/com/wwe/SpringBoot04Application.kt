package com.wwe

import org.mybatis.spring.annotation.MapperScan
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
@MapperScan("com.wwe.mapper")
class SpringBoot04Application

fun main(args: Array<String>) {
    runApplication<SpringBoot04Application>(*args)
}
