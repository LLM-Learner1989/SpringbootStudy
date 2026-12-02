package com.wwe.service

import com.wwe.pojo.User

interface UserService {
    fun findAllUsers(): List<User>
    fun selectOneUser(uid: Int): User?
    fun save(user: User): Int
    fun update(user: User): Int
    fun delete(uid: Int): Int
}