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
        redisTemplate.opsForValue().set(REDIS_KEY, user)

        val savedUser = redisTemplate.opsForValue().get(REDIS_KEY) as User
        println("【对象】user: $savedUser")
    }

    @Test
    fun testJson() {
        val user = User("张彪", 25)
        val json = objectMapper.writeValueAsString(user)

        stringRedisTemplate.opsForValue().set(REDIS_KEY, json)

        val savedJson = stringRedisTemplate.opsForValue().get(REDIS_KEY)

        if (savedJson != null) {
            val savedUser = objectMapper.readValue(savedJson, User::class.java)
            println("【手动反序列化】user: $savedUser")
        } else {
            println("【手动反序列化】key not found!")
        }
    }

    @Test
    fun testHash() {
        val hashOps = stringRedisTemplate.opsForHash<String, String>()
        hashOps.put(REDIS_HASH_KEY, "name", "Bronson Reed")
        hashOps.put(REDIS_HASH_KEY, "age", "38")

        hashOps.entries(REDIS_HASH_KEY).forEach { (field, value) ->
            println("$field: $value")
        }
    }

    @Test
    fun testList() {
        val listOps = stringRedisTemplate.opsForList()

        // ✅ 左压（头部插入）- 栈的方式，先压的排在后面
        listOps.leftPush(REDIS_LIST_KEY, "张彪")
        listOps.leftPush(REDIS_LIST_KEY, "张军波")
        listOps.leftPush(REDIS_LIST_KEY, "张军宏")

        // ✅ 右压（尾部插入）- 队列的方式
        listOps.rightPush(REDIS_LIST_KEY, "张桐洲")

        // ✅ 范围查询：0 是首元素，-1 是末尾
        val all = listOps.range(REDIS_LIST_KEY, 0, -1)
        println("【全部】：$all")

        // ✅ 获取列表长度
        val size = listOps.size(REDIS_LIST_KEY)
        println("【长度】：$size")

        val popped = listOps.leftPop(REDIS_LIST_KEY)
        println("【弹出】：$popped")
    }

    @Test
    fun testSet() {
        val setOps = stringRedisTemplate.opsForSet()

        // ✅ 添加元素（自动去重）
        setOps.add(REDIS_SET_KEY, "张彪", "李四", "王五", "张彪", "李四")

        // ✅ 获取所有元素（无序！不保证你添加的顺序）
        val members = setOps.members(REDIS_SET_KEY)
        println("【所有元素】：$members")
    }

    @Test
    fun testSortedSet() {
        val zSetOps = stringRedisTemplate.opsForZSet()

        // ✅ 添加元素：member + score（分数决定排序，score 越小越靠前）
        zSetOps.add(REDIS_ZSET_KEY, "张彪", 95.0)
        zSetOps.add(REDIS_ZSET_KEY, "李四", 88.0)
        zSetOps.add(REDIS_ZSET_KEY, "王五", 92.0)
        zSetOps.add(REDIS_ZSET_KEY, "赵六", 88.0)

        // ✅ 正序查询（分数从低到高）- 0 开头，-1 末尾
        val asc = zSetOps.range(REDIS_ZSET_KEY, 0, -1)
        println("【正序（低→高）】$asc")

        // ✅ 倒序查询（分数从高到低）
        val desc = zSetOps.reverseRange(REDIS_ZSET_KEY, 0, -1)
        println("【倒序（高→低）】$desc")

        // ✅ 查元素及其分数（正序，带 WITHSCORES）
        val withScores = zSetOps.rangeWithScores(REDIS_ZSET_KEY, 0, -1)
        withScores.forEach { println("  ${it.value} → ${it.score}") }

        // ✅ 获取排名（从 0 开始，分数越低排名越小）
        val rank = zSetOps.rank(REDIS_ZSET_KEY, "张彪")
        println("【张彪排名（正序）】$rank")   // 3（第4名）
    }

    private companion object {
        const val REDIS_KEY = "user:100"
        const val REDIS_HASH_KEY = "user:100:hash"
        const val REDIS_LIST_KEY = "user:100:list"
        const val REDIS_SET_KEY = "user:100:set"
        const val REDIS_ZSET_KEY = "user:100:zset"
    }
}