plugins {
    alias(libs.plugins.spring.boot)
}

// Exclude Spring Boot test dependencies to avoid version conflicts
configurations {
    testImplementation {
        exclude(group = "org.springframework.boot", module = "spring-boot-starter-test")
    }
}

dependencies {
    implementation(libs.lombok)
    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
    testCompileOnly(libs.lombok)
    testAnnotationProcessor(libs.lombok)
    
    // Spring Boot starters - with explicit versions
    implementation(libs.spring.boot.starter.web)
    implementation(libs.spring.boot.starter.validation)
    
    // SpringDoc OpenAPI
    implementation(libs.springdoc.openapi.starter.webmvc.ui)
    
    // Legacy servlet API (for compatibility)
    implementation(libs.servlet.api)
    
    // Javassist
    implementation(libs.javassist)
    
    // Testing dependencies
    testImplementation(libs.junit.jupiter)
    testImplementation(libs.awaitility)
    testRuntimeOnly(libs.junit.platform.launcher)
    
    // Logback for logging
    implementation(libs.logback.classic)
}

// Enable compiler parameter processing for Spring Boot
tasks.withType<JavaCompile>().configureEach {
    options.compilerArgs.add("-parameters")
}