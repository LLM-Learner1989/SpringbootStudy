package com.wwe.impl

import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl
import com.wwe.mapper.UserMapper
import com.wwe.pojo.User
import com.wwe.service.UserService
import org.springframework.stereotype.Service

@Service
class UserServiceImpl : ServiceImpl<UserMapper, User>(), UserService