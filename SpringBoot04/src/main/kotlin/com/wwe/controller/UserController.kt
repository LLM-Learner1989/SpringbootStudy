package com.wwe.controller

import com.wwe.pojo.User
import com.wwe.service.UserService
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController

@RestController
class UserController {

    @Autowired
    private lateinit var userService: UserService

    @GetMapping(value = ["/users"])
    fun findAllUsers(): List<User> {
        return userService.findAllUsers()
    }
}