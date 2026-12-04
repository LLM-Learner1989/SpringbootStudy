package com.wwe

import org.mybatis.spring.annotation.MapperScan
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
@MapperScan(basePackages = ["com.wwe.mapper"])
class SpringBoot07Application

fun main(args: Array<String>) {
    runApplication<SpringBoot07Application>(*args)
}
