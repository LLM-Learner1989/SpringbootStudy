plugins {
    kotlin("jvm") version "2.4.21"
    kotlin("plugin.spring") version "2.4.21"
    id("org.springframework.boot") version "4.2.0"
    id("io.spring.dependency-management") version "1.1.7"
}

group = "com.wwe"
version = "0.0.1-SNAPSHOT"
description = "SpringBoot07"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.springframework.boot:spring-boot-starter-webmvc")
    implementation("org.jetbrains.kotlin:kotlin-reflect")
    implementation("tools.jackson.module:jackson-module-kotlin")
    runtimeOnly("com.mysql:mysql-connector-j")

    // 新增：Boot 4 JDBC 自动配置模块
    implementation("org.springframework.boot:spring-boot-starter-jdbc")
    // Druid 连接池（Spring Boot 4 专用 starter）
    implementation("com.alibaba:druid-spring-boot-4-starter:1.2.28")

    // MyBatis Plus（Spring Boot 4 专用 starter，内部已传递依赖原生 mybatis-spring-boot-starter）
    implementation("com.baomidou:mybatis-plus-spring-boot4-starter:3.5.18")

    // 分页插件专用模块（3.5.9+ 起被拆分，PaginationInnerInterceptor 在此 jar 中；JDK 11+ 用这个）
    implementation("com.baomidou:mybatis-plus-jsqlparser:3.5.18")

    // 单元测试依赖
    testImplementation("org.springframework.boot:spring-boot-starter-test")
    testImplementation("org.springframework.boot:spring-boot-starter-webmvc-test")
    testImplementation("org.jetbrains.kotlin:kotlin-test-junit5")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

kotlin {
    compilerOptions {
        freeCompilerArgs.addAll("-Xjsr305=strict")
    }
}

tasks.withType<Test> {
    useJUnitPlatform()
}