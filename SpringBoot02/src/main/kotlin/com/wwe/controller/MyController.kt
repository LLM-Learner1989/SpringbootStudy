package com.wwe.controller

import org.springframework.stereotype.Controller
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.ResponseBody

@Controller
class MyController {

    @GetMapping("/show")
    @ResponseBody
    fun showHello(): String {
        // http://localhost:8080/show
        return "hello springboot..."
    }
}