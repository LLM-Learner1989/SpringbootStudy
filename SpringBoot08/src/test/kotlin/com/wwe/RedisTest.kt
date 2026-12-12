package com.wwe

import com.wwe.pojo.User
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.data.redis.core.RedisTemplate
import org.springframework.data.redis.core.StringRedisTemplate

@SpringBootTest
class RedisTest {

    @Autowired
    private lateinit var stringRedisTemplate: StringRedisTemplate

    @Autowired
    private lateinit var redisTemplate: RedisTemplate<String, Any>

    @Test
    fun testString() {
        stringRedisTemplate.opsForValue().set("name", "张彪")
        val name = stringRedisTemplate.opsForValue().get("name")
        println("【字符串】name: $name")
    }

    @Test
    fun testObject() {
        val user = User("张彪", 25)
        redisTemplate.opsForValue().set("user:100", user)

        val savedUser = redisTemplate.opsForValue().get("user:100") as User
        println("【对象】user: $savedUser")
    }
}