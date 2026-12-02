package com.wwe.mapper

import com.wwe.pojo.User

interface UserMapper {
    /** 查询所有用户 */
    fun selectAllUsers(): List<User>

    /** 根据主键 uid 查询一条用户数据 */
    fun selectOneUser(uid: Int): User?

    /** 保存用户 */
    fun save(user: User): Int

    /** 更新用户 */
    fun update(user: User): Int

    /** 根据主键 uid 删除一条用户数据 */
    fun delete(uid: Int): Int
}