package com.wwe.controller

import com.github.pagehelper.PageInfo
import com.wwe.pojo.User
import com.wwe.service.UserService
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
class UserController {

    @Autowired
    private lateinit var userService: UserService

    @GetMapping(value = ["/users"])
    fun findAllUsers(pageNum: Int, pageSize: Int): PageInfo<User> {
        return userService.findAllUsers(pageNum, pageSize)
    }

    @GetMapping(value = ["/user/{uid}"])
    fun selectOneUser(@PathVariable uid: Int): User? {
        return userService.selectOneUser(uid)
    }

    @PostMapping(value = ["/user"])
    fun save(@RequestBody user: User): Int {
        return userService.save(user)
    }

    @PutMapping(value = ["/user"])
    fun update(@RequestBody user: User): Int {
        return userService.update(user)
    }

    @DeleteMapping(value = ["/user/{uid}"])
    fun delete(@PathVariable uid: Int): Int {
        return userService.delete(uid)
    }
}