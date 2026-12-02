package com.wwe.mapper

import com.wwe.pojo.User

interface UserMapper {
    fun selectAllUsers(): List<User>
}