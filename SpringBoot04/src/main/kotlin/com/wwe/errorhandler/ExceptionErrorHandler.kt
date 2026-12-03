package com.wwe.errorhandler

import org.springframework.web.bind.annotation.ControllerAdvice
import org.springframework.web.bind.annotation.ExceptionHandler

@ControllerAdvice
class ExceptionErrorHandler {

    @ExceptionHandler(Exception::class)
    fun handleException(): String {
        println("Handle error >>>")
        return "Handle error >>>"
    }
}