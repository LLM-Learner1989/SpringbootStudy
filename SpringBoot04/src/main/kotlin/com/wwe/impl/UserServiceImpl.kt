package com.wwe.impl

import com.wwe.mapper.UserMapper
import com.wwe.pojo.User
import com.wwe.service.UserService
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.stereotype.Service

@Service
class UserServiceImpl : UserService {

    @Autowired
    private lateinit var userMapper: UserMapper

    override fun findAllUsers(): List<User> {
        return userMapper.selectAllUsers()
    }

    override fun selectOneUser(uid: Int): User? {
        return userMapper.selectOneUser(uid)
    }

    override fun save(user: User): Int {
        return userMapper.save(user)
    }

    override fun update(user: User): Int {
        return userMapper.update(user)
    }

    override fun delete(uid: Int): Int {
        return userMapper.delete(uid)
    }
}