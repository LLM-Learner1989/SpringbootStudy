package com.wwe.pojo

import com.baomidou.mybatisplus.annotation.TableName

@TableName("t_user")
data class User(
    var uid: Int? = null,
    var uname: String? = null,
    var pwd: String? = null,
    var realname: String? = null,
    var identity: String? = null,
) {
    override fun toString(): String {
        return "User(uid=$uid, uname='$uname', pwd='$pwd', realname='$realname', identity='$identity')"
    }
}
