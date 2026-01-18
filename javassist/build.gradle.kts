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
    
    // Javassist
    implementation(libs.javassist)
    
    // Testing dependencies
    testImplementation(libs.junit.jupiter)
    testImplementation(libs.awaitility)
    testRuntimeOnly(libs.junit.platform.launcher)
    
    // Logback for logging
    implementation(libs.logback.classic)
}

tasks.test {
    jvmArgs("--add-opens", "java.base/java.lang=ALL-UNNAMED")
}