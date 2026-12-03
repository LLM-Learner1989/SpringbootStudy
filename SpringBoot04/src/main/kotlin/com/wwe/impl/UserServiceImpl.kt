package com.wwe.impl

import com.github.pagehelper.PageHelper
import com.github.pagehelper.PageInfo
import com.wwe.mapper.UserMapper
import com.wwe.pojo.User
import com.wwe.service.UserService
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Propagation
import org.springframework.transaction.annotation.Transactional

@Service
class UserServiceImpl : UserService {

    @Autowired
    private lateinit var userMapper: UserMapper

    override fun findAllUsers(pageNum: Int, pageSize: Int): PageInfo<User> {
        PageHelper.startPage<User>(pageNum, pageSize)
        return PageInfo(userMapper.selectAllUsers())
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

    @Transactional(propagation = Propagation.REQUIRED)
    override fun delete(uid: Int): Int {
        val row = userMapper.delete(uid)
        10 / 0
        return row
    }
}