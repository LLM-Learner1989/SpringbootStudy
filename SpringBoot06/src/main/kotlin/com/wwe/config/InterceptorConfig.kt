package com.wwe.config

import com.wwe.interceptors.MyInterceptor
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.context.annotation.Configuration
import org.springframework.web.servlet.config.annotation.InterceptorRegistry
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer

@Configuration
class InterceptorConfig : WebMvcConfigurer {

    @Autowired
    private lateinit var myInterceptor: MyInterceptor

    override fun addInterceptors(registry: InterceptorRegistry) {
        registry.addInterceptor(myInterceptor)
            .addPathPatterns("/**")
            .excludePathPatterns("/login", "/css/**", "/js/**", "/images/**")
    }
}

