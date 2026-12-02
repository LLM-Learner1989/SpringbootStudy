package com.wwe.service

import com.wwe.pojo.User

interface UserService {
    fun findAllUsers(): List<User>
}