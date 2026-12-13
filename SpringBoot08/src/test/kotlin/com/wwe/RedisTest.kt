package com.wwe

import com.wwe.pojo.User
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.data.redis.core.RedisTemplate
import org.springframework.data.redis.core.StringRedisTemplate
import tools.jackson.databind.ObjectMapper

@SpringBootTest
class RedisTest {

    @Autowired
    private lateinit var stringRedisTemplate: StringRedisTemplate

    @Autowired
    private lateinit var redisTemplate: RedisTemplate<String, Any>

    private val objectMapper = ObjectMapper()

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

    @Test
    fun testJson() {
        val user = User("张彪", 25)
        val json = objectMapper.writeValueAsString(user)

        stringRedisTemplate.opsForValue().set("user:100", json)

        val savedJson = stringRedisTemplate.opsForValue().get("user:100")

        if (savedJson != null) {
            val savedUser = objectMapper.readValue(savedJson, User::class.java)
            println("【手动反序列化】user: $savedUser")
        } else {
            println("【手动反序列化】key not found!")
        }
    }
}