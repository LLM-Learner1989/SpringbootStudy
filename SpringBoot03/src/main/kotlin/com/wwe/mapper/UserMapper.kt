package com.wwe.mapper

import com.wwe.pojo.User
import org.apache.ibatis.annotations.Select

interface UserMapper {

    @Select("select * from t_user")
    fun selectAllUsers(): List<User>
}