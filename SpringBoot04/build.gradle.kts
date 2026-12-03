plugins {
    kotlin("jvm") version "2.4.0"
    kotlin("plugin.spring") version "2.4.0"
    id("org.springframework.boot") version "4.0.10"
    id("io.spring.dependency-management") version "1.1.7"
}

group = "com.wwe"
version = "0.0.1-SNAPSHOT"
description = "SpringBoot04"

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
    implementation("org.mybatis.spring.boot:mybatis-spring-boot-starter:4.0.1")
    implementation("tools.jackson.module:jackson-module-kotlin")

    implementation("com.alibaba:druid-spring-boot-4-starter:1.2.28")

    // PageHelper 分页插件（Spring Boot 4.x 最新）
    implementation("com.github.pagehelper:pagehelper-spring-boot-starter:4.1.1")
    
    // Swagger UI 文档（Spring Boot 4.x 专用 springdoc v3，旧 springfox 已停更）
    implementation("org.springdoc:springdoc-openapi-starter-webmvc-ui:3.2.1")

    // Spring Boot DevTools：开启热重启（ 你改代码保存后，Spring Boot 自动重启，不用手动停启应用）
    runtimeOnly("org.springframework.boot:spring-boot-devtools")

    runtimeOnly("com.mysql:mysql-connector-j")

    testImplementation("org.springframework.boot:spring-boot-starter-webmvc-test")
    testImplementation("org.jetbrains.kotlin:kotlin-test-junit5")
    testImplementation("org.mybatis.spring.boot:mybatis-spring-boot-starter-test:4.0.1")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

kotlin {
    compilerOptions {
        freeCompilerArgs.addAll("-Xjsr305=strict", "-Xannotation-default-target=param-property")
    }
}

tasks.withType<Test> {
    useJUnitPlatform()
}