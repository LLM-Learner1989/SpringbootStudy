package com.wwe

import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.data.redis.core.StringRedisTemplate

@SpringBootTest
class RedisTest {

    @Autowired
    private lateinit var redisTemplate: StringRedisTemplate

    @Test
    fun testString() {
        redisTemplate.opsForValue().set("name", "张彪")
        val name = redisTemplate.opsForValue().get("name")
        println("name: $name")
    }

}