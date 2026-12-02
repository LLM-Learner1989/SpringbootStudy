plugins {
    kotlin("jvm") version "2.4.21"
    kotlin("plugin.spring") version "2.4.21"
    id("org.springframework.boot") version "4.2.0"
    id("io.spring.dependency-management") version "1.1.7"
}

group = "com.wwe"
version = "0.0.1-SNAPSHOT"
description = "SpringBoot02"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}

repositories {
    mavenCentral()
}

dependencies {
    // Web：Spring MVC + 内嵌 Tomcat
    implementation("org.springframework.boot:spring-boot-starter-web")

    // Kotlin 反射（Spring 需要，Kotlin DSL 必需）
    implementation("org.jetbrains.kotlin:kotlin-reflect")

    // Jackson 对 Kotlin 的 data class 支持（序列化/反序列化 data class）
    implementation("tools.jackson.module:jackson-module-kotlin")

    // JSON 序列化支持（可选，但配合 jackson-module-kotlin 用 data class 很舒服）
    implementation("org.springframework.boot:spring-boot-starter-validation")

    // 测试
    testImplementation("org.springframework.boot:spring-boot-starter-test")
    testImplementation("org.jetbrains.kotlin:kotlin-test-junit5")
}

kotlin {
    compilerOptions {
        freeCompilerArgs.addAll("-Xjsr305=strict")
        jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_21)
    }
}

tasks.withType<Test> {
    useJUnitPlatform()
}