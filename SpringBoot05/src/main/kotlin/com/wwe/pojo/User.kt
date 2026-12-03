package com.wwe.pojo

import jakarta.validation.constraints.NotBlank
import org.hibernate.validator.constraints.Length

data class User(
    @NotBlank(message = "用户名不能为空")
    var uname: String? = null,
    @Length(min = 6, max = 12, message = "密码长度必须在6到12之间")
    var pwd: String? = null,
)
