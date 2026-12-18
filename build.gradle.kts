import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    kotlin("jvm") version "2.4.21"
    kotlin("plugin.spring") version "2.4.21"
    id("org.jetbrains.kotlin.plugin.compose") version "2.4.21"
    // Plugin opcional que otimiza blocos estáticos em compile-time para maior throughput
    id("org.jetbrains.compose.html.lowering") version "0.0.2+dev8"
    id("org.springframework.boot") version "4.0.0"
    id("io.spring.dependency-management") version "1.1.7"
}

group = "br.com.guiadojava"
version = "0.0.1-SNAPSHOT"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(27)
    }
}

repositories {
    mavenLocal()
    mavenCentral()
    google()
    maven("https://packages.jetbrains.team/maven/p/cmp/dev")
}

dependencies {
    implementation("org.springframework.boot:spring-boot-starter-web")
    implementation("org.springframework.experimental:spring-compose-html-webmvc:0.1.0-SNAPSHOT")
    implementation("org.jetbrains.kotlin:kotlin-reflect")
    developmentOnly("org.springframework.boot:spring-boot-devtools")
    testImplementation("org.springframework.boot:spring-boot-starter-test")
}

kotlin {
    compilerOptions {
        jvmTarget = JvmTarget.JVM_26
        freeCompilerArgs.addAll("-Xjsr305=strict")
    }
}
tasks.withType<JavaCompile>().configureEach {
    options.release.set(26)
}
